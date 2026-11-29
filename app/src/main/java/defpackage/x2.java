package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x2 {
    public static final Set a = e2.p("/mod/quiz/attempt.php", "/mod/quiz/startattempt.php", "/mod/quiz/processattempt.php", "/mod/quiz/summary.php", "/mod/quiz/review.php");

    public static String a(String str) {
        if (!m3.z(str)) {
            try {
                URI uri = new URI(str);
                if (u3.v(uri.getScheme(), "https") && u3.v(uri.getHost(), "campus.ues.edu.sv")) {
                    String rawPath = uri.getRawPath();
                    if (rawPath == null) {
                        rawPath = "";
                    }
                    String lowerCase = rawPath.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    Map mapB = b(uri.getRawQuery());
                    String str2 = lowerCase.equals("/mod/quiz/view.php") ? (String) mapB.get("id") : a.contains(lowerCase) ? (String) mapB.get("cmid") : null;
                    if (str2 != null && !m3.z(str2)) {
                        for (int i = 0; i < str2.length(); i++) {
                            if (Character.isDigit(str2.charAt(i))) {
                            }
                        }
                        return "https://campus.ues.edu.sv/mod/quiz/view.php?id=" + str2;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static Map b(String str) {
        if (str == null || m3.z(str)) {
            return p0.a;
        }
        List<String> listA = m3.A(str, new char[]{'&'}, 6);
        ArrayList arrayList = new ArrayList();
        for (String str2 : listA) {
            int iY = m3.y(str2, '=');
            t2 t2Var = iY <= 0 ? null : new t2(str2.substring(0, iY), str2.substring(iY + 1));
            if (t2Var != null) {
                arrayList.add(t2Var);
            }
        }
        return h2.w(arrayList);
    }
}
