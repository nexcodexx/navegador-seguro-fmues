package defpackage;

import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import sv.edu.ues.fm.navegadorseguro.Bitacora;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {
    public final Object a;
    public final Object b;

    public w0(BrowserActivity browserActivity) {
        this.a = browserActivity.getSharedPreferences("navigation_audit_alpha10", 0);
        Bitacora.limpiar((SharedPreferences) this.a);
        this.b = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
    }

    public void a(String str, String str2) {
        String strReplace = str2.replace('\n', ' ');
        strReplace.getClass();
        String strReplace2 = strReplace.replace('\r', ' ');
        strReplace2.getClass();
        b(str, m3.C(strReplace2, 200));
    }

    public void b(String str, String str2) {
        CharSequence charSequenceSubSequence;
        SharedPreferences sharedPreferences = (SharedPreferences) this.a;
        String str3 = ((SimpleDateFormat) this.b).format(new Date());
        str3.getClass();
        if (10 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(10);
            sb.append((CharSequence) str);
            int length = 10 - str.length();
            int i = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(' ');
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            charSequenceSubSequence = sb;
        }
        String str4 = str3 + "  " + charSequenceSubSequence.toString() + " " + str2;
        String string = sharedPreferences.getString("log", "");
        w0 w0Var = new w0(new u0(string != null ? string : ""), new r((byte) 3));
        ArrayList arrayList = new ArrayList();
        v0 v0Var = new v0(w0Var);
        while (v0Var.hasNext()) {
            arrayList.add(v0Var.next());
        }
        arrayList.add(str4);
        sharedPreferences.edit().putString("log", a0.y(a0.A(arrayList, 400), "\n", null, null, null, 62)).apply();
    }

    public w0(u0 u0Var, k1 k1Var) {
        this.a = u0Var;
        this.b = k1Var;
    }
}
