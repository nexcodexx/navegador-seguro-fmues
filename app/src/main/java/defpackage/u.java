package defpackage;

import android.widget.Toast;
import java.io.Serializable;
import java.net.URI;
import java.util.Set;
import sv.edu.ues.fm.navegadorseguro.Bitacora;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;
import sv.edu.ues.fm.navegadorseguro.Restricciones;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements k1, Serializable {
    public transient u a;
    public final BrowserActivity b;
    public final boolean c = false;
    public final int d = 0;

    public u(BrowserActivity browserActivity) {
        this.b = browserActivity;
    }

    @Override // defpackage.k1
    public final Object a(Object obj) {
        Object b3Var;
        String str = (String) obj;
        str.getClass();
        int i = BrowserActivity.c0;
        BrowserActivity browserActivity = this.b;
        w0 w0Var = browserActivity.r;
        if (w0Var == null) {
            e2.r("auditLog");
            throw null;
        }
        if (Restricciones.abrirEnOtraApp(browserActivity, str)) {
            if (Bitacora.registrar(str)) {
                w0Var.b("EXTERNAL_APP", e2.h(str));
            }
            return w3.a;
        }
        if (Bitacora.registrar(str)) {
            w0Var.b("BLOCKED", e2.h(str));
        }
        Set set = o2.a;
        try {
            b3Var = new URI(str).getHost();
            if (b3Var == null) {
                b3Var = "";
            }
        } catch (Throwable th) {
            b3Var = new b3(th);
        }
        String str2 = (String) (b3Var instanceof b3 ? "" : b3Var);
        if (m3.z(str2)) {
            str2 = "destino externo";
        }
        Toast.makeText(browserActivity, "Navegación bloqueada: " + str2 + " no está autorizado.", 1).show();
        return w3.a;
    }

    public final y b() {
        if (this.c) {
            z2.a.getClass();
            return new s2();
        }
        z2.a.getClass();
        return new z();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        boolean z = obj instanceof u;
        if (z) {
            u uVar = (u) obj;
            if (this.d == uVar.d && this.b == uVar.b && b().equals(uVar.b())) {
                return true;
            }
        } else if (z) {
            u uVar2 = this.a;
            if (uVar2 == null) {
                z2.a.getClass();
                this.a = this;
                uVar2 = this;
            }
            return obj.equals(uVar2);
        }
        return false;
    }

    public final int hashCode() {
        b();
        return (((b().hashCode() * 31) + 1550479267) * 31) - 1212516804;
    }

    public final String toString() {
        u uVar = this.a;
        if (uVar == null) {
            z2.a.getClass();
            this.a = this;
            uVar = this;
        }
        return uVar != this ? uVar.toString() : "function showBlockedNavigation (Kotlin reflection is not available)";
    }
}
