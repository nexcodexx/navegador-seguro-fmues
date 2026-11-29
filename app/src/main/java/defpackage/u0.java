package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {
    public Object a;

    /** Rastreador de fase del examen (R8 fusionó esta clase con el almacén de recuperación). */
    public u0() {
    }

    public u0(Activity activity) {
        this.a = activity.getSharedPreferences("protected_exam_session_alpha08", 0);
    }

    public boolean a() {
        s0 s0Var = (s0) this.a;
        return s0Var == s0.c || s0Var == s0.d || s0Var == s0.e;
    }

    public w2 b() {
        String string;
        Object b3Var;
        SharedPreferences sharedPreferences = (SharedPreferences) this.a;
        if (sharedPreferences.getBoolean("active", false) && (string = sharedPreferences.getString("exam_state", null)) != null) {
            try {
                b3Var = s0.valueOf(string);
            } catch (Throwable th) {
                b3Var = new b3(th);
            }
            if (b3Var instanceof b3) {
                b3Var = null;
            }
            s0 s0Var = (s0) b3Var;
            if (s0Var != null) {
                if (s0Var != s0.c && s0Var != s0.d && s0Var != s0.e) {
                    sharedPreferences.edit().clear().commit();
                    return null;
                }
                String strName = s0Var.name();
                int i = sharedPreferences.getInt("incident_count", 0);
                int i2 = i < 0 ? 0 : i;
                String string2 = sharedPreferences.getString("last_incident_kind", null);
                String string3 = sharedPreferences.getString("last_safe_url", null);
                String string4 = sharedPreferences.getString("recovery_target_url", null);
                boolean z = sharedPreferences.getBoolean("pending_notice", false);
                int i3 = sharedPreferences.getInt("penalty_incident_count", 0);
                int i4 = i3 < 0 ? 0 : i3;
                long j = sharedPreferences.getLong("penalty_remaining_ms", 0L);
                if (j < 0) {
                    j = 0;
                }
                return new w2(strName, i2, string2, string3, string4, z, i4, j, sharedPreferences.getLong("updated_at_wall_ms", 0L));
            }
        }
        return null;
    }

    public boolean c(String str) {
        Object b3Var;
        if (str == null) {
            str = "";
        }
        try {
            b3Var = s0.valueOf(str);
        } catch (Throwable th) {
            b3Var = new b3(th);
        }
        if (b3Var instanceof b3) {
            b3Var = null;
        }
        s0 s0Var = (s0) b3Var;
        if (s0Var == null) {
            return false;
        }
        this.a = s0Var;
        return true;
    }

    public u0(String str) {
        this.a = str;
    }
}
