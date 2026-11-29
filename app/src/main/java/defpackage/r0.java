package defpackage;

import android.app.ActivityManager;
import android.app.admin.DevicePolicyManager;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;
import sv.edu.ues.fm.navegadorseguro.Restricciones;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {
    public final BrowserActivity a;
    public final w0 b;
    public final z0 c;
    public final SharedPreferences d;
    public final u2 e;
    public boolean f;
    public volatile boolean g;
    public boolean h;

    public r0(BrowserActivity browserActivity, w0 w0Var) {
        this.a = browserActivity;
        this.b = w0Var;
        this.c = new z0(browserActivity);
        SharedPreferences sharedPreferences = browserActivity.getSharedPreferences("exam_pinning", 0);
        this.d = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("confirmed", false);
        boolean z2 = sharedPreferences.getBoolean("loss", false);
        u2 u2Var = new u2();
        u2Var.a = z;
        u2Var.b = z2;
        this.e = u2Var;
        this.h = sharedPreferences.getBoolean("sound", false);
    }

    public final void a(String str) {
        Object b3Var;
        this.g = true;
        if (Restricciones.BLOQUEAR_CAPTURAS) {
            this.a.getWindow().addFlags(8192);
        }
        this.a.getWindow().addFlags(128);
        this.b.a("CONTROL", "KEEP_SCREEN_ON enabled reason=".concat(str));
        if (!Restricciones.FIJAR_PANTALLA) {
            this.b.a("PINNING", "SWITCHED_OFF reason=".concat(str));
            return;
        }
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) this.a.getSystemService(DevicePolicyManager.class);
        if (devicePolicyManager == null || !devicePolicyManager.isLockTaskPermitted(this.a.getPackageName())) {
            this.b.a("PINNING", "PERSONAL_DEVICE confirmation_required=true reason=".concat(str));
            return;
        }
        Object systemService = this.a.getSystemService("activity");
        systemService.getClass();
        ActivityManager activityManager = (ActivityManager) systemService;
        if (activityManager.getLockTaskModeState() != 0) {
            this.b.a("LOCKTASK", "ALREADY_ACTIVE state=" + activityManager.getLockTaskModeState() + " reason=" + str);
            return;
        }
        try {
            this.a.startLockTask();
            b3Var = w3.a;
        } catch (Throwable th) {
            b3Var = new b3(th);
        }
        if (!(b3Var instanceof b3)) {
            this.b.a("LOCKTASK", "START managed=true reason=".concat(str));
        }
        Throwable thA = c3.a(b3Var);
        if (thA != null) {
            this.b.a("LOCKTASK", "START_FAILED " + thA.getClass().getSimpleName() + " reason=" + str);
        }
    }

    public final void b(String str) {
        Object b3Var;
        z0 z0Var = this.c;
        if (z0Var.c.b(System.currentTimeMillis(), SystemClock.elapsedRealtime(), Settings.Global.getInt(z0Var.a.getContentResolver(), "boot_count", -1))) {
            z0Var.d();
        }
        this.b.a("FORCED_EXITS", this.c.b(false));
        this.g = false;
        this.h = false;
        this.f = false;
        u2 u2Var = this.e;
        u2Var.a = false;
        u2Var.b = false;
        this.d.edit().clear().apply();
        this.a.getWindow().clearFlags(8192);
        this.a.getWindow().clearFlags(128);
        this.b.a("CONTROL", "KEEP_SCREEN_ON disabled reason=".concat(str));
        Object systemService = this.a.getSystemService("activity");
        systemService.getClass();
        if (((ActivityManager) systemService).getLockTaskModeState() == 0) {
            return;
        }
        try {
            this.a.stopLockTask();
            b3Var = w3.a;
        } catch (Throwable th) {
            b3Var = new b3(th);
        }
        if (!(b3Var instanceof b3)) {
            this.b.a("LOCKTASK", "STOP managed=true reason=".concat(str));
        }
        Throwable thA = c3.a(b3Var);
        if (thA != null) {
            this.b.a("LOCKTASK", "STOP_FAILED " + thA.getClass().getSimpleName() + " reason=" + str);
        }
    }

    public final boolean c() {
        Object systemService = this.a.getSystemService("activity");
        systemService.getClass();
        return ((ActivityManager) systemService).getLockTaskModeState() != 0;
    }

    public final void d() {
        Object b3Var;
        if (!Restricciones.FIJAR_PANTALLA || !this.g || c() || this.f) {
            return;
        }
        this.f = true;
        try {
            this.a.startLockTask();
            b3Var = w3.a;
        } catch (Throwable th) {
            b3Var = new b3(th);
        }
        if (!(b3Var instanceof b3)) {
            this.b.a("PINNING", "CONFIRMATION_REQUESTED");
        }
        Throwable thA = c3.a(b3Var);
        if (thA != null) {
            this.f = false;
            this.b.a("PINNING", "REQUEST_FAILED type=".concat(thA.getClass().getSimpleName()));
        }
    }
}
