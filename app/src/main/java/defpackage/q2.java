package defpackage;

import android.app.Activity;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class q2 {
    public final k1 a;
    public final ConnectivityManager b;
    public boolean c;
    public Boolean d;
    public final p2 e = new p2(this);

    public q2(Activity activity, k1 k1Var) {
        this.a = k1Var;
        this.b = (ConnectivityManager) activity.getSystemService(ConnectivityManager.class);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    public final void a() {
        boolean z = false; // sin red activa -> sin conexión (verificado en el bytecode)
        ConnectivityManager connectivityManager = this.b;
        if (connectivityManager == null) {
            return;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            z = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        }
        if (e2.a(this.d, Boolean.valueOf(z))) {
            return;
        }
        this.d = Boolean.valueOf(z);
        this.a.a(Boolean.valueOf(z));
    }

    public final void b() {
        ConnectivityManager connectivityManager;
        Object b3Var;
        if (this.c || (connectivityManager = this.b) == null) {
            return;
        }
        try {
            connectivityManager.registerDefaultNetworkCallback(this.e);
            b3Var = Boolean.TRUE;
        } catch (Throwable th) {
            b3Var = new b3(th);
        }
        Object obj = Boolean.FALSE;
        if (b3Var instanceof b3) {
            b3Var = obj;
        }
        this.c = ((Boolean) b3Var).booleanValue();
        a();
    }
}
