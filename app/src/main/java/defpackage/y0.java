package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {
    public final ArrayList a;
    public int b;

    public y0(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
    }

    public final boolean a() {
        ArrayList arrayList = this.a;
        return !arrayList.isEmpty() && this.b < arrayList.size();
    }

    public final boolean b(long j, long j2, int i) {
        x0 x0Var = (x0) a0.z(this.a);
        if (x0Var == null) {
            return false;
        }
        if (x0Var.d >= 0) {
            x0Var = null;
        }
        x0 x0Var2 = x0Var;
        if (x0Var2 == null) {
            return false;
        }
        x0Var2.d = x0Var2.a(j, j2, i);
        return true;
    }
}
