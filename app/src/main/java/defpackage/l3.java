package defpackage;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;
import sv.edu.ues.fm.navegadorseguro.Licencia;
import sv.edu.ues.fm.navegadorseguro.LicenciaActivity;
import sv.edu.ues.fm.navegadorseguro.StartActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StartActivity b;

    public /* synthetic */ l3(StartActivity startActivity, byte b) {
        this.a = b;
        this.b = startActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        StartActivity startActivity = this.b;
        switch (b) {
            case 0:
                int i = StartActivity.f;
                m0 m0VarO = e2.o(startActivity);
                AlertDialog.Builder title = new AlertDialog.Builder(startActivity).setTitle("Ayuda y diagnóstico");
                String str = m0VarO.a ? "disponible" : "sin internet";
                title.setMessage("Ingresa al Campus, abre tu cuestionario e importa su configuración de Moodle antes de iniciar." + (sv.edu.ues.fm.navegadorseguro.Restricciones.FIJAR_PANTALLA ? " Acepta la fijación de pantalla cuando se solicite." : "") + "\n\nSi tienes una evaluación pendiente, usa Recuperar examen.\n\nConexión: " + str + "\nNavegador: " + m0VarO.c + "\nLicencia: " + Licencia.resumen(startActivity)).setPositiveButton("Cerrar", (DialogInterface.OnClickListener) null).setNeutralButton("Ver registro técnico", new k(startActivity, (byte) 3)).setNegativeButton("Licencia", (dialogo, cual) -> startActivity.startActivity(new Intent(startActivity, LicenciaActivity.class).putExtra(LicenciaActivity.EXTRA_GESTION, true))).show();
                break;
            default:
                int i2 = StartActivity.f;
                if (!e2.o(startActivity).a()) {
                    startActivity.a();
                    Toast.makeText(startActivity, "Revisa la conexión y la disponibilidad del navegador.", 1).show();
                } else {
                    startActivity.startActivity(new Intent(startActivity, (Class<?>) BrowserActivity.class));
                }
                break;
        }
    }
}
