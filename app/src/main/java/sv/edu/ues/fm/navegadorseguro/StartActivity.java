package sv.edu.ues.fm.navegadorseguro;

import android.app.Activity;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import defpackage.e2;
import defpackage.l;
import defpackage.l3;
import defpackage.m0;
import defpackage.q2;
import defpackage.u0;
import defpackage.v3;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class StartActivity extends Activity {
    public static final /* synthetic */ int f = 0;
    public u0 a;
    public q2 b;
    public Button c;
    public TextView d;
    public TextView e;

    public final void a() {
        String str;
        m0 m0VarO = e2.o(this);
        u0 u0Var = this.a;
        if (u0Var == null) {
            e2.r("recoveryStore");
            throw null;
        }
        boolean z = u0Var.b() != null;
        TextView textView = this.d;
        if (textView == null) {
            e2.r("description");
            throw null;
        }
        textView.setText(z ? "Tienes una evaluación pendiente." : "Accede al Campus y realiza tus evaluaciones.");
        Button button = this.c;
        if (button == null) {
            e2.r("entry");
            throw null;
        }
        button.setText(z ? "Recuperar examen" : "Ingresar al Campus");
        Button button2 = this.c;
        if (button2 == null) {
            e2.r("entry");
            throw null;
        }
        button2.setEnabled(m0VarO.a());
        Button button3 = this.c;
        if (button3 == null) {
            e2.r("entry");
            throw null;
        }
        button3.setAlpha(m0VarO.a() ? 1.0f : 0.55f);
        TextView textView2 = this.e;
        if (textView2 == null) {
            e2.r("connection");
            throw null;
        }
        if (m0VarO.a) {
            str = !m0VarO.b ? "Navegador no disponible. Consulta Ayuda y diagnóstico." : "Conexión disponible";
        } else {
            str = "Sin conexión. Conéctate a internet para continuar.";
        }
        textView2.setText(str);
        TextView textView3 = this.e;
        if (textView3 != null) {
            textView3.setTextColor(getColor(m0VarO.a() ? R.color.text_secondary : R.color.fmues_red));
        } else {
            e2.r("connection");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_start);
        View childAt = ((ViewGroup) findViewById(android.R.id.content)).getChildAt(0);
        if (Build.VERSION.SDK_INT >= 30) {
            childAt.setOnApplyWindowInsetsListener(new l((byte) 1));
            childAt.requestApplyInsets();
        } else {
            childAt.setFitsSystemWindows(true);
        }
        this.a = new u0(this);
        View viewFindViewById = findViewById(R.id.btnStudentAccess);
        viewFindViewById.getClass();
        this.c = (Button) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.txtRecoveryDetails);
        viewFindViewById2.getClass();
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.txtDiagnostics);
        viewFindViewById3.getClass();
        this.e = (TextView) viewFindViewById3;
        ((TextView) findViewById(R.id.txtBuildInfo)).setText("Versión 12.0");
        ((TextView) findViewById(R.id.btnPilotTechnicalLog)).setOnClickListener(new l3(this, (byte) 0));
        Button button = this.c;
        if (button == null) {
            e2.r("entry");
            throw null;
        }
        button.setOnClickListener(new l3(this, (byte) 1));
        this.b = new q2(this, new v3(this));
        a();
    }

    @Override // android.app.Activity
    public final void onPause() {
        ConnectivityManager connectivityManager;
        q2 q2Var = this.b;
        if (q2Var == null) {
            e2.r("network");
            throw null;
        }
        if (q2Var.c && (connectivityManager = q2Var.b) != null) {
            try {
                connectivityManager.unregisterNetworkCallback(q2Var.e);
            } catch (Throwable unused) {
            }
            q2Var.c = false;
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        // Licencia: sin licencia válida se abre la pantalla de activación. Un examen que
        // quedó a medias siempre se puede recuperar, aunque la licencia haya vencido.
        u0 recuperacion = this.a;
        if (!Licencia.puedeEntrar(this, recuperacion != null && recuperacion.b() != null)) {
            startActivity(new android.content.Intent(this, LicenciaActivity.class));
            finish();
            return;
        }
        avisarVencimientoCercano();
        a();
        q2 q2Var = this.b;
        if (q2Var != null) {
            q2Var.b();
        } else {
            e2.r("network");
            throw null;
        }
    }

    private boolean avisoVencimientoMostrado;

    /** Avisa una vez por apertura si la licencia vence en 15 días o menos. */
    private void avisarVencimientoCercano() {
        if (avisoVencimientoMostrado || !Licencia.EXIGIR_LICENCIA) {
            return;
        }
        Licencia.Estado estado = Licencia.estado(this);
        if (!estado.valida() || estado.datos.vence == null) {
            return;
        }
        long dias = (estado.datos.vence.getTime() - System.currentTimeMillis()) / 86400000L;
        if (dias <= 15) {
            avisoVencimientoMostrado = true;
            android.widget.Toast.makeText(this, dias <= 0 ? "La licencia vence hoy. Solicita la renovación." : "La licencia vence en " + dias + (dias == 1 ? " día" : " días") + ". Solicita la renovación.", android.widget.Toast.LENGTH_LONG).show();
        }
    }
}
