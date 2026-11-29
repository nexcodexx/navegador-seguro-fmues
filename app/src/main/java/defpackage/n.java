package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements DialogInterface.OnDismissListener {
    public final /* synthetic */ BrowserActivity a;
    public final /* synthetic */ AlertDialog b;

    public /* synthetic */ n(BrowserActivity browserActivity, AlertDialog alertDialog) {
        this.a = browserActivity;
        this.b = alertDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        AlertDialog alertDialog = this.b;
        BrowserActivity browserActivity = this.a;
        if (browserActivity.V == alertDialog) {
            browserActivity.V = null;
        }
    }
}
