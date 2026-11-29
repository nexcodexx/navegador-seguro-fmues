package defpackage;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z2 {
    public static final a3 a;

    static {
        a3 a3Var = null;
        try {
            a3Var = (a3) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (a3Var == null) {
            a3Var = new a3();
        }
        a = a3Var;
    }
}
