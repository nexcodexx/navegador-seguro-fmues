package defpackage;

import java.util.Map;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements k1 {
    public final /* synthetic */ byte a;

    public /* synthetic */ r(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void b(String str, int i) {
        throw new IllegalArgumentException((str + i + ((Object) " is less than zero.")).toString());
    }

    @Override // defpackage.k1
    public Object a(Object obj) {
        boolean z = true;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                int i = BrowserActivity.c0;
                str.getClass();
                if (!m3.w(str, "COMPLETION", false) && !m3.w(str, "SEB_CONFIG", false) && !m3.w(str, "STATE", false) && !m3.w(str, "FINISH", false) && !m3.w(str, "RECOVERY", false)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                Map.Entry map$Entry = (Map.Entry) obj;
                map$Entry.getClass();
                Object key = map$Entry.getKey();
                Object value = map$Entry.getValue();
                value.getClass();
                return "\"" + key + "\":" + e2.b(value);
            case 2:
                obj.getClass();
                return e2.b(obj);
            default:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(!m3.z(str2));
        }
    }
}
