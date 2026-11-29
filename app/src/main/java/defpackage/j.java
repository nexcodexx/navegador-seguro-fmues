package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.EditText;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AlertDialog b;
    public final /* synthetic */ BrowserActivity c;
    public final /* synthetic */ EditText d;

    public /* synthetic */ j(EditText editText, BrowserActivity browserActivity, AlertDialog alertDialog) {
        this.a = (byte) 2;
        this.b = alertDialog;
        this.d = editText;
        this.c = browserActivity;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        BrowserActivity browserActivity = this.c;
        EditText editText = this.d;
        AlertDialog alertDialog = this.b;
        switch (b) {
            case 0:
                int i = BrowserActivity.c0;
                alertDialog.getButton(-1).setOnClickListener(new q(browserActivity, alertDialog, editText));
                break;
            case 1:
                int i2 = BrowserActivity.c0;
                alertDialog.getButton(-1).setOnClickListener(new q(browserActivity, editText, alertDialog));
                break;
            default:
                int i3 = BrowserActivity.c0;
                alertDialog.getButton(-1).setOnClickListener(new q(editText, browserActivity, alertDialog));
                break;
        }
    }

    public /* synthetic */ j(AlertDialog alertDialog, BrowserActivity browserActivity, EditText editText, byte b) {
        this.a = b;
        this.b = alertDialog;
        this.c = browserActivity;
        this.d = editText;
    }
}
