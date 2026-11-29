package defpackage;

import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m2 implements Runnable {
    public final /* synthetic */ n2 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ m2(n2 n2Var, String str, String str2, String str3, String str4) {
        this.a = n2Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    /**
     * Descarga la configuración SEB (config.php?cmid=N) y avisa a la interfaz.
     * Reconstruido del bytecode: el aviso a la UI se envía SIEMPRE, también cuando falla
     * (jadx solo lo enviaba en el caso exitoso, y el error se perdía).
     */
    @Override // java.lang.Runnable
    public final void run() {
        Object b3Var;
        String str = this.b;
        String str2 = this.c;
        String str3 = this.e;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.getClass();
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
            try {
                httpsURLConnection.setInstanceFollowRedirects(false);
                httpsURLConnection.setConnectTimeout(15000);
                httpsURLConnection.setReadTimeout(15000);
                httpsURLConnection.setRequestProperty("User-Agent", str2);
                String str4 = this.d;
                if (str4 != null && !m3.z(str4)) {
                    httpsURLConnection.setRequestProperty("Cookie", str4);
                }
                if (httpsURLConnection.getResponseCode() != 200) {
                    throw new IllegalArgumentException("No se pudo obtener la configuración. Inicia sesión en Campus y vuelve a intentarlo.");
                }
                InputStream inputStream = httpsURLConnection.getInputStream();
                byte[] M;
                try {
                    inputStream.getClass();
                    M = e2.m(inputStream);
                } catch (Throwable th) {
                    e2.d(inputStream, th); // cierra el stream conservando la excepción original
                    throw th;
                }
                inputStream.close();
                b3Var = new t2(e2.l(M, str3), M);
            } catch (Throwable th3) {
                httpsURLConnection.disconnect();
                throw th3;
            }
            httpsURLConnection.disconnect();
        } catch (Throwable th4) {
            b3Var = new b3(th4);
        }
        n2 n2Var = this.a;
        n2Var.a.runOnUiThread(new g(n2Var, b3Var, str3, (byte) 1));
    }
}
