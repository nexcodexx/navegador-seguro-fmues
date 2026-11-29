package defpackage;

import sv.edu.ues.fm.navegadorseguro.R;

import android.widget.TextView;
import android.widget.Toast;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {
    public final /* synthetic */ BrowserActivity a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ p(BrowserActivity browserActivity, boolean z) {
        this.a = browserActivity;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = BrowserActivity.c0;
        BrowserActivity browserActivity = this.a;
        u0 u0Var = browserActivity.v;
        boolean z = browserActivity.w;
        boolean z2 = this.b;
        boolean z3 = (z && z2 == browserActivity.x) ? false : true;
        browserActivity.w = true;
        browserActivity.x = z2;
        TextView textView = browserActivity.f;
        if (textView == null) {
            e2.r("connectionText");
            throw null;
        }
        textView.setText(z2 ? "Conectado" : "Sin conexión");
        TextView textView2 = browserActivity.f;
        if (textView2 == null) {
            e2.r("connectionText");
            throw null;
        }
        textView2.setTextColor(browserActivity.getColor(z2 ? R.color.white : R.color.fmues_red));
        if (z3) {
            w0 w0Var = browserActivity.r;
            if (w0Var == null) {
                e2.r("auditLog");
                throw null;
            }
            String str = z2 ? "AVAILABLE" : "LOST";
            w0Var.a("NETWORK", str + " protected=" + u0Var.a() + " state=" + ((s0) u0Var.a).name());
            if (z && u0Var.a()) {
                Toast.makeText(browserActivity, z2 ? "Conexión restablecida." : "Sin conexión. El intento permanece protegido.", 1).show();
            }
        }
    }
}
