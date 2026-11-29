package defpackage;

import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Runnable {
    public final /* synthetic */ BrowserActivity a;

    public v(BrowserActivity browserActivity) {
        this.a = browserActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
        BrowserActivity browserActivity = this.a;
        if (!browserActivity.v.a() || browserActivity.E) {
            return;
        }
        browserActivity.d();
        browserActivity.O.postDelayed(this, 500L);
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }
}
