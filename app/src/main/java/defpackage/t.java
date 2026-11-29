package defpackage;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends WebChromeClient {
    public final /* synthetic */ BrowserActivity a;

    public t(BrowserActivity browserActivity) {
        this.a = browserActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        BrowserActivity browserActivity = this.a;
        ProgressBar progressBar = browserActivity.e;
        if (progressBar == null) {
            e2.r("progressBar");
            throw null;
        }
        progressBar.setProgress(i);
        ProgressBar progressBar2 = browserActivity.e;
        if (progressBar2 != null) {
            progressBar2.setVisibility((1 > i || i >= 100) ? 8 : 0);
        } else {
            e2.r("progressBar");
            throw null;
        }
    }
}
