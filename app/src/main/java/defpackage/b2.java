package defpackage;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {
    public int a;
    public boolean b;
    public long c;
    public String d;

    public final y1 a(long j) {
        boolean z = this.b;
        int i = this.a;
        if (z) {
            return new y1(i, false);
        }
        int i2 = i + 1;
        this.a = i2;
        this.b = true;
        this.c = j;
        this.d = null;
        return new y1(i2, true);
    }
}
