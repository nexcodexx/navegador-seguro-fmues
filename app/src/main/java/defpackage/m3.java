package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class m3 extends u3 {
    public static List A(String str, char[] cArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        str.getClass();
        if (cArr.length != 1) {
            l0 l0Var = new l0(str, i2, new v3(cArr));
            ArrayList arrayList = new ArrayList(c0.w(new k3(l0Var)));
            k0 k0Var = new k0(l0Var);
            while (k0Var.hasNext()) {
                d2 d2Var = (d2) k0Var.next();
                arrayList.add(str.subSequence(d2Var.a, d2Var.b + 1).toString());
            }
            return arrayList;
        }
        String strValueOf = String.valueOf(cArr[0]);
        int iX = x(str, strValueOf, 0, false);
        if (iX == -1 || i2 == 1) {
            return e2.k(str.toString());
        }
        boolean z = i2 > 0;
        ArrayList arrayList2 = new ArrayList(z ? i2 : 10);
        int length = 0;
        do {
            arrayList2.add(str.subSequence(length, iX).toString());
            length = strValueOf.length() + iX;
            if (z && arrayList2.size() == i2 - 1) {
                break;
            }
            iX = x(str, strValueOf, length, false);
        } while (iX != -1);
        arrayList2.add(str.subSequence(length, str.length()).toString());
        return arrayList2;
    }

    public static String B(String str, char c) {
        str.getClass();
        str.getClass();
        int iIndexOf = str.indexOf(c, 0);
        return iIndexOf == -1 ? str : str.substring(0, iIndexOf);
    }

    public static String C(String str, int i) {
        str.getClass();
        if (i < 0) {
            r.b("Requested character count ", i);
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static CharSequence D(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zJ = e2.j(str.charAt(!z ? i : length));
            if (z) {
                if (!zJ) {
                    break;
                }
                length--;
            } else if (zJ) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1);
    }

    public static boolean w(String str, String str2, boolean z) {
        return x(str, str2, 0, z) >= 0;
    }

    /**
     * indexOf de Kotlin (StringsKt.indexOf). La versión descompilada no tenía el "break" al
     * llegar al final del rango: si el texto no aparecía, el bucle no terminaba nunca (se
     * colgaba al leer la configuración SEB, en la búsqueda de "<!ENTITY"). Reescrita con la
     * misma semántica: primera posición >= i donde aparece str, o -1.
     */
    public static final int x(CharSequence charSequence, String str, int i, boolean z) {
        str.getClass();
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        String texto = charSequence.toString();
        int desde = Math.max(i, 0);
        int ultimo = texto.length() - str.length();
        for (int k = desde; k <= ultimo; k++) {
            if (texto.regionMatches(z, k, str, 0, str.length())) {
                return k;
            }
        }
        return -1;
    }

    public static int y(String str, char c) {
        str.getClass();
        return str.indexOf(c, 0);
    }

    public static boolean z(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!e2.j(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
