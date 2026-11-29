package defpackage;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ j0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ h0(int i, j0 j0Var, String str, String str2, boolean z) {
        this.a = i;
        this.b = j0Var;
        this.c = str;
        this.d = str2;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.b;
        int i = j0Var.f;
        int i2 = this.a;
        if (i2 == i) {
            j0Var.a(i2, this.c, this.d, this.e);
        }
    }
}
