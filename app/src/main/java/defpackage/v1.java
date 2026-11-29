package defpackage;

import android.media.AudioManager;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v1 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ x1 a;

    public /* synthetic */ v1(x1 x1Var) {
        this.a = x1Var;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        if (i < 0) {
            this.a.b();
        }
    }
}
