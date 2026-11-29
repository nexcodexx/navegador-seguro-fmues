package defpackage;

import sv.edu.ues.fm.navegadorseguro.StartActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v3 implements k1 {
    public final /* synthetic */ Object a;

    public /* synthetic */ v3(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.k1
    public Object a(Object obj) {
        StartActivity startActivity = (StartActivity) this.a;
        ((Boolean) obj).getClass();
        int i = StartActivity.f;
        startActivity.runOnUiThread(new o(startActivity, (byte) 1));
        return w3.a;
    }
}
