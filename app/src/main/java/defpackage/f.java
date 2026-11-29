package defpackage;

import android.os.PowerManager;
import android.os.SystemClock;
import android.widget.Toast;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BrowserActivity b;

    public /* synthetic */ f(BrowserActivity browserActivity, byte b) {
        this.a = b;
        this.b = browserActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        BrowserActivity browserActivity = this.b;
        switch (b) {
            case 0:
                if (!browserActivity.v.a() || browserActivity.E || browserActivity.P) {
                    return;
                }
                browserActivity.s("APP_LEAVE", "USER_LEAVE_HINT", SystemClock.elapsedRealtime());
                return;
            case 1:
                u0 u0Var = browserActivity.v;
                if (!u0Var.a() || browserActivity.P || browserActivity.isChangingConfigurations()) {
                    return;
                }
                Object systemService = browserActivity.getSystemService("power");
                systemService.getClass();
                boolean zIsInteractive = ((PowerManager) systemService).isInteractive();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                w0 w0Var = browserActivity.r;
                if (w0Var == null) {
                    e2.r("auditLog");
                    throw null;
                }
                boolean z = browserActivity.P;
                b2 b2Var = browserActivity.W;
                int i = b2Var.a;
                String str = b2Var.d;
                if (str == null) {
                    str = "none";
                }
                w0Var.a("BACKGROUND", "PROBE resumed=" + z + " interactive=" + zIsInteractive + " episode=" + i + " recorded=" + str + " state=" + ((s0) u0Var.a).name());
                if (zIsInteractive) {
                    browserActivity.s("APP_BACKGROUND", "PROBE", jElapsedRealtime);
                    return;
                }
                return;
            default:
                int i2 = BrowserActivity.c0;
                Toast.makeText(browserActivity, "Carga la configuración de este cuestionario con contraseña de salida de Moodle antes de iniciar.", 1).show();
                return;
        }
    }
}
