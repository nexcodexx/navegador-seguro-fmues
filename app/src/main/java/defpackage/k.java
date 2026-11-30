package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import sv.edu.ues.fm.navegadorseguro.Bitacora;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;
import sv.edu.ues.fm.navegadorseguro.StartActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ k(Activity activity, byte b) {
        this.a = b;
        this.b = activity;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x019e  */
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        try {
        String str;
        List listK;
        byte b = this.a;
        Activity activity = this.b;
        switch (b) {
            case 0:
                int i2 = BrowserActivity.c0;
                ((BrowserActivity) activity).finish();
                return;
            case 1:
                BrowserActivity browserActivity = (BrowserActivity) activity;
                u0 u0Var = browserActivity.v;
                if (i != 0) {
                    if (!u0Var.a()) {
                        browserActivity.i();
                        return;
                    }
                    if (!u0Var.a() || browserActivity.E || browserActivity.F) {
                        return;
                    }
                    EditText editText = new EditText(browserActivity);
                    editText.setHint("Contraseña de salida de Moodle");
                    editText.setInputType(129);
                    editText.setSingleLine(true);
                    LinearLayout linearLayout = new LinearLayout(browserActivity);
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(browserActivity.k(24), browserActivity.k(8), browserActivity.k(24), 0);
                    linearLayout.addView(editText);
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(browserActivity).setTitle("Acceso de supervisor").setMessage("Ingresa la contraseña de salida configurada en Moodle.").setView(linearLayout).setNegativeButton("Cancelar", (DialogInterface.OnClickListener) null).setPositiveButton("Validar", (DialogInterface.OnClickListener) null).create();
                    browserActivity.F = true;
                    alertDialogCreate.setOnDismissListener(new i(browserActivity, (byte) 2));
                    alertDialogCreate.setOnShowListener(new j(editText, browserActivity, alertDialogCreate));
                    alertDialogCreate.show();
                    Window window = alertDialogCreate.getWindow();
                    if (window != null) {
                        window.addFlags(8192);
                        return;
                    }
                    return;
                }
                String strName = ((s0) u0Var.a).name();
                r0 r0Var = browserActivity.s;
                if (r0Var == null) {
                    e2.r("protection");
                    throw null;
                }
                String string = r0Var.c.b.getString("quitHash", null);
                if (string != null) {
                    Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{64}");
                    patternCompile.getClass();
                    if (!patternCompile.matcher(string).matches() || string.equalsIgnoreCase(e2.q(""))) {
                        str = "no";
                    } else {
                        str = "sí";
                    }
                } else {
                    str = "no";
                }
                w0 w0Var = browserActivity.r;
                if (w0Var == null) {
                    e2.r("auditLog");
                    throw null;
                }
                String string2 = ((SharedPreferences) w0Var.a).getString("log", "Sin eventos todavía.");
                v0 v0Var = new v0(new w0(new u0(string2 != null ? string2 : ""), new r((byte) 0)));
                if (v0Var.hasNext()) {
                    Object next = v0Var.next();
                    if (v0Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (v0Var.hasNext()) {
                            arrayList.add(v0Var.next());
                        }
                        listK = arrayList;
                    } else {
                        listK = e2.k(next);
                    }
                } else {
                    listK = o0.a;
                }
                String str2 = "Versión 12.0\nEstado de la app: " + strName + "\nContraseña de Moodle cargada: " + str + "\n\n" + a0.y(a0.A(listK, 60), "\n", null, null, null, 62);
                TextView textView = new TextView(browserActivity);
                textView.setText(str2);
                textView.setTextSize(13.0f);
                textView.setTextIsSelectable(true);
                textView.setPadding(browserActivity.k(20), browserActivity.k(12), browserActivity.k(20), browserActivity.k(12));
                AlertDialog.Builder title = new AlertDialog.Builder(browserActivity).setTitle("Diagnóstico de entrega");
                ScrollView scrollView = new ScrollView(browserActivity);
                scrollView.addView(textView);
                AlertDialog alertDialogCreate2 = title.setView(scrollView).setPositiveButton("Cerrar", (DialogInterface.OnClickListener) null).setNeutralButton("Copiar diagnóstico", new s(browserActivity, str2, (byte) 0)).create();
                alertDialogCreate2.show();
                Window window2 = alertDialogCreate2.getWindow();
                if (window2 != null) {
                    window2.addFlags(8192);
                    return;
                }
                return;
            case 2:
                BrowserActivity browserActivity2 = (BrowserActivity) activity;
                int i3 = BrowserActivity.c0;
                u0 u0Var2 = browserActivity2.v;
                if (u0Var2.a()) {
                    w0 w0Var2 = browserActivity2.r;
                    if (w0Var2 == null) {
                        e2.r("auditLog");
                        throw null;
                    }
                    w0Var2.a("SUPERVISOR", "SECURE_EXIT state=" + ((s0) u0Var2.a).name() + " incidents=" + browserActivity2.G + " penaltyMs=" + BrowserActivity.t(browserActivity2));
                    browserActivity2.E = true;
                    browserActivity2.H = false;
                    browserActivity2.I = false;
                    r0 r0Var2 = browserActivity2.s;
                    if (r0Var2 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    z0 z0Var = r0Var2.c;
                    SharedPreferences.Editor sharedPreferences$EditorEdit = z0Var.b.edit();
                    y0 y0Var = z0Var.c;
                    ArrayList arrayList2 = y0Var.a;
                    int size = arrayList2.size();
                    for (int i4 = y0Var.b; i4 < size; i4++) {
                        sharedPreferences$EditorEdit.putBoolean("closedByTeacher" + i4, true);
                    }
                    if (!sharedPreferences$EditorEdit.commit()) {
                        throw new IllegalStateException("No se pudo guardar el cierre docente.");
                    }
                    y0Var.b = arrayList2.size();
                    z0Var.d();
                    browserActivity2.b("SUPERVISOR_EXIT");
                    browserActivity2.c("SUPERVISOR_EXIT", true);
                    View view = browserActivity2.k;
                    if (view == null) {
                        e2.r("incidentOverlay");
                        throw null;
                    }
                    view.setVisibility(8);
                    r0 r0Var3 = browserActivity2.s;
                    if (r0Var3 == null) {
                        e2.r("protection");
                        throw null;
                    }
                    r0Var3.b("SUPERVISOR_EXIT");
                    x1 x1Var = browserActivity2.d;
                    if (x1Var == null) {
                        e2.r("incidentAlarm");
                        throw null;
                    }
                    x1Var.b();
                    browserActivity2.O.removeCallbacks(browserActivity2.Z);
                    browserActivity2.y = false;
                    browserActivity2.e("SUPERVISOR_EXIT");
                    Toast.makeText(browserActivity2, "Modo seguro finalizado por supervisor.", 1).show();
                    browserActivity2.finish();
                    return;
                }
                return;
            default:
                StartActivity startActivity = (StartActivity) activity;
                int i5 = StartActivity.f;
                TextView textView2 = new TextView(startActivity);
                SharedPreferences sharedPreferences = startActivity.getSharedPreferences("navigation_audit_alpha10", 0);
                Bitacora.limpiar(sharedPreferences);
                new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                String string3 = sharedPreferences.getString("log", "Sin eventos todavía.");
                textView2.setText(string3 != null ? string3 : "");
                textView2.setTextSize(12.0f);
                textView2.setTextIsSelectable(true);
                int i6 = (int) (20.0f * textView2.getResources().getDisplayMetrics().density);
                textView2.setPadding(i6, i6, i6, i6);
                AlertDialog.Builder title2 = new AlertDialog.Builder(startActivity).setTitle("Registro técnico");
                ScrollView scrollView2 = new ScrollView(startActivity);
                scrollView2.addView(textView2);
                AlertDialog alertDialogCreate3 = title2.setView(scrollView2).setPositiveButton("Cerrar", (DialogInterface.OnClickListener) null).create();
                alertDialogCreate3.show();
                Window window3 = alertDialogCreate3.getWindow();
                if (window3 != null) {
                    window3.addFlags(8192);
                    return;
                }
                return;
        }
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }
}
