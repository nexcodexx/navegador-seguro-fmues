package defpackage;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.webkit.WebView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e2 {
    public static final Object[] a = new Object[0];

    public static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static String b(Object obj) {
        List listAsList;
        if (!(obj instanceof Map)) {
            if (obj instanceof List) {
                return a0.y((Iterable) obj, ",", "[", "]", new r((byte) 2), 24);
            }
            if (!(obj instanceof String)) {
                return obj.toString();
            }
            return "\"" + obj + "\"";
        }
        Set setEntrySet = ((Map) obj).entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setEntrySet) {
            Map.Entry map$Entry = (Map.Entry) obj2;
            if (map$Entry.getValue() instanceof Map) {
                Object value = map$Entry.getValue();
                value.getClass();
                if (((Map) value).isEmpty()) {
                    continue;
                }
            }
            arrayList.add(obj2);
        }
        String.CASE_INSENSITIVE_ORDER.getClass();
        j2 j2Var = new j2();
        if (arrayList.size() <= 1) {
            listAsList = a0.C(arrayList);
        } else {
            Object[] array = arrayList.toArray(new Object[0]);
            array.getClass();
            if (array.length > 1) {
                Arrays.sort(array, j2Var);
            }
            listAsList = Arrays.asList(array);
            listAsList.getClass();
        }
        return a0.y(listAsList, ",", "{", "}", new r((byte) 1), 24);
    }

    public static ArrayList c(Element element) {
        d2 d2VarU = u(0, element.getChildNodes().getLength());
        ArrayList arrayList = new ArrayList();
        Iterator it = d2VarU.iterator();
        while (true) {
            c2 c2Var = (c2) it;
            if (!c2Var.c) {
                return arrayList;
            }
            Node nodeItem = element.getChildNodes().item(c2Var.nextInt());
            Element element2 = nodeItem instanceof Element ? (Element) nodeItem : null;
            if (element2 != null) {
                arrayList.add(element2);
            }
        }
    }

    public static final void d(Closeable closeable, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th != th2) {
                    Integer num = f2.a;
                    if (num == null || num.intValue() >= 19) {
                        th.addSuppressed(th2);
                        return;
                    }
                    Method method = v2.a;
                    if (method != null) {
                        method.invoke(th, th2);
                    }
                }
            }
        }
    }

    public static int e(int i, int i2) {
        if (i2 >= 0) {
            if (i < 0) {
                return 0;
            }
            return i > i2 ? i2 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i2 + " is less than minimum 0.");
    }

    public static boolean f(String str) {
        try {
        if (str == null) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{64}");
        patternCompile.getClass();
        return patternCompile.matcher(str).matches() && !str.equalsIgnoreCase(q(""));
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    public static final boolean g(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static String h(String str) {
        String str2 = "";
        if (m3.z(str)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme == null) {
                scheme = "";
            }
            String host = uri.getHost();
            if (host == null) {
                host = "";
            }
            String encodedPath = uri.getEncodedPath();
            if (encodedPath != null) {
                str2 = encodedPath;
            }
            if (m3.z(str2)) {
                str2 = "/";
            }
            if (!m3.z(scheme) && !m3.z(host)) {
                return scheme + "://" + host + str2;
            }
            return m3.B(m3.B(str, '?'), '#');
        } catch (Exception unused) {
            return m3.B(m3.B(str, '?'), '#');
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class i(z zVar) {
        if (BrowserActivity.class.isPrimitive()) {
            String name = BrowserActivity.class.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return BrowserActivity.class;
    }

    public static final boolean j(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static List k(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v9, types: [o0] */
    public static k2 l(byte[] bArr, String str) {
        try {
        java.util.List arrayList;
        CharSequence charSequenceSubSequence;
        if (bArr.length > 1048576) {
            throw new IllegalArgumentException("La configuración es demasiado grande.");
        }
        if (bArr.length > 2 && bArr[0] == 31 && bArr[1] == -117) {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr2 = new byte[8192];
                while (true) {
                    int i = gZIPInputStream.read(bArr2);
                    if (i < 0) {
                        bArr = byteArrayOutputStream.toByteArray();
                        bArr.getClass();
                        gZIPInputStream.close();
                        break;
                    }
                    if (byteArrayOutputStream.size() + i > 1048576) {
                        throw new IllegalArgumentException("La configuración es demasiado grande.");
                    }
                    byteArrayOutputStream.write(bArr2, 0, i);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    d(gZIPInputStream, th);
                    throw th2;
                }
            }
        }
        if (4 >= bArr.length) {
            int length = bArr.length;
            if (length == 0) {
                arrayList = o0.a;
            } else if (length != 1) {
                arrayList = new ArrayList(bArr.length);
                for (byte b : bArr) {
                    arrayList.add(Byte.valueOf(b));
                }
            } else {
                arrayList = k(Byte.valueOf(bArr[0]));
            }
        } else {
            arrayList = new ArrayList(4);
            int i2 = 0;
            for (byte b2 : bArr) {
                arrayList.add(Byte.valueOf(b2));
                i2++;
                if (i2 == 4) {
                    break;
                }
            }
        }
        byte[] bArr3 = new byte[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            bArr3[i3] = ((Number) it.next()).byteValue();
            i3++;
        }
        if (new String(bArr3, x.b).equals("plnd")) {
            GZIPInputStream gZIPInputStream2 = new GZIPInputStream(new ByteArrayInputStream(bArr, 4, bArr.length - 4));
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byte[] bArr4 = new byte[8192];
                while (true) {
                    int i4 = gZIPInputStream2.read(bArr4);
                    if (i4 < 0) {
                        bArr = byteArrayOutputStream2.toByteArray();
                        bArr.getClass();
                        gZIPInputStream2.close();
                        break;
                    }
                    if (byteArrayOutputStream2.size() + i4 > 1048576) {
                        throw new IllegalArgumentException("La configuración es demasiado grande.");
                    }
                    byteArrayOutputStream2.write(bArr4, 0, i4);
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    d(gZIPInputStream2, th3);
                    throw th4;
                }
            }
        }
        if (bArr.length > 1048576) {
            throw new IllegalArgumentException("La configuración descomprimida es demasiado grande.");
        }
        String str2 = new String(bArr, x.a);
        if (str2.startsWith("\ufeff")) {
            str2 = str2.substring(1);
        }
        int length2 = str2.length();
        int i5 = 0;
        while (true) {
            if (i5 >= length2) {
                charSequenceSubSequence = "";
                break;
            }
            if (!j(str2.charAt(i5))) {
                charSequenceSubSequence = str2.subSequence(i5, str2.length());
                break;
            }
            i5++;
        }
        String string = charSequenceSubSequence.toString();
        string.getClass();
        if (!string.startsWith("<") || m3.w(str2, "<!ENTITY", true)) {
            throw new IllegalArgumentException("Se requiere una configuración XML de Moodle sin cifrar.");
        }
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        DocumentBuilder documentBuilderNewDocumentBuilder = documentBuilderFactoryNewInstance.newDocumentBuilder();
        documentBuilderNewDocumentBuilder.setEntityResolver(new i2());
        Element documentElement = documentBuilderNewDocumentBuilder.parse(new InputSource(new StringReader(str2))).getDocumentElement();
        if (!a(documentElement.getTagName(), "plist")) {
            throw new IllegalArgumentException("El archivo no es una configuración SEB.");
        }
        ArrayList arrayListC = c(documentElement);
        String lowerCase = null;
        Element element = (Element) (arrayListC.size() == 1 ? arrayListC.get(0) : null);
        if (element == null) {
            throw new IllegalStateException("Configuración incompleta.");
        }
        Serializable serializableN = n(element, 0);
        Map map = serializableN instanceof Map ? (Map) serializableN : null;
        if (map == null) {
            throw new IllegalStateException("Configuración inválida.");
        }
        Object obj = map.get("startURL");
        String str3 = obj instanceof String ? (String) obj : null;
        if (str3 == null) {
            throw new IllegalStateException("Falta la dirección del cuestionario.");
        }
        if (!str3.equals("https://campus.ues.edu.sv/mod/quiz/view.php?id=".concat(str))) {
            throw new IllegalArgumentException("La configuración no corresponde al cuestionario solicitado.");
        }
        Object obj2 = map.get("URLFilterEnable");
        Boolean bool = Boolean.TRUE;
        if (a(obj2, bool) || a(map.get("URLFilterEnableContentFilter"), bool)) {
            throw new IllegalArgumentException("Este piloto todavía no admite las reglas de filtrado URL de SEB.");
        }
        if (a(map.get("allowVideoCapture"), bool) || a(map.get("allowAudioCapture"), bool)) {
            throw new IllegalArgumentException("Este piloto no admite cámara ni micrófono durante el examen.");
        }
        Object obj3 = map.get("sebServerURL");
        String str4 = obj3 instanceof String ? (String) obj3 : null;
        if (str4 != null && !m3.z(str4)) {
            throw new IllegalArgumentException("Este piloto no admite SEB Server.");
        }
        Object obj4 = map.get("hashedQuitPassword");
        String str5 = obj4 instanceof String ? (String) obj4 : null;
        if (str5 == null || m3.z(str5)) {
            str5 = null;
        }
        if (str5 != null) {
            Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{64}");
            patternCompile.getClass();
            if (!patternCompile.matcher(str5).matches()) {
                throw new IllegalArgumentException("Contraseña de salida inválida.");
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove("originatorVersion");
        int size = linkedHashMap.size();
        Map map2 = linkedHashMap;
        if (size == 0) {
            map2 = p0.a;
        } else if (size == 1) {
            Map.Entry map$Entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
            Map mapSingletonMap = Collections.singletonMap(map$Entry.getKey(), map$Entry.getValue());
            mapSingletonMap.getClass();
            map2 = mapSingletonMap;
        }
        String strQ = q(b(map2));
        if (str5 != null) {
            lowerCase = str5.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        return new k2(str3, str, strQ, lowerCase, !a(map.get("browserWindowAllowReload"), Boolean.FALSE));
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    public static byte[] m(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i < 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                return byteArray;
            }
            if (byteArrayOutputStream.size() + i > 1048576) {
                throw new IllegalArgumentException("La configuración es demasiado grande.");
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /**
     * Convierte un nodo de plist XML (archivo .seb de Moodle) en datos Java.
     * jadx no pudo descompilar este método; reconstruido instrucción por instrucción del bytecode.
     * Tipos: integer->Long, real->Double (finito), true/false->Boolean, string/date->String,
     * data->Base64 normalizado, array->ArrayList, dict->LinkedHashMap (orden original).
     */
    public static java.io.Serializable n(org.w3c.dom.Element element, int depth) {
        if (depth >= 32) {
            throw new IllegalArgumentException("Configuración demasiado compleja.");
        }
        String tag = element.getTagName();
        if (tag != null) {
            java.io.Serializable result;
            switch (tag) {
                case "integer":
                    result = Long.valueOf(Long.parseLong(m3.D(element.getTextContent()).toString()));
                    break;
                case "false":
                    result = Boolean.FALSE;
                    break;
                case "true":
                    result = Boolean.TRUE;
                    break;
                case "array": {
                    ArrayList children = c(element);
                    ArrayList list = new ArrayList(c0.w(children));
                    int size = children.size();
                    for (int i = 0; i < size; i++) {
                        list.add(n((org.w3c.dom.Element) children.get(i), depth + 1));
                    }
                    result = list;
                    break;
                }
                case "real": {
                    double d = Double.parseDouble(m3.D(element.getTextContent()).toString());
                    if (!(Math.abs(d) <= Double.MAX_VALUE)) { // rechaza Infinity y NaN
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    result = Double.valueOf(d);
                    break;
                }
                case "dict": {
                    ArrayList children = c(element);
                    if (children.size() % 2 != 0) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    LinkedHashMap map = new LinkedHashMap();
                    for (int i = 0; i < children.size(); i += 2) {
                        org.w3c.dom.Element keyElement = (org.w3c.dom.Element) children.get(i);
                        if (!a(keyElement.getTagName(), "key")) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        String key = keyElement.getTextContent();
                        if (map.containsKey(key)) {
                            throw new IllegalArgumentException("Clave duplicada en configuración.");
                        }
                        map.put(key, n((org.w3c.dom.Element) children.get(i + 1), depth + 1));
                    }
                    result = map;
                    break;
                }
                case "date":
                case "string":
                    result = element.getTextContent();
                    break;
                case "data":
                    result = java.util.Base64.getEncoder().encodeToString(java.util.Base64.getMimeDecoder().decode(element.getTextContent()));
                    break;
                default:
                    result = null;
                    break;
            }
            if (result != null || tag.equals("date") || tag.equals("string")) {
                result.getClass(); // igual que el original: falla si el texto es null
                return result;
            }
        }
        throw new IllegalStateException("Tipo de configuración no compatible: " + element.getTagName());
    }
    public static m0 o(Context context) {
        Object b3Var;
        String str;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        NetworkCapabilities networkCapabilities = connectivityManager != null ? connectivityManager.getNetworkCapabilities(connectivityManager != null ? connectivityManager.getActiveNetwork() : null) : null;
        boolean z = false;
        boolean z2 = networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        try {
            b3Var = WebView.getCurrentWebViewPackage();
        } catch (Throwable th) {
            b3Var = new b3(th);
        }
        PackageInfo packageInfo = (PackageInfo) (b3Var instanceof b3 ? null : b3Var);
        boolean z3 = packageInfo != null;
        if (packageInfo == null || (str = packageInfo.versionName) == null) {
            str = "No disponible";
        }
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) context.getSystemService(DevicePolicyManager.class);
        if (devicePolicyManager != null && devicePolicyManager.isLockTaskPermitted(context.getPackageName())) {
            z = true;
        }
        return new m0(z2, z3, str, z);
    }

    public static Set p(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return q0.a;
        }
        if (length == 1) {
            Set setSingleton = Collections.singleton(objArr[0]);
            setSingleton.getClass();
            return setSingleton;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(h2.v(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static String q(String str) throws NoSuchAlgorithmException {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(x.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (byte b : bArrDigest) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static void r(String str) {
        r2 r2Var = new r2("lateinit property " + str + " has not been initialized");
        String name = e2.class.getName();
        StackTraceElement[] stackTrace = r2Var.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (name.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        r2Var.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
        throw r2Var;
    }

    public static final Object[] s(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArrCopyOf, i2);
                    }
                    i = i2;
                }
            }
        }
        return a;
    }

    public static final Object[] t(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static d2 u(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new d2(i, i2 - 1, 1);
        }
        d2 d2Var = d2.d;
        return d2.d;
    }
}
