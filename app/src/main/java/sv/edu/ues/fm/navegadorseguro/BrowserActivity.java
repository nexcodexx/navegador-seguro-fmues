package sv.edu.ues.fm.navegadorseguro;

import defpackage.SneakyThrow;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import defpackage.a0;
import defpackage.a2;
import defpackage.b2;
import defpackage.b3;
import defpackage.c0;
import defpackage.c3;
import defpackage.d;
import defpackage.d3;
import defpackage.e;
import defpackage.e2;
import defpackage.e3;
import defpackage.f;
import defpackage.f3;
import defpackage.g;
import defpackage.g3;
import defpackage.h;
import defpackage.h3;
import defpackage.j0;
import defpackage.k;
import defpackage.k2;
import defpackage.l;
import defpackage.m;
import defpackage.m3;
import defpackage.n;
import defpackage.n2;
import defpackage.o;
import defpackage.q2;
import defpackage.r0;
import defpackage.r2;
import defpackage.s0;
import defpackage.t;
import defpackage.t0;
import defpackage.u;
import defpackage.u0;
import defpackage.u2;
import defpackage.u3;
import defpackage.v;
import defpackage.w;
import defpackage.w0;
import defpackage.w2;
import defpackage.w3;
import defpackage.x0;
import defpackage.x1;
import defpackage.x2;
import defpackage.y0;
import defpackage.y1;
import defpackage.y2;
import defpackage.z0;
import defpackage.z1;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class BrowserActivity extends Activity {
    public static final /* synthetic */ int c0 = 0;
    public String A;
    public String B;
    public volatile boolean C;
    public long D;
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public boolean I;
    public String J;
    public boolean K;
    public long L;
    public int M;
    public CountDownTimer N;
    public final Handler O;
    public boolean P;
    public f Q;
    public h R;
    public long S;
    public boolean T;
    public boolean U;
    public AlertDialog V;
    public final b2 W;
    public LinearLayout X;
    public boolean Y;
    public final v Z;
    public WebView a;
    public final LinkedHashMap a0;
    public j0 b;
    public final d3 b0;
    public n2 c;
    public x1 d;
    public ProgressBar e;
    public TextView f;
    public TextView g;
    public View h;
    public TextView i;
    public Button j;
    public View k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public Button q;
    public w0 r;
    public r0 s;
    public u0 t;
    public q2 u;
    public final u0 v;
    public boolean w;
    public boolean x;
    public boolean y;
    public String z;

    public BrowserActivity() {
        u0 u0Var = new u0();
        u0Var.a = s0.a;
        this.v = u0Var;
        this.x = true;
        this.D = -1L;
        this.O = new Handler(Looper.getMainLooper());
        this.W = new b2();
        this.Z = new v(this);
        this.a0 = new LinkedHashMap();
        this.b0 = new d3(new d(this, (byte) 0), new d(this, (byte) 1));
    }

    public static long t(BrowserActivity browserActivity) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = browserActivity.L;
        if (j > 0) {
            long j2 = j - jElapsedRealtime;
            if (j2 >= 0) {
                return j2;
            }
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    public final void A() {
        int i = 8; // View.GONE salvo en revisión final (verificado en el bytecode)
        View view = this.h;
        if (view == null) {
            return;
        }
        boolean z = ((s0) this.v.a) == s0.e;
        if (z) {
            r0 r0Var = this.s;
            if (r0Var == null) {
                e2.r("protection");
                throw null;
            }
            i = r0Var.c.c.a() ? 8 : 0;
        }
        view.setVisibility(i);
        if (z) {
            TextView textView = this.i;
            if (textView != null) {
                textView.setText(salidaPideContrasena() ? "Entrega finalizada. Usa la contraseña de Moodle para salir." : "Entrega finalizada.");
            } else {
                e2.r("completionMessageText");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    public final void B(String str) {
        String str2;
        String str3;
        r0 r0Var;
        String strConcat;
        r0 r0Var2 = this.s;
        if (r0Var2 == null) {
            e2.r("protection");
            throw null;
        }
        boolean zA = r0Var2.c.c.a();
        boolean z = zA || e2.a(str, "PINNING_DISABLED");
        TextView textView = this.l;
        if (textView == null) {
            e2.r("incidentTitleText");
            throw null;
        }
        if (zA) {
            str2 = "Se desactivó la fijación";
        } else if (z) {
            str2 = "Continuación autorizada";
        } else {
            str2 = e2.a(str, "SCREEN_OFF") ? "Se bloqueó la pantalla" : "Se interrumpió el examen";
        }
        textView.setText(str2);
        TextView textView2 = this.m;
        if (textView2 == null) {
            e2.r("incidentReasonText");
            throw null;
        }
        // Mensaje del aviso de incidente (reconstruido del bytecode: jadx había invertido
        // dos comprobaciones de nulo y perdido el caso "Vuelve a fijar la pantalla...").
        if (zA) {
            str3 = "Llama al docente para autorizar la continuación.";
        } else if (!z) {
            str3 = o() ? "Espera a que termine la penalización." : "Puedes continuar el examen.";
        } else {
            r0Var = this.s;
            if (r0Var == null) {
                e2.r("protection");
                throw null;
            }
            if (o() && !r0Var.c()) {
                str3 = "Completa la espera y vuelve a fijar la pantalla.";
            } else if (o()) {
                str3 = "Completa la espera para continuar.";
            } else if (!r0Var.c() && this.v.a()) {
                str3 = "Vuelve a fijar la pantalla para continuar.";
            } else {
                str3 = "Puedes continuar.";
            }
        }
        textView2.setText(str3);
        TextView textView3 = this.n;
        if (textView3 == null) {
            e2.r("incidentCountText");
            throw null;
        }
        int i = this.G;
        r0 r0Var4 = this.s;
        if (r0Var4 == null) {
            e2.r("protection");
            throw null;
        }
        z0 z0Var = r0Var4.c;
        int iMax = Math.max(i, z0Var.b.getInt("totalIncidents", z0Var.c.a.size()));
        if (z) {
            r0 r0Var5 = this.s;
            if (r0Var5 == null) {
                e2.r("protection");
                throw null;
            }
            strConcat = "\n".concat(r0Var5.c.b(true));
        } else {
            strConcat = "";
        }
        textView3.setText("Incidencias: " + iMax + strConcat);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    public final void C(String str) {
        String lowerCase;
        String lowerCase2;
        String str2;
        String str3;
        String strH = e2.h(str);
        if (strH.regionMatches(true, 0, "https://campus.ues.edu.sv/", 0, 26)) {
            this.z = strH;
            Set set = y2.a;
            if (m3.z(str)) {
                str2 = null;
            } else {
                try {
                    URI uri = new URI(str);
                    String scheme = uri.getScheme();
                    if (scheme != null) {
                        lowerCase = scheme.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } else {
                        lowerCase = null;
                    }
                    String str4 = "";
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                    String host = uri.getHost();
                    if (host != null) {
                        lowerCase2 = host.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                    } else {
                        lowerCase2 = null;
                    }
                    if (lowerCase2 == null) {
                        lowerCase2 = "";
                    }
                    String rawPath = uri.getRawPath();
                    if (rawPath == null) {
                        rawPath = "";
                    }
                    if (lowerCase.equals("https") && y2.a.contains(lowerCase2) && y2.b.contains(rawPath)) {
                        String rawQuery = uri.getRawQuery();
                        if (rawQuery != null) {
                            str4 = rawQuery;
                        }
                        int i = 0;
                        List listA = m3.A(str4, new char[]{'&'}, 6);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listA) {
                            if (!m3.z((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            String str5 = (String) obj2;
                            str3 = null; // sin '=' o parámetro no permitido -> se descarta (verificado en el bytecode)
                            int iY = m3.y(str5, '=');
                            if (iY > 0) {
                                String strSubstring = str5.substring(0, iY);
                                String strSubstring2 = str5.substring(iY + 1);
                                str3 = (y2.c.contains(strSubstring) && y2.a(strSubstring, strSubstring2)) ? strSubstring + "=" + strSubstring2 : null;
                            }
                            if (str3 != null) {
                                arrayList2.add(str3);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(defpackage.c0.w(arrayList2));
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            arrayList3.add(m3.B((String) obj3, '='));
                        }
                        Set setD = defpackage.a0.D(arrayList3);
                        if (setD.contains("attempt") && setD.contains("cmid")) {
                            str2 = "https://" + lowerCase2 + rawPath + "?" + defpackage.a0.y(arrayList2, "&", null, null, null, 62);
                        } else {
                            str2 = null;
                        }
                    } else {
                        str2 = null;
                    }
                } catch (Exception unused) {
                    str2 = null; // URL inválida -> se ignora (verificado en el bytecode)
                }
            }
            if (str2 != null) {
                this.A = str2;
            }
            String strA = x2.a(str);
            if (strA != null) {
                this.B = strA;
            }
            if (this.v.a()) {
                r(null);
            }
        }
    }

    public final void D() {
        String str;
        TextView textView = this.g;
        if (textView == null) {
            e2.r("modeText");
            throw null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = this.y;
        u0 u0Var = this.v;
        if (z && u0Var.a()) {
            sb.append("RECUPERANDO EVALUACIÓN · ");
        }
        int iOrdinal = ((s0) u0Var.a).ordinal();
        if (iOrdinal == 0) {
            str = "NAVEGACIÓN SEGURA";
        } else if (iOrdinal == 1) {
            str = "CUESTIONARIO LISTO";
        } else if (iOrdinal == 2) {
            str = "MODO EXAMEN ACTIVO";
        } else if (iOrdinal == 3) {
            str = "FINALIZANDO EXAMEN";
        } else {
            if (iOrdinal != 4) {
                throw new r2();
            }
            str = "ENTREGA FINALIZADA";
        }
        sb.append(str);
        if (u0Var.a() && this.G > 0) {
            sb.append(" · Incidencias: ");
            sb.append(this.G);
        }
        textView.setText(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    public final void E() {
        boolean z;
        if (this.X == null) {
            return;
        }
        u0 u0Var = this.v;
        if (!u0Var.a() || ((s0) u0Var.a) == s0.e || this.E) {
            z = false;
        } else {
            r0 r0Var = this.s;
            if (r0Var == null) {
                e2.r("protection");
                throw null;
            }
            if (!Restricciones.FIJAR_PANTALLA || r0Var.c()) {
                z = false;
            } else {
                z = true;
            }
        }
        LinearLayout linearLayout = this.X;
        if (linearLayout == null) {
            e2.r("pinningGate");
            throw null;
        }
        linearLayout.setVisibility(z ? 0 : 8);
        if (z) {
            LinearLayout linearLayout2 = this.X;
            if (linearLayout2 == null) {
                e2.r("pinningGate");
                throw null;
            }
            linearLayout2.bringToFront();
        }
        if (this.I) {
            View view = this.k;
            if (view != null) {
                view.bringToFront();
            } else {
                e2.r("incidentOverlay");
                throw null;
            }
        }
    }

    public final void a(String str, long j) {
        y1 y1VarA = this.W.a(j);
        if (y1VarA.b) {
            w0 w0Var = this.r;
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            w0Var.a("EPISODE", "START id=" + y1VarA.a + " source=" + str + " state=" + ((s0) this.v.a).name());
        }
    }

    public final void b(String str) {
        b2 b2Var = this.W;
        if (b2Var.b) {
            w0 w0Var = this.r;
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            int i = b2Var.a;
            String str2 = b2Var.d;
            if (str2 == null) {
                str2 = "none";
            }
            w0Var.a("EPISODE", "CANCEL id=" + i + " incident=" + str2 + " reason=" + str);
        }
        b2Var.b = false;
        b2Var.c = 0L;
        b2Var.d = null;
    }

    public final void c(String str, boolean z) {
        CountDownTimer countDownTimer = this.N;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.N = null;
        if (z) {
            this.L = 0L;
            this.M = 0;
            this.D = -1L;
        }
        w0 w0Var = this.r;
        if (w0Var != null) {
            w0Var.a("PENALTY", "CANCEL clear=" + z + " reason=" + str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0  */
    public final void d() throws Throwable {
        Throwable th;
        z0 z0Var;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        int i;
        Object b3Var;
        if (!this.v.a() || this.E) {
            return;
        }
        r0 r0Var = this.s;
        String str = "protection";
        if (r0Var == null) {
            e2.r("protection");
            throw null;
        }
        boolean z = r0Var.e.b;
        boolean z2 = false;
        // Sin FIJAR_PANTALLA no se vigila la fijación: si el alumno fija y suelta la
        // pantalla por su cuenta, no cuenta como salida forzada ni pide al docente.
        if (r0Var.g && Restricciones.FIJAR_PANTALLA) {
            u2 u2Var = r0Var.e;
            boolean z3 = true;
            if (r0Var.c()) {
                u2Var.a = true;
                u2Var.b = false;
            } else {
                if (u2Var.a) {
                    u2Var.a = false;
                    u2Var.b = true;
                    r0Var.h = true;
                    z0 z0Var2 = r0Var.c;
                    SharedPreferences sharedPreferences = z0Var2.b;
                    th = null;
                    long j = sharedPreferences.getLong("lastWall", System.currentTimeMillis());
                    long j2 = sharedPreferences.getLong("lastElapsed", SystemClock.elapsedRealtime());
                    int i2 = sharedPreferences.getInt("lastBoot", Settings.Global.getInt(z0Var2.a.getContentResolver(), "boot_count", -1));
                    ArrayList arrayList = z0Var2.c.a;
                    x0 x0Var = (x0) defpackage.a0.z(arrayList);
                    if (x0Var == null || x0Var.d != -1) {
                        arrayList.add(new x0(j, j2, i2, -1L));
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        z0Var2.d();
                    }
                    z2 = z3;
                }
                // (jadx había duplicado aquí el bloque común de abajo; eliminado según el bytecode)
            }
            th = null;
            if (r0Var.e.a) {
                z0Var = r0Var.c;
                jCurrentTimeMillis = System.currentTimeMillis();
                jElapsedRealtime = SystemClock.elapsedRealtime();
                i = Settings.Global.getInt(z0Var.a.getContentResolver(), "boot_count", -1);
                if (z0Var.c.b(jCurrentTimeMillis, jElapsedRealtime, i)) {
                    z0Var.d();
                }
                z0Var.b.edit().putLong("lastWall", jCurrentTimeMillis).putLong("lastElapsed", jElapsedRealtime).putInt("lastBoot", i).apply();
            }
            if (r0Var.e.a) {
                r0Var.f = false;
            }
            r0Var.d.edit().putBoolean("confirmed", r0Var.e.a).putBoolean("loss", r0Var.e.b).putBoolean("sound", r0Var.h).apply();
        } else {
            str = "protection";
            th = null;
        }
        if (z2) {
            AlertDialog alertDialog = this.V;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            f();
            w0 w0Var = this.r;
            if (w0Var == null) {
                e2.r("auditLog");
                throw th;
            }
            r0 r0Var2 = this.s;
            if (r0Var2 == null) {
                e2.r(str);
                throw th;
            }
            int size = r0Var2.c.c.a.size();
            r0 r0Var3 = this.s;
            if (r0Var3 == null) {
                e2.r(str);
                throw th;
            }
            w0Var.a("PINNING", "FORCED_EXIT number=" + size + " teacherRequired=" + r0Var3.c.c.a());
            String str2 = this.J;
            s("PINNING_DISABLED", "PINNING_STATE", SystemClock.elapsedRealtime());
            if (!e2.a(str2, "PINNING_DISABLED") && this.M == this.G && !o()) {
                this.M = 0;
            }
            y();
        }
        if (this.P && this.H) {
            this.H = false;
            w(this.J);
        }
        if (z) {
            r0 r0Var4 = this.s;
            if (r0Var4 == null) {
                e2.r(str);
                throw th;
            }
            if (r0Var4.e.a) {
                g("PINNING_RESTORED", SystemClock.elapsedRealtime());
                w0 w0Var2 = this.r;
                if (w0Var2 == null) {
                    e2.r("auditLog");
                    throw th;
                }
                r0 r0Var5 = this.s;
                if (r0Var5 == null) {
                    e2.r(str);
                    throw th;
                }
                String strReplace = r0Var5.c.b(false).replace('\n', ' ');
                strReplace.getClass();
                w0Var2.a("PINNING", strReplace);
            }
        }
        E();
        A();
        if (this.S == 0) {
            x();
        }
        if (this.I) {
            h(t(this));
        }
        if (!this.P || !hasWindowFocus()) {
            return;
        }
        r0 r0Var6 = this.s;
        if (r0Var6 == null) {
            e2.r(str);
            throw th;
        }
        if (!r0Var6.h) {
            return;
        }
        r0Var6.h = false;
        r0Var6.d.edit().putBoolean("sound", false).apply();
        if (!Restricciones.ALARMA) {
            return;
        }
        try {
            x1 x1Var = this.d;
            if (x1Var == null) {
                e2.r("incidentAlarm");
                throw th;
            }
            boolean zA = x1Var.a();
            w0 w0Var3 = this.r;
            if (w0Var3 == null) {
                e2.r("auditLog");
                throw th;
            }
            w0Var3.a("PINNING", "SOUND_REQUESTED started=" + zA + " pulses=3 stream=MEDIA");
            b3Var = w3.a;
        } catch (Throwable th2) {
            b3Var = new b3(th2);
        }
        // Según el bytecode, el registro del fallo va FUERA del try (jadx lo había metido dentro).
        Throwable thA = c3.a(b3Var);
        if (thA != null) {
            w0 w0Var4 = this.r;
            if (w0Var4 == null) {
                e2.r("auditLog");
                throw th;
            }
            w0Var4.a("PINNING", "SOUND_FAILED type=".concat(thA.getClass().getSimpleName()));
        }
    }

    public final void e(String str) {
        u0 u0Var = this.t;
        if (u0Var == null) {
            e2.r("protectedSessionStore");
            throw null;
        }
        boolean zCommit = ((SharedPreferences) u0Var.a).edit().clear().commit();
        w0 w0Var = this.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        w0Var.a("RECOVERY", "CLEAR success=" + zCommit + " reason=" + str);
    }

    public final void f() {
        this.U = false;
        getSharedPreferences("screen_notice_v12", 0).edit().remove("pending").apply();
    }

    public final void g(String str, long j) {
        z1 z1Var;
        b2 b2Var = this.W;
        if (b2Var.b) {
            int i = b2Var.a;
            long j2 = j - b2Var.c;
            if (j2 < 0) {
                j2 = 0;
            }
            z1Var = new z1(i, j2, b2Var.d);
            b2Var.b = false;
            b2Var.c = 0L;
            b2Var.d = null;
        } else {
            z1Var = null;
        }
        if (z1Var == null) {
            return;
        }
        w0 w0Var = this.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        int i2 = z1Var.a;
        long j3 = z1Var.b;
        String str2 = z1Var.c;
        if (str2 == null) {
            str2 = "none";
        }
        w0Var.a("EPISODE", "END id=" + i2 + " durationMs=" + j3 + " incident=" + str2 + " reason=" + str);
    }

    public final void h(long j) {
        String str;
        boolean z = true;
        boolean z2 = j > 0;
        r0 r0Var = this.s;
        if (r0Var == null) {
            e2.r("protection");
            throw null;
        }
        boolean zA = r0Var.c.c.a();
        B(this.J);
        TextView textView = this.o;
        if (textView == null) {
            e2.r("penaltyStatusText");
            throw null;
        }
        textView.setText(z2 ? "Penalización restante" : "Penalización finalizada");
        TextView textView2 = this.p;
        if (textView2 == null) {
            e2.r("penaltyTimerText");
            throw null;
        }
        textView2.setVisibility(z2 ? 0 : 8);
        TextView textView3 = this.p;
        if (textView3 == null) {
            e2.r("penaltyTimerText");
            throw null;
        }
        long j2 = (j + 999) / 1000;
        long j3 = j2 >= 0 ? j2 : 0L;
        textView3.setText(String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3 / 60), Long.valueOf(j3 % 60)}, 2)));
        Button button = this.q;
        if (button == null) {
            e2.r("continueAfterIncidentButton");
            throw null;
        }
        if (!zA && z2) {
            z = false;
        }
        button.setEnabled(z);
        Button button2 = this.q;
        if (button2 == null) {
            e2.r("continueAfterIncidentButton");
            throw null;
        }
        button2.setAlpha((zA || !z2) ? 1.0f : 0.55f);
        Button button3 = this.q;
        if (button3 == null) {
            e2.r("continueAfterIncidentButton");
            throw null;
        }
        if (zA) {
            str = "Ingresar código docente";
        } else {
            r0 r0Var2 = this.s;
            if (r0Var2 == null) {
                e2.r("protection");
                throw null;
            }
            str = (!Restricciones.FIJAR_PANTALLA || r0Var2.c() || !this.v.a()) ? "Continuar" : "Fijar pantalla y continuar";
        }
        button3.setText(str);
    }

    public final void i() {
        new AlertDialog.Builder(this).setTitle("Salir del navegador").setMessage("¿Deseas regresar a la pantalla inicial? Esta acción solo está disponible fuera de un intento activo.").setNegativeButton("Continuar", (DialogInterface.OnClickListener) null).setPositiveButton("Salir", new k(this, (byte) 0)).show();
    }

    public final void j(String str, String str2) {
        Object b3Var;
        if (this.y) {
            u0 u0Var = this.v;
            if (u0Var.a()) {
                try {
                    String path = Uri.parse(str).getPath();
                    if (path == null) {
                        path = "";
                    }
                    b3Var = path.toLowerCase(Locale.ROOT);
                    b3Var.getClass();
                } catch (Throwable th) {
                    b3Var = new b3(th);
                }
                String str3 = (String) (b3Var instanceof b3 ? "" : b3Var);
                if (str3.equals("/mod/quiz/attempt.php") || str3.equals("/mod/quiz/startattempt.php") || str3.equals("/mod/quiz/processattempt.php") || str3.equals("/mod/quiz/summary.php")) {
                    this.y = false;
                    w0 w0Var = this.r;
                    if (w0Var == null) {
                        e2.r("auditLog");
                        throw null;
                    }
                    w0Var.a("RECOVERY", "CONFIRMED phase=" + str2 + " state=" + ((s0) u0Var.a).name() + " incidents=" + this.G);
                    r(null);
                    D();
                    Toast.makeText(this, "Evaluación recuperada. Continúa el intento.", 1).show();
                }
            }
        }
    }

    public final int k(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    public final void l() {
        boolean z = this.I;
        u0 u0Var = this.v;
        if (z) {
            w0 w0Var = this.r;
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            w0Var.a("CONTROL", "BACK_BLOCKED overlay=true state=" + ((s0) u0Var.a).name());
            Toast.makeText(this, "Pulsa Continuar examen para cerrar el aviso de incidencia.", 0).show();
            return;
        }
        if (Restricciones.BLOQUEAR_ATRAS && u0Var.a()) {
            w0 w0Var2 = this.r;
            if (w0Var2 == null) {
                e2.r("auditLog");
                throw null;
            }
            w0Var2.a("CONTROL", "BACK_BLOCKED state=" + ((s0) u0Var.a).name());
            Toast.makeText(this, "El botón Atrás está bloqueado durante el intento activo.", 0).show();
            return;
        }
        WebView webView = this.a;
        if (webView == null) {
            e2.r("webView");
            throw null;
        }
        if (!webView.canGoBack()) {
            i();
            return;
        }
        WebView webView2 = this.a;
        if (webView2 != null) {
            webView2.goBack();
        } else {
            e2.r("webView");
            throw null;
        }
    }

    public final void m(String str) {
        r0 r0Var = this.s;
        if (r0Var == null) {
            e2.r("protection");
            throw null;
        }
        if (!r0Var.c.c.a() || this.E) {
            if (!this.I) {
                View view = this.k;
                if (view == null) {
                    e2.r("incidentOverlay");
                    throw null;
                }
                if (view.getVisibility() != 0) {
                    return;
                }
            }
            View view2 = this.k;
            if (view2 == null) {
                e2.r("incidentOverlay");
                throw null;
            }
            view2.setVisibility(8);
            this.I = false;
            w0 w0Var = this.r;
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            w0Var.a("OVERLAY", "HIDE reason=" + str + " incidents=" + this.G + " state=" + ((s0) this.v.a).name());
            r(0L);
        }
    }

    public final void n(String str) {
        if (!this.I || this.F) {
            return;
        }
        WebView webView = this.a;
        if (webView == null) {
            e2.r("webView");
            throw null;
        }
        webView.clearFocus();
        View view = this.k;
        if (view == null) {
            e2.r("incidentOverlay");
            throw null;
        }
        view.setFocusableInTouchMode(true);
        View view2 = this.k;
        if (view2 == null) {
            e2.r("incidentOverlay");
            throw null;
        }
        view2.requestFocus();
        d dVar = new d(this, (byte) 3);
        dVar.b();
        w0 w0Var = this.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        w0Var.a("IME", "HIDE_REQUEST source=" + str + " overlay=true");
        this.O.postDelayed(new g(this, dVar, str, (byte) 0), 250L);
    }

    public final boolean o() {
        return t(this) > 0;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        l();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        String str;
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        w0 w0Var = this.r;
        u0 u0Var = this.v;
        if (w0Var != null) {
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            int i = configuration.orientation;
            if (i != 1) {
                str = i != 2 ? "UNDEFINED" : "LANDSCAPE";
            } else {
                str = "PORTRAIT";
            }
            w0Var.a("CONFIG", "CHANGED orientation=" + str + " screen=" + configuration.screenWidthDp + "x" + configuration.screenHeightDp + "dp keyboardHidden=" + configuration.keyboardHidden + " uiMode=" + configuration.uiMode + " densityDpi=" + configuration.densityDpi + " state=" + ((s0) u0Var.a).name() + " protected=" + u0Var.a());
        }
        D();
        A();
        if (this.I && u0Var.a()) {
            u(this.J);
            v("CONFIG_CHANGE");
            n("CONFIG_CHANGE");
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        try {
        Throwable th;
        CharSequence charSequenceSubSequence;
        boolean z;
        super.onCreate(bundle);
        setContentView(sv.edu.ues.fm.navegadorseguro.R.layout.activity_browser);
        this.U = getSharedPreferences("screen_notice_v12", 0).getBoolean("pending", false);
        u0 u0Var = new u0(this);
        this.t = u0Var;
        w2 w2VarB = bundle == null ? u0Var.b() : null;
        this.y = bundle == null && w2VarB != null;
        w0 w0Var = new w0(this);
        this.r = w0Var;
        this.s = new r0(this, w0Var);
        this.d = new x1(this);
        long j = 0;
        if (bundle == null && this.y && w2VarB != null) {
            boolean zC = this.v.c(w2VarB.a);
            this.G = w2VarB.b;
            this.J = w2VarB.c;
            this.H = w2VarB.f;
            this.M = w2VarB.g;
            this.z = w2VarB.d;
            this.A = w2VarB.e;
            if (w2VarB.h > 0) {
                this.L = SystemClock.elapsedRealtime() + w2VarB.h;
                this.H = true;
            }
            w0 w0Var2 = this.r;
            if (w0Var2 == null) {
                e2.r("auditLog");
                throw null;
            }
            th = null;
            w0Var2.a("RECOVERY", "RESTORE restored=" + zC + " state=" + ((s0) this.v.a).name() + " incidents=" + this.G + " penaltyMs=" + w2VarB.h);
        } else {
            th = null;
            if (bundle == null) {
                w0 w0Var3 = this.r;
                if (w0Var3 == null) {
                    e2.r("auditLog");
                    throw null;
                }
                String strC = m3.C(m3.D(Build.MANUFACTURER + " " + Build.MODEL).toString(), 60);
                String str = ((SimpleDateFormat) w0Var3.b).format(new Date());
                str.getClass();
                ((SharedPreferences) w0Var3.a).edit().putString("log", str + "  SESSION    Alpha10 · Android " + Build.VERSION.RELEASE + " · " + strC).apply();
                w0 w0Var4 = this.r;
                if (w0Var4 == null) {
                    e2.r("auditLog");
                    throw null;
                }
                w0Var4.a("LIFECYCLE", "CREATE fresh examState=" + ((s0) this.v.a).name());
            } else {
                boolean zC2 = this.v.c(bundle.getString("exam_session_state"));
                this.G = bundle.getInt("incident_count", 0);
                this.H = bundle.getBoolean("pending_incident_notice", false);
                this.I = bundle.getBoolean("incident_overlay_visible", false);
                this.J = bundle.getString("last_incident_kind");
                this.S = bundle.getLong("protected_pause_started_at", 0L);
                this.T = bundle.getBoolean("screen_off_during_pause", false);
                this.L = bundle.getLong("penalty_end_elapsed", 0L);
                this.M = bundle.getInt("penalty_incident_count", 0);
                this.y = bundle.getBoolean("recovery_mode", false);
                this.z = bundle.getString("last_known_safe_url");
                this.A = bundle.getString("recovery_target_url");
                this.B = bundle.getString("quiz_return_url");
                b2 b2Var = this.W;
                int i = bundle.getInt("incident_episode_id", 0);
                boolean z2 = bundle.getBoolean("incident_episode_active", false);
                long j2 = bundle.getLong("incident_episode_started_at", 0L);
                String string = bundle.getString("incident_episode_recorded_kind");
                b2Var.getClass();
                if (i < 0) {
                    i = 0;
                }
                b2Var.a = i;
                b2Var.b = z2;
                if (z2 && j2 >= 0) {
                    j = j2;
                }
                b2Var.c = j;
                if (!z2 || string == null || m3.z(string)) {
                    string = null;
                }
                b2Var.d = string;
                w0 w0Var5 = this.r;
                if (w0Var5 == null) {
                    e2.r("auditLog");
                    throw null;
                }
                w0Var5.a("LIFECYCLE", "RECREATE restored=" + zC2 + " examState=" + ((s0) this.v.a).name() + " incidents=" + this.G);
            }
        }
        View viewFindViewById = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.webView);
        viewFindViewById.getClass();
        this.a = (WebView) viewFindViewById;
        View viewFindViewById2 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.progressBar);
        viewFindViewById2.getClass();
        this.e = (ProgressBar) viewFindViewById2;
        View viewFindViewById3 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.txtConnection);
        viewFindViewById3.getClass();
        this.f = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.txtMode);
        viewFindViewById4.getClass();
        this.g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.completionPanel);
        viewFindViewById5.getClass();
        this.h = viewFindViewById5;
        View viewFindViewById6 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.txtCompletionMessage);
        viewFindViewById6.getClass();
        this.i = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.btnReturnCampus);
        viewFindViewById7.getClass();
        this.j = (Button) viewFindViewById7;
        View viewFindViewById8 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.incidentOverlay);
        viewFindViewById8.getClass();
        this.k = viewFindViewById8;
        viewFindViewById8.setElevation(k(24));
        View viewFindViewById9 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.txtIncidentTitle);
        viewFindViewById9.getClass();
        this.l = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.txtIncidentReason);
        viewFindViewById10.getClass();
        this.m = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.txtIncidentCount);
        viewFindViewById11.getClass();
        this.n = (TextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.txtPenaltyStatus);
        viewFindViewById12.getClass();
        this.o = (TextView) viewFindViewById12;
        View viewFindViewById13 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.txtPenaltyTimer);
        viewFindViewById13.getClass();
        this.p = (TextView) viewFindViewById13;
        View viewFindViewById14 = findViewById(sv.edu.ues.fm.navegadorseguro.R.id.btnContinueAfterIncident);
        viewFindViewById14.getClass();
        Button button = (Button) viewFindViewById14;
        this.q = button;
        button.setOnClickListener(new e(this, (byte) 0));
        Button button2 = this.j;
        if (button2 == null) {
            e2.r("returnCampusButton");
            throw th;
        }
        button2.setOnClickListener(new e(this, (byte) 1));
        WebView webView = this.a;
        if (webView == null) {
            e2.r("webView");
            throw th;
        }
        w0 w0Var6 = this.r;
        if (w0Var6 == null) {
            e2.r("auditLog");
            throw th;
        }
        this.b = new j0(this, webView, w0Var6, new d(this, (byte) 4));
        WebView webView2 = this.a;
        if (webView2 == null) {
            e2.r("webView");
            throw th;
        }
        WebSettings settings = webView2.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(false);
        settings.setMixedContentMode(1);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setSafeBrowsingEnabled(true);
        String userAgentString = settings.getUserAgentString();
        if (userAgentString == null) {
            userAgentString = "";
        }
        int length = userAgentString.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
        } else
        while (true) {
            int i2 = length - 1;
            if (!e2.j(userAgentString.charAt(length))) {
                charSequenceSubSequence = userAgentString.subSequence(0, length + 1);
                break;
            } else {
                if (i2 < 0) {
                    charSequenceSubSequence = "";
                    break;
                }
                length = i2;
            }
        }
        settings.setUserAgentString(charSequenceSubSequence.toString() + " SEB");
        settings.setUseWideViewPort(false);
        settings.setLoadWithOverviewMode(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.setAcceptThirdPartyCookies(webView2, false);
        if (Restricciones.BLOQUEAR_COPIAR) {
            webView2.setLongClickable(false);
            webView2.setOnLongClickListener(new g3());
            webView2.setHapticFeedbackEnabled(false);
        }
        webView2.setDownloadListener(new h3());
        WebView webView3 = this.a;
        if (webView3 == null) {
            e2.r("webView");
            throw th;
        }
        w0 w0Var7 = this.r;
        if (w0Var7 == null) {
            e2.r("auditLog");
            throw th;
        }
        this.c = new n2(this, webView3, w0Var7, new d(this, (byte) 5));
        if (this.v.a()) {
            n2 n2Var = this.c;
            if (n2Var == null) {
                e2.r("moodleSeb");
                throw th;
            }
            n2Var.k = true;
            n2Var.g.edit().putBoolean("attemptOpened", true).apply();
        }
        w0 w0Var8 = this.r;
        if (w0Var8 == null) {
            e2.r("auditLog");
            throw th;
        }
        WebView webView4 = this.a;
        if (webView4 == null) {
            e2.r("webView");
            throw th;
        }
        String userAgentString2 = webView4.getSettings().getUserAgentString();
        w0Var8.a("UA", userAgentString2 != null ? userAgentString2 : "");
        WebView webView5 = this.a;
        if (webView5 == null) {
            e2.r("webView");
            throw th;
        }
        webView5.setWebViewClient(new f3(new u(this), new d(this, (byte) 6), new d(this, (byte) 7), new d(this, (byte) 8), new d(this, (byte) 9), new d(this, (byte) 10), new d(this, (byte) 11)));
        WebView webView6 = this.a;
        if (webView6 == null) {
            e2.r("webView");
            throw th;
        }
        webView6.setWebChromeClient(new t(this));
        WebView webView7 = this.a;
        if (webView7 == null) {
            e2.r("webView");
            throw th;
        }
        webView7.setDownloadListener(new m(this));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(k(24), k(24), k(24), k(24));
        linearLayout.setBackgroundColor(-1);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        TextView textView = new TextView(this);
        textView.setText("Para continuar el examen, activa la fijación de pantalla.\n\nAcepta la confirmación de Android. Si no aparece, verifica que la función Fijar pantalla esté habilitada en los ajustes del teléfono.");
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        linearLayout.addView(textView);
        Button button3 = new Button(this);
        button3.setText("Fijar pantalla y continuar");
        button3.setOnClickListener(new e(this, (byte) 2));
        linearLayout.addView(button3);
        this.X = linearLayout;
        WebView webView8 = this.a;
        if (webView8 == null) {
            e2.r("webView");
            throw th;
        }
        ViewParent parent = webView8.getParent();
        parent.getClass();
        ViewGroup viewGroup = (ViewGroup) parent;
        LinearLayout linearLayout2 = this.X;
        if (linearLayout2 == null) {
            e2.r("pinningGate");
            throw th;
        }
        viewGroup.addView(linearLayout2, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout3 = this.X;
        if (linearLayout3 == null) {
            e2.r("pinningGate");
            throw th;
        }
        linearLayout3.setVisibility(8);
        D();
        A();
        r0 r0Var = this.s;
        if (r0Var == null) {
            e2.r("protection");
            throw th;
        }
        if (this.v.a()) {
            r0Var.a("RESTORE_SYNC");
        } else {
            r0Var.g = false;
            r0Var.h = false;
            u2 u2Var = r0Var.e;
            u2Var.a = false;
            u2Var.b = false;
            r0Var.d.edit().clear().apply();
            r0Var.a.getWindow().clearFlags(8192);
            r0Var.a.getWindow().clearFlags(128);
        }
        if (this.v.a()) {
            int i3 = this.G;
            r0 r0Var2 = this.s;
            if (r0Var2 == null) {
                e2.r("protection");
                throw th;
            }
            z0 z0Var = r0Var2.c;
            int i4 = z0Var.b.getInt("totalIncidents", z0Var.c.a.size());
            r0 r0Var3 = this.s;
            if (r0Var3 == null) {
                e2.r("protection");
                throw th;
            }
            this.G = Math.max(i3, Math.max(i4, r0Var3.c.c.a.size()));
            r0 r0Var4 = this.s;
            if (r0Var4 == null) {
                e2.r("protection");
                throw th;
            }
            x0 x0Var = (x0) defpackage.a0.z(r0Var4.c.c.a);
            if (x0Var != null && x0Var.d == -1) {
                this.J = "PINNING_DISABLED";
                this.H = true;
            }
        }
        E();
        A();
        r0 r0Var5 = this.s;
        if (r0Var5 == null) {
            e2.r("protection");
            throw th;
        }
        if (r0Var5.c.c.a()) {
            w("PINNING_DISABLED");
        }
        q2 q2Var = new q2(this, new d(this, (byte) 2));
        this.u = q2Var;
        q2Var.b();
        if (!this.K) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            int i5 = Build.VERSION.SDK_INT;
            d3 d3Var = this.b0;
            if (i5 >= 33) {
                registerReceiver(d3Var, intentFilter, 4);
            } else {
                registerReceiver(d3Var, intentFilter);
            }
            this.K = true;
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            h hVar = new h(this);
            this.R = hVar;
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, hVar);
            w0 w0Var9 = this.r;
            if (w0Var9 == null) {
                e2.r("auditLog");
                throw th;
            }
            w0Var9.a("CONTROL", "BACK_HANDLER predictive=true");
        } else {
            w0 w0Var10 = this.r;
            if (w0Var10 == null) {
                e2.r("auditLog");
                throw th;
            }
            w0Var10.a("CONTROL", "BACK_HANDLER predictive=false");
        }
        View childAt = ((ViewGroup) findViewById(android.R.id.content)).getChildAt(0);
        childAt.getClass();
        LinearLayout linearLayout4 = (LinearLayout) childAt;
        Button button4 = new Button(this);
        button4.setText("Asistencia docente");
        button4.setAllCaps(false);
        button4.setMinHeight(k(48));
        button4.setOnClickListener(new e(this, (byte) 3));
        linearLayout4.addView(button4, new LinearLayout.LayoutParams(-1, -2));
        if (i6 >= 30) {
            z = false;
            linearLayout4.setOnApplyWindowInsetsListener(new l((byte) 0));
            linearLayout4.requestApplyInsets();
        } else {
            z = false;
        }
        if (bundle != null) {
            WebView webView9 = this.a;
            if (webView9 == null) {
                e2.r("webView");
                throw th;
            }
            webView9.restoreState(bundle);
            if (this.I && this.v.a()) {
                u(this.J);
                v("RESTORE");
                n("RESTORE");
                return;
            }
            return;
        }
        if (!this.y) {
            WebView webView10 = this.a;
            if (webView10 != null) {
                webView10.loadUrl(getString(sv.edu.ues.fm.navegadorseguro.R.string.campus_url));
                return;
            } else {
                e2.r("webView");
                throw th;
            }
        }
        String str2 = this.A;
        if (str2 == null) {
            str2 = "https://campus.ues.edu.sv/my/";
        }
        WebView webView11 = this.a;
        if (webView11 == null) {
            e2.r("webView");
            throw th;
        }
        webView11.loadUrl(str2);
        w0 w0Var11 = this.r;
        if (w0Var11 == null) {
            e2.r("auditLog");
            throw th;
        }
        boolean z3 = this.A != null ? true : z;
        w0Var11.a("RECOVERY", "ENTRY direct=" + z3 + " url=" + e2.h(str2) + " state=" + ((s0) this.v.a).name());
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        ConnectivityManager connectivityManager;
        x1 x1Var = this.d;
        if (x1Var != null) {
            x1Var.b();
        }
        v vVar = this.Z;
        Handler handler = this.O;
        handler.removeCallbacks(vVar);
        n2 n2Var = this.c;
        if (n2Var != null) {
            n2Var.i = true;
            n2Var.e.shutdownNow();
        }
        r(null);
        LinkedHashMap linkedHashMap = this.a0;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            handler.removeCallbacks((Runnable) it.next());
        }
        linkedHashMap.clear();
        f fVar = this.Q;
        if (fVar != null) {
            handler.removeCallbacks(fVar);
        }
        this.Q = null;
        c("DESTROY", false);
        if (Build.VERSION.SDK_INT >= 33) {
            h hVar = this.R;
            if (hVar != null) {
                getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(hVar);
            }
            this.R = null;
        }
        w0 w0Var = this.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        w0Var.a("LIFECYCLE", "DESTROY changingConfig=" + isChangingConfigurations() + " examState=" + ((s0) this.v.a).name() + " incidents=" + this.G);
        if (this.K) {
            try {
                unregisterReceiver(this.b0);
            } catch (Throwable unused) {
            }
            this.K = false;
        }
        q2 q2Var = this.u;
        if (q2Var != null && q2Var.c && (connectivityManager = q2Var.b) != null) {
            try {
                connectivityManager.unregisterNetworkCallback(q2Var.e);
            } catch (Throwable unused2) {
            }
            q2Var.c = false;
        }
        WebView webView = this.a;
        if (webView == null) {
            e2.r("webView");
            throw null;
        }
        webView.stopLoading();
        webView.loadUrl("about:blank");
        webView.clearHistory();
        webView.removeAllViews();
        webView.destroy();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        AlertDialog alertDialog = this.V;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        x1 x1Var = this.d;
        if (x1Var != null) {
            x1Var.b();
        }
        boolean z = false;
        this.P = false;
        r0 r0Var = this.s;
        if (r0Var != null && r0Var.f) {
            z = true;
        }
        this.Y = z;
        u0 u0Var = this.v;
        if (u0Var.a() && !this.E) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.S = jElapsedRealtime;
            this.T = this.U;
            if (!((PowerManager) getSystemService(PowerManager.class)).isInteractive()) {
                p();
            }
            a("PAUSE", jElapsedRealtime);
        }
        w0 w0Var = this.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        w0Var.a("LIFECYCLE", "PAUSE protected=" + u0Var.a() + " state=" + ((s0) u0Var.a).name());
        r(null);
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        try {
        e3 e3Var;
        super.onResume();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.P = true;
        r0 r0Var = this.s;
        if (r0Var != null && this.Y) {
            r0Var.f = false;
            this.Y = false;
            this.S = 0L;
            this.T = false;
        }
        if (r0Var != null) {
            d();
            if (this.I) {
                u(this.J);
            }
        }
        Handler handler = this.O;
        v vVar = this.Z;
        handler.removeCallbacks(vVar);
        u0 u0Var = this.v;
        if (u0Var.a()) {
            handler.post(vVar);
        }
        f fVar = this.Q;
        if (fVar != null) {
            handler.removeCallbacks(fVar);
        }
        this.Q = null;
        if (!this.E) {
            long j = this.S;
            if (j > 0) {
                long j2 = jElapsedRealtime - j;
                if (j2 < 0) {
                    j2 = 0;
                }
                boolean zA = u0Var.a();
                w0 w0Var = this.r;
                if (w0Var == null) {
                    e2.r("auditLog");
                    throw null;
                }
                boolean z = this.T;
                b2 b2Var = this.W;
                int i = b2Var.a;
                String str = b2Var.d;
                if (str == null) {
                    str = "none";
                }
                w0Var.a("BACKGROUND", "RETURN awayMs=" + j2 + " protected=" + zA + " screenOff=" + z + " episode=" + i + " recorded=" + str);
                if (zA && j2 >= 1500) {
                    boolean z2 = this.T || this.U;
                    r0 r0Var2 = this.s;
                    if (r0Var2 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    boolean zC = r0Var2.c();
                    r0 r0Var3 = this.s;
                    if (r0Var3 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    boolean z3 = r0Var3.e.b;
                    e3 e3Var2 = e3.a;
                    if (z3) {
                        e3Var = e3.b;
                    } else {
                        e3Var = (z2 && zC) ? e3Var2 : e3.c;
                    }
                    if (e3Var == e3Var2) {
                        w0 w0Var2 = this.r;
                        if (w0Var2 == null) {
                            e2.r("auditLog");
                            throw null;
                        }
                        w0Var2.a("INFO", "SCREEN_UNLOCK no_security_incident=true");
                    } else {
                        s("APP_BACKGROUND", "RETURN_CONFIRM", jElapsedRealtime);
                    }
                }
                r0 r0Var4 = this.s;
                if (r0Var4 == null) {
                    e2.r("protection");
                    throw null;
                }
                if (!r0Var4.e.b) {
                    g("RESUME", jElapsedRealtime);
                }
                this.S = 0L;
                this.T = false;
            }
        }
        x();
        w0 w0Var3 = this.r;
        if (w0Var3 != null) {
            w0Var3.a("LIFECYCLE", "RESUME protected=" + u0Var.a() + " state=" + ((s0) u0Var.a).name());
        }
        if (this.H && u0Var.a() && !this.E) {
            this.H = false;
            w(this.J);
        }
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        u0 u0Var = this.v;
        bundle.putString("exam_session_state", ((s0) u0Var.a).name());
        bundle.putInt("incident_count", this.G);
        bundle.putBoolean("pending_incident_notice", this.H);
        bundle.putBoolean("incident_overlay_visible", this.I);
        bundle.putString("last_incident_kind", this.J);
        bundle.putLong("protected_pause_started_at", this.S);
        bundle.putBoolean("screen_off_during_pause", this.T);
        b2 b2Var = this.W;
        bundle.putInt("incident_episode_id", b2Var.a);
        bundle.putBoolean("incident_episode_active", b2Var.b);
        bundle.putLong("incident_episode_started_at", b2Var.c);
        bundle.putString("incident_episode_recorded_kind", b2Var.d);
        bundle.putLong("penalty_end_elapsed", this.L);
        bundle.putInt("penalty_incident_count", this.M);
        bundle.putBoolean("recovery_mode", this.y);
        bundle.putString("last_known_safe_url", this.z);
        bundle.putString("recovery_target_url", this.A);
        bundle.putString("quiz_return_url", this.B);
        r(null);
        WebView webView = this.a;
        if (webView == null) {
            e2.r("webView");
            throw null;
        }
        webView.saveState(bundle);
        w0 w0Var = this.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        w0Var.a("LIFECYCLE", "SAVE examState=" + ((s0) u0Var.a).name() + " incidents=" + this.G);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStop() {
        w0 w0Var = this.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        u0 u0Var = this.v;
        w0Var.a("LIFECYCLE", "STOP protected=" + u0Var.a() + " state=" + ((s0) u0Var.a).name() + " changingConfig=" + isChangingConfigurations());
        if (u0Var.a() && !this.E) {
            r(null);
            if (isChangingConfigurations()) {
                b("CONFIG_CHANGE");
                this.S = 0L;
                this.T = false;
            } else {
                f fVar = this.Q;
                Handler handler = this.O;
                if (fVar != null) {
                    handler.removeCallbacks(fVar);
                }
                f fVar2 = new f(this, (byte) 1);
                this.Q = fVar2;
                handler.postDelayed(fVar2, 800L);
            }
        }
        super.onStop();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        w0 w0Var = this.r;
        if (w0Var != null && i == 20) {
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            u0 u0Var = this.v;
            w0Var.a("BACKGROUND", "UI_HIDDEN protected=" + u0Var.a() + " state=" + ((s0) u0Var.a).name());
        }
        super.onTrimMemory(i);
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (this.v.a() && !this.E) {
            this.O.postDelayed(new f(this, (byte) 0), 700L);
            return;
        }
        w0 w0Var = this.r;
        if (w0Var != null) {
            w0Var.a("DEVICE", "USER_LEAVE_HINT protected=false");
        } else {
            e2.r("auditLog");
            throw null;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        try {
        r0 r0Var;
        super.onWindowFocusChanged(z);
        if (!z || (r0Var = this.s) == null) {
            return;
        }
        if (r0Var == null) {
            e2.r("protection");
            throw null;
        }
        r0Var.f = false;
        d();
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    public final void p() {
        this.T = true;
        this.U = true;
        getSharedPreferences("screen_notice_v12", 0).edit().putBoolean("pending", true).apply();
        w0 w0Var = this.r;
        if (w0Var != null) {
            w0Var.a("INFO", "SCREEN_LOCK no_security_incident=true");
        } else {
            e2.r("auditLog");
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00da  */
    /* JADX WARN: Code duplicated, block: B:96:0x017b  */
    public final void q(String str, String str2) {
        Object b3Var;
        t0 t0Var;
        String str3;
        s0 s0Var = s0.a;
        s0 s0Var2 = s0.c;
        s0 s0Var3 = s0.d;
        r0 r0Var = this.s;
        if (r0Var == null) {
            e2.r("protection");
            throw null;
        }
        if (!r0Var.c.c.a() || this.v.a()) {
            boolean zA = this.v.a();
            u0 u0Var = this.v;
            s0 s0Var4 = (s0) u0Var.a;
            // Nueva fase según la página de Moodle. Reconstruido del bytecode: jadx había perdido
            // los break y comparaba/guardaba la fase actual, por lo que la fase nunca cambiaba.
            s0 nueva = s0Var4;
            if (s0Var4 != s0.e) {
                try {
                    b3Var = new URI(str);
                } catch (Throwable th) {
                    b3Var = new b3(th);
                }
                if (b3Var instanceof b3) {
                    b3Var = null;
                }
                URI uri = (URI) b3Var;
                if (uri != null && u3.v(uri.getHost(), "campus.ues.edu.sv")) {
                    String path = uri.getPath();
                    if (path == null) {
                        path = "";
                    }
                    String lowerCase = path.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    switch (lowerCase) {
                        case "/mod/quiz/summary.php":
                            nueva = s0Var3;
                            break;
                        case "/mod/quiz/startattempt.php":
                            // Sin EXIGIR_CONFIG_SEB la app deja pedir el intento sin configuración;
                            // Moodle puede rechazarlo (SEB requerido). La fase activa se marca
                            // recién en attempt.php, para no quedar "en intento" sin estarlo.
                            nueva = Restricciones.EXIGIR_CONFIG_SEB ? s0Var2 : s0Var4;
                            break;
                        case "/mod/quiz/attempt.php":
                            nueva = s0Var2;
                            break;
                        case "/mod/quiz/processattempt.php":
                            nueva = s0Var4 == s0Var3 ? s0Var3 : s0Var2;
                            break;
                        case "/mod/quiz/view.php": {
                            int iOrdinal = s0Var4.ordinal();
                            nueva = iOrdinal == 2 ? s0Var2 : iOrdinal == 3 ? s0Var3 : s0.b;
                            break;
                        }
                        case "/mod/quiz/review.php":
                            nueva = s0Var4;
                            break;
                        default:
                            switch (s0Var4.ordinal()) {
                                case 0:
                                    nueva = s0Var;
                                    break;
                                case 1:
                                case 4:
                                    nueva = lowerCase.startsWith("/mod/quiz/") ? s0Var4 : s0Var;
                                    break;
                                case 2:
                                case 3:
                                    nueva = s0Var4;
                                    break;
                                default:
                                    throw new r2();
                            }
                            break;
                    }
                }
            }
            s0 s0Var5 = (s0) u0Var.a;
            if (nueva == s0Var5) {
                t0Var = null;
            } else {
                t0Var = new t0(s0Var5, nueva);
                u0Var.a = nueva;
            }
            if (t0Var == null) {
                return;
            }
            boolean zA2 = this.v.a();
            w0 w0Var = this.r;
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            w0Var.a("STATE", str2 + " " + t0Var.a.name() + " -> " + t0Var.b.name());
            if (zA != zA2) {
                if (zA2) {
                    j0 j0Var = this.b;
                    if (j0Var == null) {
                        e2.r("completionDetector");
                        throw null;
                    }
                    j0Var.e++;
                    j0Var.d.edit().putBoolean("active", true).remove("attempt").commit();
                    n2 n2Var = this.c;
                    if (n2Var == null) {
                        e2.r("moodleSeb");
                        throw null;
                    }
                    n2Var.k = true;
                    n2Var.g.edit().putBoolean("attemptOpened", true).apply();
                    n2 n2Var2 = this.c;
                    if (n2Var2 == null) {
                        e2.r("moodleSeb");
                        throw null;
                    }
                    k2 k2Var = n2Var2.l;
                    if (k2Var == null) {
                        str3 = null;
                    } else {
                        if (!k2Var.a.equals(this.B)) {
                            k2Var = null;
                        }
                        if (k2Var != null) {
                            str3 = k2Var.d;
                        } else {
                            str3 = null;
                        }
                    }
                    r0 r0Var2 = this.s;
                    if (r0Var2 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    z0 z0Var = r0Var2.c;
                    y0 y0Var = z0Var.c;
                    if (!y0Var.a()) {
                        y0Var.a.clear();
                        y0Var.b = 0;
                        z0Var.b.edit().clear().putString("quitHash", str3).commit();
                    }
                    this.G = 0;
                    this.H = false;
                    this.I = false;
                    this.J = null;
                    c("NEW_EXAM", true);
                    View view = this.k;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    b2 b2Var = this.W;
                    b2Var.b = false;
                    b2Var.c = 0L;
                    b2Var.d = null;
                    this.S = 0L;
                    this.T = false;
                    w0 w0Var2 = this.r;
                    if (w0Var2 == null) {
                        e2.r("auditLog");
                        throw null;
                    }
                    w0Var2.a("SECURE", "ENTER protected exam phase");
                    r0 r0Var3 = this.s;
                    if (r0Var3 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    r0Var3.a("STATE_" + t0Var.b.name());
                    E();
                    this.O.removeCallbacks(this.Z);
                    this.O.post(this.Z);
                    if (this.P) {
                        r0 r0Var4 = this.s;
                        if (r0Var4 == null) {
                            e2.r("protection");
                            throw null;
                        }
                        r0Var4.d();
                    }
                } else {
                    g("PROTECTED_PHASE_EXIT", SystemClock.elapsedRealtime());
                    this.H = false;
                    c("PROTECTED_PHASE_EXIT", true);
                    if (this.I) {
                        m("PROTECTED_PHASE_EXIT");
                    }
                    w0 w0Var3 = this.r;
                    if (w0Var3 == null) {
                        e2.r("auditLog");
                        throw null;
                    }
                    w0Var3.a("SECURE", "EXIT protected exam phase incidents=" + this.G);
                    r0 r0Var5 = this.s;
                    if (r0Var5 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    r0Var5.b("STATE_" + t0Var.b.name());
                    x1 x1Var = this.d;
                    if (x1Var == null) {
                        e2.r("incidentAlarm");
                        throw null;
                    }
                    x1Var.b();
                    this.O.removeCallbacks(this.Z);
                    E();
                    r0 r0Var6 = this.s;
                    if (r0Var6 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    if (r0Var6.c.c.a()) {
                        w("PINNING_DISABLED");
                    }
                }
            }
            if (zA2) {
                t0Var.b.name();
                r(null);
            } else if (zA && !zA2) {
                this.y = false;
                e("STATE_" + t0Var.b.name());
                w0 w0Var4 = this.r;
                if (w0Var4 == null) {
                    e2.r("auditLog");
                    throw null;
                }
                w0Var4.a("SESSION", "CLOSED state=" + t0Var.b.name() + " incidents=" + this.G);
            }
            D();
            A();
        }
    }

    public final void r(Long l) {
        if (this.E) {
            return;
        }
        u0 u0Var = this.v;
        if (u0Var.a()) {
            long jLongValue = l != null ? l.longValue() : t(this);
            if (jLongValue < 0) {
                jLongValue = 0;
            }
            CookieManager.getInstance().flush();
            u0 u0Var2 = this.t;
            if (u0Var2 == null) {
                e2.r("protectedSessionStore");
                throw null;
            }
            String strName = ((s0) u0Var.a).name();
            int i = this.G;
            String str = this.J;
            String str2 = this.z;
            String str3 = this.A;
            boolean z = this.H || this.I || jLongValue > 0;
            int i2 = this.M;
            long jCurrentTimeMillis = System.currentTimeMillis();
            strName.getClass();
            SharedPreferences.Editor sharedPreferences$EditorPutString = ((SharedPreferences) u0Var2.a).edit().putBoolean("active", true).putString("exam_state", strName);
            if (i < 0) {
                i = 0;
            }
            sharedPreferences$EditorPutString.putInt("incident_count", i).putString("last_incident_kind", str).putString("last_safe_url", str2).putString("recovery_target_url", str3).putBoolean("pending_notice", z).putInt("penalty_incident_count", i2 >= 0 ? i2 : 0).putLong("penalty_remaining_ms", jLongValue < 0 ? 0L : jLongValue).putLong("updated_at_wall_ms", jCurrentTimeMillis).commit();
        }
    }

    public final void s(String str, String str2, long j) {
        a2 a2Var;
        r0 r0Var;
        if (str.equals("SCREEN_OFF")) {
            p();
            return;
        }
        if (!Restricciones.INCIDENCIAS) {
            w0 w0Var0 = this.r;
            if (w0Var0 != null) {
                w0Var0.a("INFO", "INCIDENT_SWITCHED_OFF kind=" + str + " source=" + str2);
            }
            return;
        }
        if (e2.p("APP_LEAVE", "APP_BACKGROUND").contains(str) && (this.T || this.U || !((PowerManager) getSystemService(PowerManager.class)).isInteractive() || ((KeyguardManager) getSystemService(KeyguardManager.class)).isKeyguardLocked())) {
            w0 w0Var = this.r;
            if (w0Var != null) {
                w0Var.a("INFO", "SCREEN_LOCK_CALLBACK_IGNORED kind=".concat(str));
                return;
            } else {
                e2.r("auditLog");
                throw null;
            }
        }
        if (!str.equals("PINNING_DISABLED") && (r0Var = this.s) != null) {
            if (r0Var.f) {
                return;
            }
            u2 u2Var = r0Var.e;
            // Con fijación activa, solo cuenta si la fijación estaba confirmada (comportamiento
            // original). Sin fijación no hay confirmación que esperar.
            if (Restricciones.FIJAR_PANTALLA && (u2Var.b || !u2Var.a)) {
                return;
            }
        }
        a(str2, j);
        b2 b2Var = this.W;
        b2Var.getClass();
        b2Var.a(j);
        String str3 = b2Var.d;
        if (str3 != null) {
            a2Var = new a2(b2Var.a, str, str3, false);
        } else {
            b2Var.d = str;
            a2Var = new a2(b2Var.a, str, null, true);
        }
        boolean z = a2Var.b;
        int i = a2Var.a;
        if (!z) {
            if (str.equals("PINNING_DISABLED")) {
                this.J = str;
                this.H = true;
                r(null);
            }
            w0 w0Var2 = this.r;
            if (w0Var2 == null) {
                e2.r("auditLog");
                throw null;
            }
            w0Var2.a("DEDUP", str + " episode=" + i + " existing=" + a2Var.d + " source=" + str2);
            return;
        }
        int i2 = this.G + 1;
        this.G = i2;
        r0 r0Var2 = this.s;
        if (r0Var2 == null) {
            e2.r("protection");
            throw null;
        }
        r0Var2.c.b.edit().putInt("totalIncidents", i2).commit();
        this.J = str;
        this.H = true;
        w0 w0Var3 = this.r;
        if (w0Var3 == null) {
            e2.r("auditLog");
            throw null;
        }
        w0Var3.a("INCIDENT", str + " count=" + this.G + " episode=" + i + " source=" + str2 + " state=" + ((s0) this.v.a).name());
        "INCIDENT_".concat(str);
        r(null);
        D();
    }

    public final void u(String str) {
        B(str);
        WebView webView = this.a;
        if (webView == null) {
            e2.r("webView");
            throw null;
        }
        webView.clearFocus();
        View view = this.k;
        if (view == null) {
            e2.r("incidentOverlay");
            throw null;
        }
        view.setVisibility(0);
        View view2 = this.k;
        if (view2 == null) {
            e2.r("incidentOverlay");
            throw null;
        }
        view2.bringToFront();
        View view3 = this.k;
        if (view3 == null) {
            e2.r("incidentOverlay");
            throw null;
        }
        view3.setFocusableInTouchMode(true);
        View view4 = this.k;
        if (view4 != null) {
            view4.requestFocus();
        } else {
            e2.r("incidentOverlay");
            throw null;
        }
    }

    public final void v(String str) {
        CountDownTimer countDownTimer = this.N;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.N = null;
        long jT = t(this);
        if (jT > 0) {
            h(jT);
            this.N = new w(jT, this).start();
            return;
        }
        if (this.L > 0) {
            w0 w0Var = this.r;
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            w0Var.a("PENALTY", "COMPLETE incident=" + this.M + " source=" + str);
        }
        this.L = 0L;
        h(0L);
        r(0L);
    }

    public final void w(String str) {
        u0 u0Var = this.v;
        if (!u0Var.a()) {
            r0 r0Var = this.s;
            if (r0Var == null) {
                e2.r("protection");
                throw null;
            }
            if (!r0Var.c.c.a()) {
                return;
            }
        }
        this.I = true;
        u(str);
        y();
        n("SHOW");
        w0 w0Var = this.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        if (str == null) {
            str = "UNKNOWN";
        }
        w0Var.a("OVERLAY", "SHOW kind=" + str + " incidents=" + this.G + " state=" + ((s0) u0Var.a).name());
        r(null);
    }

    public final void x() {
        if (this.U && this.P) {
            r0 r0Var = this.s;
            if (r0Var == null) {
                e2.r("protection");
                throw null;
            }
            if (r0Var.e.b || r0Var.c.c.a()) {
                f();
                return;
            }
            r0 r0Var2 = this.s;
            if (r0Var2 == null) {
                e2.r("protection");
                throw null;
            }
            if (!r0Var2.c() || this.I || this.F || ((KeyguardManager) getSystemService(KeyguardManager.class)).isKeyguardLocked()) {
                return;
            }
            f();
            u0 u0Var = this.v;
            if (!u0Var.a() || ((s0) u0Var.a) == s0.e) {
                return;
            }
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setTitle("Puedes continuar el examen").setMessage("La pantalla estuvo bloqueada. El tiempo del cuestionario sigue transcurriendo.").setPositiveButton("Continuar", (DialogInterface.OnClickListener) null).create();
            this.V = alertDialogCreate;
            alertDialogCreate.setOnDismissListener(new n(this, alertDialogCreate));
            alertDialogCreate.show();
            this.O.postDelayed(new o(alertDialogCreate, (byte) 0), 30000L);
        }
    }

    public final void y() {
        long j;
        int i = this.G;
        if (i <= 0) {
            h(0L);
            return;
        }
        if (this.M != i) {
            CountDownTimer countDownTimer = this.N;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.N = null;
            int i2 = this.G;
            this.M = i2;
            String str = this.J;
            if (i2 <= 0) {
                j = 0;
            } else if (i2 == 1 || i2 == 2) {
                j = 30000;
            } else if (i2 == 3) {
                j = 60000;
            } else {
                j = i2 == 4 ? 120000L : 300000L;
            }
            long j2 = (!e2.a(str, "PINNING_DISABLED") || i2 <= 0 || j >= 30000) ? j : 30000L;
            if (!Restricciones.PENALIZACIONES) {
                j2 = 0L;
            }
            this.L = j2 > 0 ? SystemClock.elapsedRealtime() + j2 : 0L;
            this.D = -1L;
            w0 w0Var = this.r;
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            int i3 = this.G;
            String str2 = this.J;
            if (str2 == null) {
                str2 = "UNKNOWN";
            }
            w0Var.a("PENALTY", "START incident=" + i3 + " durationMs=" + j2 + " kind=" + str2);
            r(Long.valueOf(j2));
        }
        v("SHOW");
    }

    /**
     * Salida después de entregar el examen cuando Restricciones.SALIDA_CON_CONTRASENA está
     * apagada. Hace los mismos pasos que la salida con contraseña (q, caso 0), sin pedirla.
     */
    public final boolean salidaPideContrasena() {
        if (!Restricciones.SALIDA_CON_CONTRASENA) {
            return false;
        }
        r0 r0Var = this.s;
        // Solo si el cuestionario cargó una contraseña de salida (configuración SEB). Si no
        // hay ninguna, nadie podría escribirla y el alumno quedaría atrapado al terminar.
        return r0Var == null || e2.f(r0Var.c.b.getString("quitHash", null));
    }

    public final void salirTrasEntrega() {
        if (((s0) this.v.a) != s0.e) {
            return;
        }
        w0 w0Var = this.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        w0Var.a("COMPLETION", "EXIT_AUTHORIZED method=" + (Restricciones.SALIDA_CON_CONTRASENA ? "NO_QUIT_PASSWORD_LOADED" : "NO_PASSWORD_SWITCH"));
        this.E = true;
        this.H = false;
        b("COMPLETED_EXIT");
        c("COMPLETED_EXIT", true);
        this.O.removeCallbacks(this.Z);
        x1 x1Var = this.d;
        if (x1Var == null) {
            e2.r("incidentAlarm");
            throw null;
        }
        x1Var.b();
        r0 r0Var = this.s;
        if (r0Var == null) {
            e2.r("protection");
            throw null;
        }
        r0Var.b("COMPLETED_EXIT");
        e("COMPLETED_EXIT");
        j0 j0Var = this.b;
        if (j0Var == null) {
            e2.r("completionDetector");
            throw null;
        }
        j0Var.e++;
        j0Var.d.edit().clear().commit();
        finishAffinity();
    }

    public final void z(String str) {
        try {
        String str2;
        String path = Uri.parse(str).getPath();
        boolean z = false;
        if (!e2.a(path, "/mod/quiz/view.php")) {
            if (e2.p("/mod/quiz/startattempt.php", "/mod/quiz/attempt.php", "/mod/quiz/processattempt.php", "/mod/quiz/summary.php").contains(path)) {
                return;
            }
            this.C = false;
            return;
        }
        n2 n2Var = this.c;
        if (n2Var == null) {
            e2.r("moodleSeb");
            throw null;
        }
        k2 k2Var = n2Var.l;
        if (k2Var != null && k2Var.a.equals(x2.a(str)) && (str2 = k2Var.d) != null) {
            Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{64}");
            patternCompile.getClass();
            if (patternCompile.matcher(str2).matches() && !str2.equalsIgnoreCase(e2.q(""))) {
                z = true;
            }
        }
        this.C = z;
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }
}
