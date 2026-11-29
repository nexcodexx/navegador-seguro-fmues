package defpackage;

import android.window.OnBackInvokedCallback;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements OnBackInvokedCallback {
    public final /* synthetic */ BrowserActivity a;

    public /* synthetic */ h(BrowserActivity browserActivity) {
        this.a = browserActivity;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        BrowserActivity browserActivity = this.a;
        int i = BrowserActivity.c0;
        browserActivity.l();
    }
}
