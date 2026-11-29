package defpackage;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {
    public final long a;
    public final long b;
    public final int c;
    public long d;

    public x0(long j, long j2, int i, long j3) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = j3;
    }

    public final long a(long j, long j2, int i) {
        long j3 = this.d;
        if (j3 >= 0) {
            return j3;
        }
        int i2 = this.c;
        if (i2 >= 0 && i2 == i) {
            long j4 = this.b;
            if (j2 >= j4) {
                return j2 - j4;
            }
        }
        long j5 = j - this.a;
        if (j5 < 0) {
            return 0L;
        }
        return j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.a == x0Var.a && this.b == x0Var.b && this.c == x0Var.c && this.d == x0Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((Integer.hashCode(this.c) + ((Long.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Exit(wall=" + this.a + ", elapsed=" + this.b + ", boot=" + this.c + ", duration=" + this.d + ")";
    }
}
