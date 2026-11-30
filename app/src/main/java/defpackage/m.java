package defpackage;

import android.webkit.DownloadListener;
import android.widget.Toast;
import sv.edu.ues.fm.navegadorseguro.Bitacora;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements DownloadListener {
    public final /* synthetic */ BrowserActivity a;

    public /* synthetic */ m(BrowserActivity browserActivity) {
        this.a = browserActivity;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        BrowserActivity browserActivity = this.a;
        n2 n2Var = browserActivity.c;
        if (n2Var == null) {
            e2.r("moodleSeb");
            throw null;
        }
        str.getClass();
        if (n2Var.a(str)) {
            return;
        }
        w0 w0Var = browserActivity.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        if (Bitacora.registrar(str)) {
            w0Var.b("DOWNLOAD", e2.h(str));
        }
        Toast.makeText(browserActivity, "Las descargas están bloqueadas en esta versión segura.", 1).show();
    }
}
