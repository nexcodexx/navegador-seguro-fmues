package defpackage;

import android.os.CountDownTimer;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class w extends CountDownTimer {
    public final /* synthetic */ BrowserActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(long j, BrowserActivity browserActivity) {
        super(j, 250L);
        this.a = browserActivity;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        BrowserActivity browserActivity = this.a;
        browserActivity.L = 0L;
        browserActivity.D = 0L;
        browserActivity.h(0L);
        browserActivity.r(0L);
        w0 w0Var = browserActivity.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        w0Var.a("PENALTY", "COMPLETE incident=" + browserActivity.M + " source=TIMER");
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        int i = BrowserActivity.c0;
        BrowserActivity browserActivity = this.a;
        browserActivity.h(j);
        long j2 = j / 1000;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 != browserActivity.D) {
            browserActivity.D = j2;
            browserActivity.r(Long.valueOf(j));
        }
    }
}
