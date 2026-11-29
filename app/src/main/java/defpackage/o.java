package defpackage;

import android.app.AlertDialog;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;
import sv.edu.ues.fm.navegadorseguro.StartActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                AlertDialog alertDialog = (AlertDialog) obj;
                int i = BrowserActivity.c0;
                if (alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
                break;
            default:
                StartActivity startActivity = (StartActivity) obj;
                int i2 = StartActivity.f;
                if (!startActivity.isFinishing() && !startActivity.isDestroyed()) {
                    startActivity.a();
                    break;
                }
                break;
        }
    }
}
