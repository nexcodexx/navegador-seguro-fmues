package defpackage;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONObject;
import sv.edu.ues.fm.navegadorseguro.Bitacora;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements k1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BrowserActivity b;

    public /* synthetic */ d(BrowserActivity browserActivity, byte b) {
        this.a = b;
        this.b = browserActivity;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0288  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.lang.Comparable] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v27 */
    @Override // defpackage.k1
    public Object a(Object obj) {
        try {
        String queryParameter;
        Throwable th;
        k2 k2Var;
        String str;
        List listK;
        Object r8;
        Object objSubstring;
        int i = 0;
        Throwable th2 = null;
        switch (this.a) {
            case 2:
                BrowserActivity browserActivity = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i2 = BrowserActivity.c0;
                browserActivity.runOnUiThread(new p(browserActivity, zBooleanValue));
                return w3.a;
            case 3:
            case 4:
            case 5:
            default:
                BrowserActivity browserActivity2 = this.b;
                String str2 = (String) obj;
                int i3 = BrowserActivity.c0;
                str2.getClass();
                n2 n2Var = browserActivity2.c;
                if (n2Var != null) {
                    return Boolean.valueOf(n2Var.a(str2));
                }
                e2.r("moodleSeb");
                throw null;
            case 6:
                BrowserActivity browserActivity3 = this.b;
                String str3 = (String) obj;
                int i4 = BrowserActivity.c0;
                str3.getClass();
                w0 w0Var = browserActivity3.r;
                if (w0Var == null) {
                    e2.r("auditLog");
                    throw null;
                }
                if (Bitacora.registrar(str3)) {
                    w0Var.b("START", e2.h(str3));
                }
                browserActivity3.C(str3);
                browserActivity3.z(str3);
                browserActivity3.q(str3, "START");
                j0 j0Var = browserActivity3.b;
                if (j0Var == null) {
                    e2.r("completionDetector");
                    throw null;
                }
                Uri uri = Uri.parse(str3);
                SharedPreferences sharedPreferences = j0Var.d;
                if (sharedPreferences.getBoolean("active", false) && e2.a(uri.getHost(), "campus.ues.edu.sv") && b0.v("/mod/quiz/attempt.php", "/mod/quiz/summary.php").contains(uri.getPath()) && (queryParameter = uri.getQueryParameter("attempt")) != null) {
                    Pattern patternCompile = Pattern.compile("[0-9]+");
                    patternCompile.getClass();
                    if (!patternCompile.matcher(queryParameter).matches()) {
                        queryParameter = null;
                    }
                    if (queryParameter != null) {
                        sharedPreferences.edit().putString("attempt", queryParameter).commit();
                    }
                }
                browserActivity3.j(str3, "START");
                ProgressBar progressBar = browserActivity3.e;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                    return w3.a;
                }
                e2.r("progressBar");
                throw null;
            case 7:
                BrowserActivity browserActivity4 = this.b;
                String str4 = (String) obj;
                int i5 = BrowserActivity.c0;
                str4.getClass();
                w0 w0Var2 = browserActivity4.r;
                if (w0Var2 == null) {
                    e2.r("auditLog");
                    throw null;
                }
                if (Bitacora.registrar(str4)) {
                    w0Var2.b("FINISH", e2.h(str4));
                }
                browserActivity4.C(str4);
                browserActivity4.q(str4, "FINISH");
                browserActivity4.j(str4, "FINISH");
                ProgressBar progressBar2 = browserActivity4.e;
                if (progressBar2 == null) {
                    e2.r("progressBar");
                    throw null;
                }
                progressBar2.setVisibility(8);
                browserActivity4.z(str4);
                n2 n2Var2 = browserActivity4.c;
                if (n2Var2 == null) {
                    e2.r("moodleSeb");
                    throw null;
                }
                if (n2Var2.k || (k2Var = n2Var2.l) == null || (str = k2Var.d) == null) {
                    th = null;
                } else {
                    Pattern patternCompile2 = Pattern.compile("[a-fA-F0-9]{64}");
                    patternCompile2.getClass();
                    if (patternCompile2.matcher(str).matches() && !str.equalsIgnoreCase(e2.q("")) && m3.B(str4, '#').equals(k2Var.a)) {
                        String url = n2Var2.b.getUrl();
                        if (e2.a(url != null ? m3.B(url, '#') : null, k2Var.a)) {
                            String strQ = e2.q(m3.B(str4, '#').concat(k2Var.c));
                            String strQuote = JSONObject.quote(k2Var.a);
                            boolean z = n2Var2.k;
                            String str5 = k2Var.b;
                            String str6 = "\n            (function() {\n              if (location.href.split('#')[0] !== " + strQuote + ") return;\n              if (" + z + ") return 'ATTEMPT_ALREADY_OPENED';\n              // Moodle renders these links while SEB access is denied. A valid landing or\n              // the confirmation form must never trigger validation.init: it reloads the page.\n              var needsValidation = Array.prototype.some.call(document.querySelectorAll('a[href]'), function(link) {\n                try {\n                  var target = new URL(link.href, location.href);\n                  return target.hostname === 'campus.ues.edu.sv' &&\n                    target.pathname === '/mod/quiz/accessrule/seb/config.php' &&\n                    target.searchParams.get('cmid') === '" + str5 + "';\n                } catch (e) { return false; }\n              });\n              if (!needsValidation) return 'NOT_REQUIRED';\n              if (" + n2Var2.j + " >= 2) return 'RETRY_LIMIT';\n              if (window.__fmuesConfigValidated === '" + strQ + "') return;\n              window.SafeExamBrowser = {\n                version: 'FMUES_Android_PILOT',\n                security: {\n                  configKey: '" + strQ + "', browserExamKey: '',\n                  updateKeys: function(callback) { if (callback) callback(" + str5 + ", false); }\n                }\n              };\n              if (typeof require === 'function') {\n                window.__fmuesConfigValidated = '" + strQ + "';\n                require(['quizaccess_seb/validate_quiz_access'], function(validation) {\n                  validation.init(" + str5 + ", false);\n                });\n                return 'VALIDATION_REQUESTED';\n              }\n              return 'MODULE_UNAVAILABLE';\n            })();\n        ";
                            g2 g2Var = new g2(str6);
                            if (g2Var.hasNext()) {
                                Object next = g2Var.next();
                                if (g2Var.hasNext()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(next);
                                    while (g2Var.hasNext()) {
                                        arrayList.add(g2Var.next());
                                    }
                                    listK = arrayList;
                                } else {
                                    listK = e2.k(next);
                                }
                            } else {
                                listK = o0.a;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : listK) {
                                if (!m3.z((String) obj2)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList(c0.w(arrayList2));
                            int size = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj3 = arrayList2.get(i6);
                                i6++;
                                String str7 = (String) obj3;
                                int length = str7.length();
                                int length2 = 0;
                                Throwable th3 = th2;
                                // indexOfFirst { !it.isWhitespace() } (jadx perdió los break: corregido)
                                while (true) {
                                    if (length2 >= length) {
                                        length2 = -1;
                                        break;
                                    }
                                    if (!e2.j(str7.charAt(length2))) {
                                        break;
                                    }
                                    length2++;
                                }
                                if (length2 == -1) {
                                    length2 = str7.length();
                                }
                                arrayList3.add(Integer.valueOf(length2));
                                th2 = th3;
                            }
                            th = th2;
                            Iterator it = arrayList3.iterator();
                            if (it.hasNext()) {
                                r8 = (Comparable) it.next();
                                while (it.hasNext()) {
                                    Comparable comparable = (Comparable) it.next();
                                    if (((Comparable) r8).compareTo(comparable) > 0) {
                                        r8 = comparable;
                                    }
                                }
                            } else {
                                r8 = th;
                            }
                            Integer num = (Integer) r8;
                            int iIntValue = num != null ? num.intValue() : 0;
                            int length3 = str6.length();
                            listK.size();
                            int size2 = listK.size() - 1;
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj4 : listK) {
                                int i7 = i + 1;
                                if (i < 0) {
                                    throw new ArithmeticException("Index overflow has happened.");
                                }
                                String str8 = (String) obj4;
                                if ((i == 0 || i == size2) && m3.z(str8)) {
                                    objSubstring = th;
                                } else {
                                    str8.getClass();
                                    if (iIntValue < 0) {
                                        r.b("Requested character count ", iIntValue);
                                        return th;
                                    }
                                    int length4 = str8.length();
                                    if (iIntValue <= length4) {
                                        length4 = iIntValue;
                                    }
                                    objSubstring = str8.substring(length4);
                                }
                                if (objSubstring != null) {
                                    arrayList4.add(objSubstring);
                                }
                                i = i7;
                            }
                            StringBuilder sb = new StringBuilder(length3);
                            a0.x(arrayList4, sb, "\n", "", "", "...", null);
                            n2Var2.b.evaluateJavascript(sb.toString(), new l2(n2Var2, k2Var));
                        } else {
                            th = null;
                        }
                    } else {
                        th = null;
                    }
                }
                u0 u0Var = browserActivity4.v;
                if (((s0) u0Var.a) != s0.e) {
                    j0 j0Var2 = browserActivity4.b;
                    if (j0Var2 == null) {
                        e2.r("completionDetector");
                        throw th;
                    }
                    String str9 = browserActivity4.B;
                    boolean zA = u0Var.a();
                    int i8 = j0Var2.f + 1;
                    j0Var2.f = i8;
                    j0Var2.a(i8, str4, str9, zA);
                    Iterator it2 = b0.v(500L, 1500L, 3500L).iterator();
                    while (it2.hasNext()) {
                        j0Var2.a.postDelayed(new h0(i8, j0Var2, str4, str9, zA), ((Number) it2.next()).longValue());
                    }
                }
                return w3.a;
            case 8:
                BrowserActivity browserActivity5 = this.b;
                String str10 = (String) obj;
                int i9 = BrowserActivity.c0;
                str10.getClass();
                w0 w0Var3 = browserActivity5.r;
                if (w0Var3 != null) {
                    if (Bitacora.registrar(str10)) {
                        w0Var3.b("SSL", e2.h(str10));
                    }
                    return w3.a;
                }
                e2.r("auditLog");
                throw null;
        }
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    public Object b() {
        try {
        byte b = this.a;
        boolean z = true;
        BrowserActivity browserActivity = this.b;
        switch (b) {
            case 0:
                if (!browserActivity.v.a() || browserActivity.E) {
                    w0 w0Var = browserActivity.r;
                    if (w0Var == null) {
                        e2.r("auditLog");
                        throw null;
                    }
                    w0Var.a("DEVICE", "SCREEN_OFF protected=false");
                } else {
                    browserActivity.p();
                }
                return w3.a;
            case 1:
                w0 w0Var2 = browserActivity.r;
                if (w0Var2 == null) {
                    e2.r("auditLog");
                    throw null;
                }
                w0Var2.a("DEVICE", "USER_PRESENT protected=" + browserActivity.v.a());
                return w3.a;
            case 2:
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                int i = BrowserActivity.c0;
                browserActivity.runOnUiThread(new f(browserActivity, (byte) 2));
                return w3.a;
            case 3:
                int i2 = BrowserActivity.c0;
                if (Build.VERSION.SDK_INT < 30) {
                    Object systemService = browserActivity.getSystemService("input_method");
                    systemService.getClass();
                    return Boolean.valueOf(((InputMethodManager) systemService).hideSoftInputFromWindow(browserActivity.getWindow().getDecorView().getWindowToken(), 0));
                }
                WindowInsetsController insetsController = browserActivity.getWindow().getInsetsController();
                if (insetsController == null) {
                    return null;
                }
                insetsController.hide(WindowInsets.Type.ime());
                return w3.a;
            case 4:
                u0 u0Var = browserActivity.v;
                s0 s0Var = (s0) u0Var.a;
                if (s0Var == s0.c || s0Var == s0.d) {
                    u0Var.a = s0.e;
                    w0 w0Var3 = browserActivity.r;
                    if (w0Var3 == null) {
                        e2.r("auditLog");
                        throw null;
                    }
                    w0Var3.a("COMPLETION", "MOODLE_FINISHED_CONFIRMED");
                    browserActivity.y = false;
                    String str = browserActivity.B;
                    if (str == null) {
                        str = browserActivity.z;
                    }
                    browserActivity.A = str;
                    browserActivity.r(null);
                    browserActivity.D();
                    browserActivity.A();
                }
                return w3.a;
            case 5:
                if (!browserActivity.v.a()) {
                    r0 r0Var = browserActivity.s;
                    if (r0Var == null) {
                        e2.r("protection");
                        throw null;
                    }
                    if (!r0Var.c.c.a()) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 10:
                r0 r0Var2 = browserActivity.s;
                if (r0Var2 == null) {
                    e2.r("protection");
                    throw null;
                }
                if (!r0Var2.g) {
                    if (browserActivity.C) {
                        n2 n2Var = browserActivity.c;
                        if (n2Var == null) {
                            e2.r("moodleSeb");
                            throw null;
                        }
                        k2 k2Var = n2Var.l;
                        String str2 = k2Var != null ? k2Var.d : null;
                        if (str2 != null) {
                            Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{64}");
                            patternCompile.getClass();
                            if (!patternCompile.matcher(str2).matches() || str2.equalsIgnoreCase(e2.q(""))) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
        }
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }
}
