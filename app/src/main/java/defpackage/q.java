package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import java.security.NoSuchAlgorithmException;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements View.OnClickListener {
    public final /* synthetic */ byte a; // 0, 1 o 2 según el constructor (verificado en el bytecode)
    public final /* synthetic */ BrowserActivity b;
    public final /* synthetic */ EditText c;
    public final /* synthetic */ AlertDialog d;

    public /* synthetic */ q(EditText editText, BrowserActivity browserActivity, AlertDialog alertDialog) {
        this.a = 2;
        this.c = editText;
        this.b = browserActivity;
        this.d = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
        byte b = this.a;
        AlertDialog alertDialog = this.d;
        BrowserActivity browserActivity = this.b;
        EditText editText = this.c;
        switch (b) {
            case 0:
                if (((s0) browserActivity.v.a) == s0.e) {
                    r0 r0Var = browserActivity.s;
                    if (r0Var == null) {
                        e2.r("protection");
                        throw null;
                    }
                    if (!r0Var.c.c.a()) {
                        r0 r0Var2 = browserActivity.s;
                        if (r0Var2 == null) {
                            e2.r("protection");
                            throw null;
                        }
                        String strA = r0Var2.c.a(editText.getText().toString(), false);
                        editText.getText().clear();
                        if (strA != null) {
                            editText.setError(strA);
                            return;
                        }
                        w0 w0Var = browserActivity.r;
                        if (w0Var == null) {
                            e2.r("auditLog");
                            throw null;
                        }
                        w0Var.a("COMPLETION", "EXIT_AUTHORIZED method=MOODLE_QUIT");
                        browserActivity.E = true;
                        browserActivity.H = false;
                        browserActivity.b("COMPLETED_EXIT");
                        browserActivity.c("COMPLETED_EXIT", true);
                        browserActivity.O.removeCallbacks(browserActivity.Z);
                        x1 x1Var = browserActivity.d;
                        if (x1Var == null) {
                            e2.r("incidentAlarm");
                            throw null;
                        }
                        x1Var.b();
                        r0 r0Var3 = browserActivity.s;
                        if (r0Var3 == null) {
                            e2.r("protection");
                            throw null;
                        }
                        r0Var3.b("COMPLETED_EXIT");
                        browserActivity.e("COMPLETED_EXIT");
                        j0 j0Var = browserActivity.b;
                        if (j0Var == null) {
                            e2.r("completionDetector");
                            throw null;
                        }
                        j0Var.e++;
                        j0Var.d.edit().clear().commit();
                        alertDialog.dismiss();
                        browserActivity.finishAffinity();
                        return;
                    }
                }
                alertDialog.dismiss();
                return;
            case 1:
                r0 r0Var4 = browserActivity.s;
                if (r0Var4 == null) {
                    e2.r("protection");
                    throw null;
                }
                String strA2 = r0Var4.c.a(editText.getText().toString(), true);
                editText.getText().clear();
                if (strA2 != null) {
                    editText.setError(strA2);
                    w0 w0Var2 = browserActivity.r;
                    if (w0Var2 == null) {
                        e2.r("auditLog");
                        throw null;
                    }
                    r0 r0Var5 = browserActivity.s;
                    if (r0Var5 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    w0Var2.a("TEACHER", "AUTH_FAILED forcedExit=" + r0Var5.c.c.a.size());
                    return;
                }
                w0 w0Var3 = browserActivity.r;
                if (w0Var3 == null) {
                    e2.r("auditLog");
                    throw null;
                }
                r0 r0Var6 = browserActivity.s;
                if (r0Var6 == null) {
                    e2.r("protection");
                    throw null;
                }
                w0Var3.a("TEACHER", "VERBAL_WARNING_CONFIRMED CONTINUATION_AUTHORIZED forcedExit=" + r0Var6.c.c.a.size() + " method=MOODLE_QUIT");
                alertDialog.dismiss();
                if (browserActivity.v.a()) {
                    browserActivity.u(browserActivity.J);
                    browserActivity.h(BrowserActivity.t(browserActivity));
                    return;
                } else {
                    browserActivity.m("TEACHER_AUTHORIZED_AFTER_COMPLETION");
                    browserActivity.A();
                    return;
                }
            default:
                int i = BrowserActivity.c0;
                String string = editText.getText().toString();
                r0 r0Var7 = browserActivity.s;
                if (r0Var7 == null) {
                    e2.r("protection");
                    throw null;
                }
                String strA3 = r0Var7.c.a(string, false);
                editText.getText().clear();
                if (strA3 != null) {
                    editText.setError(strA3);
                    return;
                }
                w0 w0Var4 = browserActivity.r;
                if (w0Var4 == null) {
                    e2.r("auditLog");
                    throw null;
                }
                w0Var4.a("SUPERVISOR", "AUTH success source=ASSISTANCE_BUTTON method=MOODLE_QUIT");
                alertDialog.dismiss();
                new AlertDialog.Builder(browserActivity).setTitle("Finalizar modo seguro").setMessage("Esta acción desactiva la protección de la app y elimina la recuperación local. No envía ni cancela el intento en Moodle. Úsala solo ante una incidencia real supervisada.").setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).setPositiveButton("Finalizar modo seguro", new k(browserActivity, (byte) 2)).show();
                return;
        }
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }

    public /* synthetic */ q(BrowserActivity browserActivity, AlertDialog alertDialog, EditText editText) {
        this.a = 0;
        this.b = browserActivity;
        this.d = alertDialog;
        this.c = editText;
    }

    public /* synthetic */ q(BrowserActivity browserActivity, EditText editText, AlertDialog alertDialog) {
        this.a = 1;
        this.b = browserActivity;
        this.c = editText;
        this.d = alertDialog;
    }
}
