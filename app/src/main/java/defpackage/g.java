package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.regex.Pattern;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g(Object obj, Object obj2, String str, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
        Object b3Var;
        switch (this.a) {
            case 0:
                BrowserActivity browserActivity = (BrowserActivity) this.c;
                d dVar = (d) this.d;
                String str = this.b;
                if (!browserActivity.I || browserActivity.F) {
                    return;
                }
                dVar.b();
                w0 w0Var = browserActivity.r;
                if (w0Var == null) {
                    e2.r("auditLog");
                    throw null;
                }
                w0Var.a("IME", "HIDE_RETRY source=" + str + " overlay=true");
                return;
            default:
                n2 n2Var = (n2) this.c;
                Serializable serializable = (Serializable) this.d;
                String str2 = this.b;
                n2Var.h = false;
                if (n2Var.i || n2Var.a.isFinishing() || n2Var.a.isDestroyed()) {
                    return;
                }
                if (((Boolean) n2Var.d.b()).booleanValue()) {
                    n2Var.b("El intento ya comenzó. La configuración no se ha cambiado.");
                    return;
                }
                Throwable thA = c3.a(serializable);
                if (thA != null) {
                    n2Var.c.a("SEB_CONFIG", "IMPORT_FAILED type=".concat(thA.getClass().getSimpleName()));
                    String message = thA.getMessage();
                    if (message == null) {
                        message = "No se pudo leer la configuración.";
                    }
                    n2Var.b(message);
                    return;
                }
                t2 t2Var = (t2) serializable;
                k2 k2Var = (k2) t2Var.a;
                byte[] bArr = (byte[]) t2Var.b;
                String str3 = k2Var.d;
                if (str3 != null) {
                    Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{64}");
                    patternCompile.getClass();
                    if (patternCompile.matcher(str3).matches() && !str3.equalsIgnoreCase(e2.q(""))) {
                        try {
                            File file = n2Var.f;
                            file.getClass();
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                fileOutputStream.write(bArr);
                                fileOutputStream.close();
                                if (!n2Var.g.edit().putString("cmid", str2).commit()) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                b3Var = w3.a;
                                if (b3Var instanceof b3) {
                                    n2Var.b("No se pudo guardar la configuración del examen.");
                                    return;
                                }
                                n2Var.l = k2Var;
                                n2Var.j = 0;
                                n2Var.k = false;
                                n2Var.g.edit().putBoolean("attemptOpened", false).apply();
                                n2Var.c.a("SEB_CONFIG", "IMPORTED cmid=" + str2 + " mode=ANDROID_PILOT");
                                n2Var.b.loadUrl(k2Var.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    e2.d(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            b3Var = new b3(th3);
                        }
                    }
                }
                n2Var.b("Esta configuración no contiene una contraseña de salida. Configúrala en Moodle y vuelve a descargar la configuración antes de iniciar el intento.");
                return;
        }
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }
}
