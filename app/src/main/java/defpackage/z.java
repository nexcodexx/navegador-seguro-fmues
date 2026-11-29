package defpackage;

import java.util.ArrayList;
import java.util.List;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements y {
    static {
        List listV = b0.v(d.class, k1.class, v3.class, o1.class, p1.class, q1.class, r1.class, s1.class, t1.class, u1.class, a1.class, b1.class, c1.class, d1.class, e1.class, f1.class, g1.class, h1.class, i1.class, j1.class, l1.class, m1.class, n1.class);
        ArrayList arrayList = new ArrayList(c0.w(listV));
        int i = 0;
        for (Object obj : listV) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new t2((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        h2.w(arrayList);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z) && e2.i(this).equals(e2.i((z) obj));
    }

    public final int hashCode() {
        return e2.i(this).hashCode();
    }

    public final String toString() {
        return BrowserActivity.class + " (Kotlin reflection is not available)";
    }
}
