package defpackage;

import android.content.SharedPreferences;
import android.net.Uri;
import android.webkit.WebView;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {
    public final WebView a;
    public final w0 b;
    public final d c;
    public final SharedPreferences d;
    public int e;
    public int f;

    public j0(BrowserActivity browserActivity, WebView webView, w0 w0Var, d dVar) {
        webView.getClass();
        w0Var.getClass();
        this.a = webView;
        this.b = w0Var;
        this.c = dVar;
        SharedPreferences sharedPreferences = browserActivity.getSharedPreferences("completion_v12", 0);
        this.d = sharedPreferences;
        if (sharedPreferences.getInt("readerVersion", 0) != 2) {
            sharedPreferences.edit().putInt("readerVersion", 2).putBoolean("baselineReady", false).remove("baseline").commit();
        }
    }

    public final void a(int i, String str, String str2, boolean z) {
        Uri uri = Uri.parse(str);
        if (e2.a(uri.getScheme(), "https") && e2.a(uri.getHost(), "campus.ues.edu.sv")) {
            boolean zA = e2.a(uri.getPath(), "/mod/quiz/review.php");
            boolean z2 = e2.a(x2.a(str), str2) && e2.a(uri.getPath(), "/mod/quiz/view.php");
            if (zA || z2) {
                if (!zA || (z && e2.a(uri.getQueryParameter("attempt"), this.d.getString("attempt", null)))) {
                    this.a.evaluateJavascript("(function() {\n  function norm(text) { return (text || '').replace(/\\s+/g, ' ').trim(); }\n  function finished(scope) {\n    return Array.from(scope.querySelectorAll('tr, [role=\"row\"], .row, dl, div, p')).some(function(row) {\n      var label = row.querySelector('th, dt, [role=\"rowheader\"]');\n      var value = row.querySelector('td, dd, [role=\"cell\"]');\n      if (label && value && /^(estado|status):?$/i.test(norm(label.textContent)))\n        return /^(finalizado|finished|completado|completed)(\\s|$)/i.test(norm(value.textContent));\n      // Responsive themes replace table cells with short label/value blocks.\n      var own = norm(row.textContent);\n      if (/^(estado|status):?$/i.test(own) && row.nextElementSibling &&\n          /^(finalizado|finished|completado|completed)(\\s|$)/i.test(norm(row.nextElementSibling.textContent))) return true;\n      var text = norm(row.innerText || row.textContent);\n      return text.length < 250 && /^(estado|status):?\\s+(finalizado|finished|completado|completed)(\\s|$)/i.test(text);\n    });\n  }\n  var keys = [], ids = [], cards = [];\n  Array.from(document.querySelectorAll('.card, [data-region=\"attempt-summary\"]')).forEach(function(card) {\n    var title = card.querySelector('.card-title, .card-header h4, .card-header h3, h4, h3');\n    var key = title && norm(title.textContent);\n    if (!key || !/^(intento|attempt)\\s*#?\\s*[0-9]+$/i.test(key)) return;\n    cards.push(card);\n    if (!finished(card)) return;\n    keys.push(key.toLowerCase());\n    Array.from(card.querySelectorAll('a[href]')).forEach(function(link) {\n      try {\n        var u = new URL(link.href, location.href);\n        if (u.origin === location.origin && u.pathname === '/mod/quiz/review.php')\n          ids.push(u.searchParams.get('attempt'));\n      } catch (_) {}\n    });\n  });\n  var tables = Array.from(document.querySelectorAll('table.quizreviewsummary'));\n  tables.filter(finished).forEach(function(table) {\n    var card = table.closest('.card');\n    var title = card && card.querySelector('.card-title, h4, h3');\n    if (title && /^(intento|attempt)\\s*#?\\s*[0-9]+$/i.test(norm(title.textContent)))\n      keys.push(norm(title.textContent).toLowerCase());\n  });\n  return JSON.stringify({finished: tables.some(finished), keys: Array.from(new Set(keys)),\n    ids: ids.filter(Boolean), tables: tables.length, cards: cards.length});\n})();", new i0(this.e, this, i, str, z, z2, zA, str2));
                    return;
                }
                return;
            }
            if (z) {
                this.b.a("COMPLETION_CHECK", "SKIPPED path=" + uri.getPath() + " quizKnown=" + (str2 != null));
            }
        }
    }
}
