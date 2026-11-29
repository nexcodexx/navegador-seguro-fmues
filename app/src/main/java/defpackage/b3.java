package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class b3 implements Serializable {
    public final Throwable a;

    public b3(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b3) {
            return this.a.equals(((b3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.a + ')';
    }
}
