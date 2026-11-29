package defpackage;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y2 {
    public static final Set a;
    public static final Set b;
    public static final Set c;

    static {
        Set setSingleton = Collections.singleton("campus.ues.edu.sv");
        setSingleton.getClass();
        a = setSingleton;
        b = e2.p("/mod/quiz/attempt.php", "/mod/quiz/summary.php");
        c = e2.p("attempt", "cmid", "page", "preview");
    }

    /**
     * ¿Es válido el parámetro de URL dentro de un intento de examen?
     * attempt/cmid/page: no vacío y solo dígitos. preview: "0" o "1". Otro: no.
     * Reescrito a partir del bytecode (jadx había perdido los "return false").
     */
    public static boolean a(String str, String str2) {
        switch (str) {
            case "attempt":
            case "cmid":
            case "page":
                if (m3.z(str2)) {
                    return false;
                }
                for (int i = 0; i < str2.length(); i++) {
                    if (!Character.isDigit(str2.charAt(i))) {
                        return false;
                    }
                }
                return true;
            case "preview":
                return str2.equals("0") || str2.equals("1");
            default:
                return false;
        }
    }}
