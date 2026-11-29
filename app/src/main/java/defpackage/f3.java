package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayInputStream;
import sv.edu.ues.fm.navegadorseguro.Restricciones;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class f3 extends WebViewClient {
    public final u a;
    public final d b;
    public final d c;
    public final d d;
    public final d e;
    public final d f;
    public final d g;

    public f3(u uVar, d dVar, d dVar2, d dVar3, d dVar4, d dVar5, d dVar6) {
        this.a = uVar;
        this.b = dVar;
        this.c = dVar2;
        this.d = dVar3;
        this.e = dVar4;
        this.f = dVar5;
        this.g = dVar6;
    }

    public final boolean a(String str) {
        if (b(str)) {
            this.g.b();
            return true;
        }
        if (((Boolean) this.e.a(str)).booleanValue()) {
            return true;
        }
        if (Restricciones.navegacionPermitida(str)) {
            return false;
        }
        this.a.a(str);
        return true;
    }

    public final boolean b(String str) {
        if (!Restricciones.EXIGIR_CONFIG_SEB) {
            return false;
        }
        Uri uri = Uri.parse(str);
        return u3.v(uri.getHost(), "campus.ues.edu.sv") && e2.p("/mod/quiz/startattempt.php", "/mod/quiz/attempt.php", "/mod/quiz/processattempt.php", "/mod/quiz/summary.php").contains(uri.getPath()) && !((Boolean) this.f.b()).booleanValue();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        try {
        webView.getClass();
        str.getClass();
        super.onPageFinished(webView, str);
        if (b(str)) {
            return;
        }
        this.c.a(str);
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        try {
        webView.getClass();
        str.getClass();
        super.onPageStarted(webView, str, bitmap);
        if (!Restricciones.navegacionPermitida(str)) {
            webView.stopLoading();
            this.a.a(str);
        } else if (b(str)) {
            this.g.b();
        } else {
            this.b.a(str);
        }
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
        webView.getClass();
        sslErrorHandler.getClass();
        sslError.getClass();
        String url = sslError.getUrl();
        if (url == null) {
            url = "";
        }
        this.d.a(url);
        sslErrorHandler.cancel();
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        if (webResourceRequest.isForMainFrame()) {
            String string = webResourceRequest.getUrl().toString();
            string.getClass();
            if (b(string)) {
                this.g.b();
                byte[] bytes = "<html><meta charset='utf-8'><body><h2>Falta la configuración del examen</h2><p>Regresa al cuestionario y descarga su configuración con contraseña de salida de Moodle.</p><button onclick='history.back()'>Volver al cuestionario</button></body></html>".getBytes(x.a);
                bytes.getClass();
                return new WebResourceResponse("text/html", "UTF-8", 403, "Configuration required", p0.a, new ByteArrayInputStream(bytes));
            }
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        return a(string);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        webView.getClass();
        str.getClass();
        return a(str);
    }
}
