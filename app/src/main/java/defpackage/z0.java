package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {
    public final BrowserActivity a;
    public final SharedPreferences b;
    public final y0 c;

    public z0(BrowserActivity browserActivity) {
        this.a = browserActivity;
        int i = 0;
        SharedPreferences sharedPreferences = browserActivity.getSharedPreferences("forced_exit_history_r6", 0);
        this.b = sharedPreferences;
        d2 d2VarU = e2.u(0, e2.e(sharedPreferences.getInt("count", 0), 10000));
        ArrayList arrayList = new ArrayList(c0.w(d2VarU));
        Iterator it = d2VarU.iterator();
        while (true) {
            c2 c2Var = (c2) it;
            if (!c2Var.c) {
                break;
            }
            int iNextInt = c2Var.nextInt();
            arrayList.add(new x0(this.b.getLong("w" + iNextInt, 0L), this.b.getLong("e" + iNextInt, 0L), this.b.getInt("b" + iNextInt, -1), this.b.getLong("d" + iNextInt, -1L)));
        }
        this.c = new y0(new ArrayList(arrayList), this.b.getInt("authorized", 0));
        Set<String> setKeySet = this.b.getAll().keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            if (!e2.a(str, "homePendingR8")) {
                str.getClass();
                Pattern patternCompile = Pattern.compile("(?:apps|appsUntil|appStatus)[0-9]+");
                patternCompile.getClass();
                if (patternCompile.matcher(str).matches()) {
                }
            }
            arrayList2.add(obj);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        SharedPreferences.Editor sharedPreferences$EditorEdit = this.b.edit();
        int size = arrayList2.size();
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            sharedPreferences$EditorEdit.remove((String) obj2);
        }
        sharedPreferences$EditorEdit.commit();
    }

    public static final String c(long j) {
        long j2 = j / 1000;
        return String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)}, 2));
    }

    public final String a(String str, boolean z) throws NoSuchAlgorithmException {
        y0 y0Var = this.c;
        ArrayList arrayList = y0Var.a;
        str.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences.getLong("lockedUntil", 0L) > jCurrentTimeMillis) {
            return "Espera 30 segundos antes de volver a intentar.";
        }
        String string = sharedPreferences.getString("quitHash", null);
        if (!e2.f(string)) {
            return "No se cargó la contraseña de salida de Moodle. Llama al docente.";
        }
        if (e2.f(string)) {
            String strQ = e2.q(str);
            Charset charset = x.b;
            byte[] bytes = strQ.getBytes(charset);
            bytes.getClass();
            string.getClass();
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            byte[] bytes2 = lowerCase.getBytes(charset);
            bytes2.getClass();
            if (MessageDigest.isEqual(bytes, bytes2)) {
                sharedPreferences.edit().putInt("failures", 0).putLong("lockedUntil", 0L).commit();
                if (z) {
                    SharedPreferences.Editor sharedPreferences$EditorEdit = sharedPreferences.edit();
                    int size = arrayList.size();
                    for (int i = y0Var.b; i < size; i++) {
                        sharedPreferences$EditorEdit.putBoolean("verbalConfirmed" + i, true);
                    }
                    if (!sharedPreferences$EditorEdit.commit()) {
                        throw new IllegalStateException("No se pudo guardar la advertencia verbal.");
                    }
                    y0Var.b = arrayList.size();
                }
                d();
                return null;
            }
        }
        int i2 = sharedPreferences.getInt("failures", 0) + 1;
        sharedPreferences.edit().putInt("failures", i2 < 3 ? i2 : 0).putLong("lockedUntil", i2 >= 3 ? 30000 + jCurrentTimeMillis : 0L).commit();
        return i2 >= 3 ? "Demasiados intentos. Espera 30 segundos." : "Clave incorrecta.";
    }

    public final String b(boolean z) {
        String str;
        String str2;
        y0 y0Var = this.c;
        ArrayList arrayList = y0Var.a;
        ArrayList arrayList2 = new ArrayList(c0.w(arrayList));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(Long.valueOf(((x0) obj).a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), Settings.Global.getInt(this.a.getContentResolver(), "boot_count", -1))));
        }
        SharedPreferences sharedPreferences = this.b;
        if (z && !arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i3 = size2 - 1;
            if (sharedPreferences.getBoolean("closedByTeacher" + i3, false)) {
                str2 = "Cierre autorizado por docente";
            } else {
                str2 = sharedPreferences.getBoolean("verbalConfirmed" + i3, false) ? "Advertencia verbal: confirmada" : i3 < y0Var.b ? "Autorizada en versión anterior" : "Advertencia verbal: pendiente";
            }
            if (arrayList2.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            return "Salida n.º " + size2 + " · Tiempo sin fijación: " + c(((Number) arrayList2.get(arrayList2.size() - 1)).longValue()) + "\n" + str2;
        }
        StringBuilder sb = new StringBuilder("Salidas forzadas: " + arrayList.size());
        if (!arrayList2.isEmpty()) {
            sb.append("\nSin fijación (aprox.; incluye la espera):");
            int i4 = 0;
            for (Object obj2 : a0.A(arrayList2, 5)) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                long jLongValue = ((Number) obj2).longValue();
                int size3 = (arrayList2.size() - Math.min(arrayList2.size(), 5)) + i4;
                sb.append("\nSalida " + (size3 + 1) + ": " + c(jLongValue));
                if (sharedPreferences.getBoolean("closedByTeacher" + size3, false)) {
                    str = " · Cierre autorizado por docente";
                } else {
                    str = sharedPreferences.getBoolean("verbalConfirmed" + size3, false) ? " · Advertencia verbal confirmada" : size3 < y0Var.b ? " · Autorizada en versión anterior" : " · Advertencia verbal pendiente";
                }
                sb.append(str);
                i4 = i5;
            }
            int size4 = arrayList2.size();
            long jLongValue2 = 0;
            while (i < size4) {
                Object obj3 = arrayList2.get(i);
                i++;
                jLongValue2 += ((Number) obj3).longValue();
            }
            sb.append("\nTotal: ".concat(c(jLongValue2)));
        }
        return sb.toString();
    }

    public final void d() {
        SharedPreferences.Editor sharedPreferences$EditorEdit = this.b.edit();
        y0 y0Var = this.c;
        ArrayList arrayList = y0Var.a;
        SharedPreferences.Editor sharedPreferences$EditorPutInt = sharedPreferences$EditorEdit.putInt("count", arrayList.size()).putInt("authorized", y0Var.b);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            x0 x0Var = (x0) obj;
            sharedPreferences$EditorPutInt.putLong("w" + i, x0Var.a).putLong("e" + i, x0Var.b).putInt("b" + i, x0Var.c).putLong("d" + i, x0Var.d);
            i = i3;
        }
        if (!sharedPreferences$EditorPutInt.commit()) {
            throw new IllegalStateException("No se pudo guardar el registro de salidas.");
        }
    }
}
