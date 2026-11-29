package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class d3 extends BroadcastReceiver {
    public final d a;
    public final d b;

    public d3(d dVar, d dVar2) {
        this.a = dVar;
        this.b = dVar2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -2128145023) {
                if (action.equals("android.intent.action.SCREEN_OFF")) {
                    this.a.b();
                }
            } else if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                this.b.b();
            }
        }
    }
}
