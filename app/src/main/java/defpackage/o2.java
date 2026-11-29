package defpackage;

import java.net.URI;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o2 {
    public static final Set a;

    static {
        Set setSingleton = Collections.singleton("campus.ues.edu.sv");
        setSingleton.getClass();
        a = setSingleton;
    }

    public static boolean a(String str) {
        Object b3Var;
        String lowerCase;
        boolean z = false;
        if (m3.z(str)) {
            return false;
        }
        try {
            URI uri = new URI(m3.D(str).toString());
            String scheme = uri.getScheme();
            String lowerCase2 = null;
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            String host = uri.getHost();
            if (host != null) {
                lowerCase2 = host.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
            }
            if (e2.a(lowerCase, "https") && lowerCase2 != null && a.contains(lowerCase2)) {
                z = true;
            }
            b3Var = Boolean.valueOf(z);
        } catch (Throwable th) {
            b3Var = new b3(th);
        }
        Object obj = Boolean.FALSE;
        if (b3Var instanceof b3) {
            b3Var = obj;
        }
        return ((Boolean) b3Var).booleanValue();
    }
}
