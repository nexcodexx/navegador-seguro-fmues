package defpackage;

import android.media.ToneGenerator;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x1 b;

    public /* synthetic */ w1(x1 x1Var, byte b) {
        this.a = b;
        this.b = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x1 x1Var = this.b;
        switch (b) {
            case 0:
                ToneGenerator toneGenerator = x1Var.c;
                if (toneGenerator != null) {
                    toneGenerator.startTone(0, 700);
                }
                break;
            default:
                x1Var.b();
                break;
        }
    }
}
