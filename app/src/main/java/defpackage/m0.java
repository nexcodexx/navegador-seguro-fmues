package defpackage;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public m0(boolean z, boolean z2, String str, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = z3;
    }

    public final boolean a() {
        return this.a && this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.a == m0Var.a && this.b == m0Var.b && this.c.equals(m0Var.c) && this.d == m0Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DiagnosticResult(hasInternet=" + this.a + ", hasWebView=" + this.b + ", webViewVersion=" + this.c + ", managedLockTask=" + this.d + ")";
    }
}
