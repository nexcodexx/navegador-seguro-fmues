package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.webkit.WebView;
import java.io.File;
import java.io.FileInputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class n2 {
    public final BrowserActivity a;
    public final WebView b;
    public final w0 c;
    public final d d;
    public final ExecutorService e;
    public final File f;
    public final SharedPreferences g;
    public boolean h;
    public boolean i;
    public int j;
    public boolean k;
    public volatile k2 l;

    public n2(BrowserActivity browserActivity, WebView webView, w0 w0Var, d dVar) {
        Object b3Var;
        webView.getClass();
        w0Var.getClass();
        this.a = browserActivity;
        this.b = webView;
        this.c = w0Var;
        this.d = dVar;
        this.e = Executors.newSingleThreadExecutor();
        File file = new File(browserActivity.getFilesDir(), "moodle-exam.seb");
        this.f = file;
        SharedPreferences sharedPreferences = browserActivity.getSharedPreferences("moodle_seb_pilot", 0);
        this.g = sharedPreferences;
        this.k = sharedPreferences.getBoolean("attemptOpened", false);
        try {
            String string = sharedPreferences.getString("cmid", null);
            if (string == null) {
                b3Var = null;
            } else {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    b3Var = e2.l(e2.m(fileInputStream), string);
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        e2.d(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            b3Var = new b3(th3);
        }
        this.l = (k2) (b3Var instanceof b3 ? null : b3Var);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0146  */
    /* JADX WARN: Code duplicated, block: B:61:0x014a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x014b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0159  */
    /* JADX WARN: Code duplicated, block: B:66:0x015f  */
    /**
     * ¿Es la URL una configuración SEB de este Campus? Si lo es, ofrece importarla.
     * Reescrito a partir del bytecode: equivale a runCatching { ... }.getOrNull() de Kotlin.
     */
    public final boolean a(String str) {
        String str2;
        try {
            str2 = sebConfigUrl(str);
        } catch (Throwable th) {
            str2 = null;
        }
        if (str2 == null) {
            return false;
        }
        if (this.h) {
            return true;
        }
        if (((Boolean) this.d.b()).booleanValue()) {
            b("No se puede cambiar la configuración durante un intento activo.");
            return true;
        }
        new AlertDialog.Builder(this.a).setTitle("Importar configuración del examen").setMessage("Se cargarán los ajustes de Moodle para este cuestionario. Este navegador Android conserva sus controles y penalizaciones; en teléfonos personales no puede impedir usar Inicio ni cambiar de app.").setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).setPositiveButton("Cargar configuración", new s(this, str2, (byte) 1)).show();
        return true;
    }

    /** Devuelve la URL canónica de config.php?cmid=N, o null si la URL no es válida. */
    private static String sebConfigUrl(String str) throws Exception {
        URI uri = new URI(str);
        Set setP = e2.p("https", "sebs", "seb");
        String scheme = uri.getScheme();
        String lowerCase = scheme != null ? scheme.toLowerCase(Locale.ROOT) : null;
        if (!(setP.contains(lowerCase) && e2.a(uri.getHost(), "campus.ues.edu.sv") && uri.getUserInfo() == null && e2.p(-1, 443).contains(Integer.valueOf(uri.getPort())) && e2.a(uri.getPath(), "/mod/quiz/accessrule/seb/config.php"))) {
            return null;
        }
        String rawQuery = uri.getRawQuery();
        if (rawQuery == null) {
            rawQuery = "";
        }
        List listA = m3.A(rawQuery, new char[]{'&'}, 6);
        ArrayList arrayList = new ArrayList(c0.w(listA));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(m3.A((String) it.next(), new char[]{'='}, 2));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            List list = (List) obj;
            if (list.size() == 2 && e2.a(list.get(0), "cmid")) {
                arrayList3.add((String) list.get(1));
            }
        }
        String cmid = (String) (arrayList3.size() == 1 ? arrayList3.get(0) : null);
        if (cmid == null || !Pattern.compile("[1-9][0-9]{0,9}").matcher(cmid).matches()) {
            return null;
        }
        return "https://campus.ues.edu.sv/mod/quiz/accessrule/seb/config.php?cmid=" + cmid;
    }

    public final void b(String str) {
        new AlertDialog.Builder(this.a).setTitle("Configuración del examen").setMessage(str).setPositiveButton("Aceptar", (DialogInterface.OnClickListener) null).show();
    }
}
