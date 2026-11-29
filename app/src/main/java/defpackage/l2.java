package defpackage;

import android.webkit.ValueCallback;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l2 implements ValueCallback {
    public final /* synthetic */ n2 a;
    public final /* synthetic */ k2 b;

    public /* synthetic */ l2(n2 n2Var, k2 k2Var) {
        this.a = n2Var;
        this.b = k2Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        n2 n2Var = this.a;
        boolean z = n2Var.i;
        w0 w0Var = n2Var.c;
        if (z || n2Var.k || str == null) {
            return;
        }
        int iHashCode = str.hashCode();
        k2 k2Var = this.b;
        switch (iHashCode) {
            case -278997192:
                if (str.equals("\"VALIDATION_REQUESTED\"")) {
                    int i = n2Var.j + 1;
                    n2Var.j = i;
                    w0Var.a("SEB_CONFIG", "VALIDATION_REQUESTED cmid=" + k2Var.b + " attempt=" + i);
                    break;
                }
                break;
            case 814245536:
                if (str.equals("\"RETRY_LIMIT\"")) {
                    w0Var.a("SEB_CONFIG", "VALIDATION_RETRY_LIMIT cmid=".concat(k2Var.b));
                    n2Var.b("Moodle sigue solicitando validación. Se han detenido los reintentos para evitar un bucle. Comparte el registro técnico y la configuración del cuestionario para revisar la compatibilidad.");
                    break;
                }
                break;
            case 1563084021:
                if (str.equals("\"NOT_REQUIRED\"")) {
                    w0Var.a("SEB_CONFIG", "VALIDATION_SKIPPED no_config_links=true");
                    break;
                }
                break;
            case 1751036291:
                if (str.equals("\"MODULE_UNAVAILABLE\"")) {
                    n2Var.b("No se encontró el módulo de validación de Moodle en esta página.");
                    break;
                }
                break;
        }
    }
}
