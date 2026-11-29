package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.webkit.CookieManager;
import android.widget.Toast;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s(Object obj, String str, byte b) {
        this.a = b;
        this.c = obj;
        this.b = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                BrowserActivity browserActivity = (BrowserActivity) this.c;
                String str = this.b;
                int i2 = BrowserActivity.c0;
                ((ClipboardManager) browserActivity.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("Diagnóstico FMUES", str));
                Toast.makeText(browserActivity, "Diagnóstico copiado. Puedes compartirlo después de salir.", 1).show();
                break;
            default:
                n2 n2Var = (n2) this.c;
                String str2 = this.b;
                if (!n2Var.h && !((Boolean) n2Var.d.b()).booleanValue() && !n2Var.i) {
                    n2Var.h = true;
                    n2Var.l = null;
                    n2Var.g.edit().remove("cmid").commit();
                    String cookie = CookieManager.getInstance().getCookie(str2);
                    String userAgentString = n2Var.b.getSettings().getUserAgentString();
                    int iX = m3.x(str2, "cmid=", 0, false);
                    n2Var.e.execute(new m2(n2Var, str2, userAgentString, cookie, iX == -1 ? str2 : str2.substring(5 + iX, str2.length())));
                    break;
                }
                break;
        }
    }
}
