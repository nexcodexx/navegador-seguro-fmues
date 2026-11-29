package defpackage;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class a2 {
    public final int a;
    public final boolean b;
    public final String c;
    public final String d;

    public a2(int i, String str, String str2, boolean z) {
        this.a = i;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) obj;
        return this.a == a2Var.a && this.b == a2Var.b && this.c.equals(a2Var.c) && e2.a(this.d, a2Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31)) * 31)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "RecordDecision(episodeId=" + this.a + ", shouldRecord=" + this.b + ", kind=" + this.c + ", existingKind=" + this.d + ")";
    }
}
