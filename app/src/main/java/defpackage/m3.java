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

    public static final int x(CharSequence charSequence, String str, int i, boolean z) {
        String str2;
        boolean z2;
        boolean zRegionMatches;
        str.getClass();
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        d2 d2Var = new d2(i, length, 1);
        boolean z3 = charSequence instanceof String;
        int i2 = d2Var.b;
        if (z3) {
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    String str3 = (String) charSequence;
                    int length3 = str.length();
                    if (z) {
                        str2 = str;
                        z2 = z;
                        zRegionMatches = str2.regionMatches(z2, 0, str3, i3, length3);
                    } else {
                        zRegionMatches = str.regionMatches(0, str3, i3, length3);
                        str2 = str;
                        z2 = z;
                    }
                    if (zRegionMatches) {
                        return i3;
                    }
                    if (i3 != i2) {
                        i3++;
                        str = str2;
                        z = z2;
                    }
                }
            }
        } else if (i <= i2) {
            while (true) {
                int length4 = str.length();
                if (i >= 0 && str.length() - length4 >= 0 && i <= charSequence.length() - length4) {
                    for (int i4 = 0; i4 < length4; i4++) {
                        if (e2.g(str.charAt(i4), charSequence.charAt(i + i4), z)) {
                        }
                    }
                    return i;
                }
                if (i != i2) {
                    i++;
                }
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
