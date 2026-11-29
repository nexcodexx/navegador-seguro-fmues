package defpackage;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class z1 {
    public final int a;
    public final long b;
    public final String c;

    public z1(int i, long j, String str) {
        this.a = i;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return this.a == z1Var.a && this.b == z1Var.b && e2.a(this.c, z1Var.c);
    }

    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "EndResult(episodeId=" + this.a + ", durationMs=" + this.b + ", recordedKind=" + this.c + ")";
    }
}
