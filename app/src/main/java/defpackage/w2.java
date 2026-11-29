package defpackage;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class w2 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final int g;
    public final long h;
    public final long i;

    public w2(String str, int i, String str2, String str3, String str4, boolean z, int i2, long j, long j2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = i2;
        this.h = j;
        this.i = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) obj;
        return e2.a(this.a, w2Var.a) && this.b == w2Var.b && e2.a(this.c, w2Var.c) && e2.a(this.d, w2Var.d) && e2.a(this.e, w2Var.e) && this.f == w2Var.f && this.g == w2Var.g && this.h == w2Var.h && this.i == w2Var.i;
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return Long.hashCode(this.i) + ((Long.hashCode(this.h) + ((Integer.hashCode(this.g) + ((Boolean.hashCode(this.f) + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Snapshot(examStateName=" + this.a + ", incidentCount=" + this.b + ", lastIncidentKind=" + this.c + ", lastKnownSafeUrl=" + this.d + ", recoveryTargetUrl=" + this.e + ", pendingIncidentNotice=" + this.f + ", penaltyIncidentCount=" + this.g + ", penaltyRemainingMs=" + this.h + ", updatedAtWallMs=" + this.i + ")";
    }
}
