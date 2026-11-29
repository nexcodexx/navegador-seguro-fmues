package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class k3 implements Iterable {
    public final /* synthetic */ l0 a;

    public k3(l0 l0Var) {
        this.a = l0Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new k0(this.a);
    }
}
