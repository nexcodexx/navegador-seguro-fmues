package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;
import sv.edu.ues.fm.navegadorseguro.Restricciones;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BrowserActivity b;

    public /* synthetic */ e(BrowserActivity browserActivity, byte b) {
        this.a = b;
        this.b = browserActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        BrowserActivity browserActivity = this.b;
        switch (b) {
            case 0:
                r0 r0Var = browserActivity.s;
                if (r0Var == null) {
                    e2.r("protection");
                    throw null;
                }
                if (!r0Var.c.c.a()) {
                    if (browserActivity.o()) {
                        w0 w0Var = browserActivity.r;
                        if (w0Var == null) {
                            e2.r("auditLog");
                            throw null;
                        }
                        w0Var.a("PENALTY", "CONTINUE_BLOCKED remainingMs=" + BrowserActivity.t(browserActivity));
                        return;
                    }
                    if (Restricciones.FIJAR_PANTALLA && browserActivity.v.a()) {
                        r0 r0Var2 = browserActivity.s;
                        if (r0Var2 == null) {
                            e2.r("protection");
                            throw null;
                        }
                        if (!r0Var2.c()) {
                            r0 r0Var3 = browserActivity.s;
                            if (r0Var3 != null) {
                                r0Var3.d();
                                return;
                            } else {
                                e2.r("protection");
                                throw null;
                            }
                        }
                    }
                    browserActivity.m("USER_CONTINUE");
                    return;
                }
                r0 r0Var4 = browserActivity.s;
                if (r0Var4 == null) {
                    e2.r("protection");
                    throw null;
                }
                if (!r0Var4.c.c.a() || browserActivity.F) {
                    return;
                }
                EditText editText = new EditText(browserActivity);
                editText.setHint("Contraseña de salida de Moodle");
                editText.setInputType(129);
                editText.setSingleLine(true);
                editText.setLongClickable(false);
                LinearLayout linearLayout = new LinearLayout(browserActivity);
                linearLayout.setOrientation(1);
                linearLayout.setPadding(browserActivity.k(24), browserActivity.k(8), browserActivity.k(24), 0);
                linearLayout.addView(editText);
                AlertDialog.Builder title = new AlertDialog.Builder(browserActivity).setTitle("Autorización del docente");
                r0 r0Var5 = browserActivity.s;
                if (r0Var5 == null) {
                    e2.r("protection");
                    throw null;
                }
                AlertDialog alertDialogCreate = title.setMessage("Salida forzada nº " + r0Var5.c.c.a.size() + ". El docente debe realizar la advertencia verbal e ingresar la contraseña de salida de Moodle para confirmarla. El registro y la espera pendiente se conservan.").setView(linearLayout).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).setPositiveButton("Confirmar advertencia", (DialogInterface.OnClickListener) null).create();
                browserActivity.F = true;
                alertDialogCreate.setOnDismissListener(new i(browserActivity, (byte) 1));
                alertDialogCreate.setOnShowListener(new j(alertDialogCreate, browserActivity, editText, (byte) 1));
                alertDialogCreate.show();
                Window window = alertDialogCreate.getWindow();
                if (window != null) {
                    window.addFlags(8192);
                    return;
                }
                return;
            case 1:
                int i = BrowserActivity.c0;
                if (((s0) browserActivity.v.a) == s0.e) {
                    r0 r0Var6 = browserActivity.s;
                    if (r0Var6 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    if (r0Var6.c.c.a() || browserActivity.F) {
                        return;
                    }
                    if (!browserActivity.salidaPideContrasena()) {
                        browserActivity.salirTrasEntrega();
                        return;
                    }
                    EditText editText2 = new EditText(browserActivity);
                    editText2.setHint("Contraseña de salida de Moodle");
                    editText2.setInputType(129);
                    editText2.setSingleLine(true);
                    editText2.setLongClickable(false);
                    LinearLayout linearLayout2 = new LinearLayout(browserActivity);
                    linearLayout2.setPadding(browserActivity.k(24), browserActivity.k(8), browserActivity.k(24), 0);
                    linearLayout2.addView(editText2, new LinearLayout.LayoutParams(-1, -2));
                    AlertDialog alertDialogCreate2 = new AlertDialog.Builder(browserActivity).setTitle("Salir del navegador seguro").setMessage("Ingresa la contraseña de salida configurada para este cuestionario.").setView(linearLayout2).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).setPositiveButton("Salir", (DialogInterface.OnClickListener) null).create();
                    browserActivity.F = true;
                    alertDialogCreate2.setOnDismissListener(new i(browserActivity, (byte) 0));
                    alertDialogCreate2.setOnShowListener(new j(alertDialogCreate2, browserActivity, editText2, (byte) 0));
                    alertDialogCreate2.show();
                    Window window2 = alertDialogCreate2.getWindow();
                    if (window2 != null) {
                        window2.addFlags(8192);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                r0 r0Var7 = browserActivity.s;
                if (r0Var7 != null) {
                    r0Var7.d();
                    return;
                } else {
                    e2.r("protection");
                    throw null;
                }
            default:
                int i2 = BrowserActivity.c0;
                new AlertDialog.Builder(browserActivity).setTitle("Asistencia docente").setItems(new String[]{"Ver diagnóstico de entrega", "Autorizar cierre del modo seguro"}, new k(browserActivity, (byte) 1)).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).show();
                return;
        }
    }
}
