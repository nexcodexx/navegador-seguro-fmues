package defpackage;

import android.content.SharedPreferences;
import android.webkit.ValueCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 implements ValueCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ j0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;

    public /* synthetic */ i0(int i, j0 j0Var, int i2, String str, boolean z, boolean z2, boolean z3, String str2) {
        this.a = i;
        this.b = j0Var;
        this.c = i2;
        this.d = str;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = str2;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x018d  */
    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        try {
        Object b3Var;
        boolean z;
        boolean z2;
        boolean z3;
        Set setD;
        String str = (String) obj;
        j0 j0Var = this.b;
        int i = j0Var.e;
        w0 w0Var = j0Var.b;
        SharedPreferences sharedPreferences = j0Var.d;
        if (this.a == i) {
            if (this.c == j0Var.f) {
                String url = j0Var.a.getUrl();
                if (e2.a(url != null ? m3.B(url, '#') : null, m3.B(this.d, '#'))) {
                    try {
                        b3Var = new JSONObject(new JSONArray("[" + str + "]").getString(0));
                    } catch (Throwable th) {
                        b3Var = new b3(th);
                    }
                    if (b3Var instanceof b3) {
                        b3Var = null;
                    }
                    JSONObject jSONObject = (JSONObject) b3Var;
                    if (jSONObject == null) {
                        w0Var.a("COMPLETION_CHECK", "SCRIPT_RESULT_UNREADABLE");
                        return;
                    }
                    JSONArray jSONArray = jSONObject.getJSONArray("keys");
                    d2 d2VarU = e2.u(0, jSONArray.length());
                    ArrayList arrayList = new ArrayList(c0.w(d2VarU));
                    Iterator it = d2VarU.iterator();
                    while (true) {
                        c2 c2Var = (c2) it;
                        if (!c2Var.c) {
                            break;
                        } else {
                            arrayList.add(jSONArray.getString(c2Var.nextInt()));
                        }
                    }
                    Set<String> setD2 = a0.D(arrayList);
                    int iOptInt = jSONObject.optInt("tables");
                    int iOptInt2 = jSONObject.optInt("cards");
                    int size = setD2.size();
                    boolean z4 = sharedPreferences.getBoolean("baselineReady", false);
                    StringBuilder sb = new StringBuilder("active=");
                    boolean z5 = this.e;
                    sb.append(z5);
                    sb.append(" landing=");
                    boolean z6 = this.f;
                    sb.append(z6);
                    sb.append(" review=");
                    boolean z7 = this.g;
                    sb.append(z7);
                    sb.append(" tables=");
                    sb.append(iOptInt);
                    sb.append(" cards=");
                    sb.append(iOptInt2);
                    sb.append(" finished=");
                    sb.append(size);
                    sb.append(" baseline=");
                    sb.append(z4);
                    w0Var.a("COMPLETION_CHECK", sb.toString());
                    String str2 = this.h;
                    if (!z5 && z6) {
                        sharedPreferences.edit().putString("quiz", str2).putStringSet("baseline", setD2).putBoolean("baselineReady", true).commit();
                        return;
                    }
                    if (z5 && sharedPreferences.getBoolean("active", false)) {
                        if (z6 && sharedPreferences.getBoolean("baselineReady", false) && e2.a(sharedPreferences.getString("quiz", null), str2)) {
                            Set<String> set = q0.a;
                            Set<String> stringSet = sharedPreferences.getStringSet("baseline", set);
                            if (stringSet != null) {
                                set = stringSet;
                            }
                            if (set.isEmpty()) {
                                setD = a0.D(setD2);
                            } else {
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                for (Object obj2 : setD2) {
                                    if (!set.contains(obj2)) {
                                        linkedHashSet.add(obj2);
                                    }
                                }
                                setD = linkedHashSet;
                            }
                            if (setD.isEmpty() || jSONObject.optInt("cards") <= 0 || setD2.size() != jSONObject.optInt("cards")) {
                                z = false;
                            } else {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ids");
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = new JSONArray();
                        }
                        String string = sharedPreferences.getString("attempt", null);
                        // ¿El intento guardado aparece entre los ids que reporta la página? (reconstruido del bytecode)
                        z3 = false;
                        if (z6 && string != null) {
                            c2 c2Var2 = (c2) e2.u(0, jSONArrayOptJSONArray.length()).iterator();
                            while (c2Var2.c) {
                                if (e2.a(jSONArrayOptJSONArray.optString(c2Var2.nextInt()), string)) {
                                    z3 = true;
                                    break;
                                }
                            }
                        }
                        // Bytecode: if-eqz v17(review) -> sin chequeo "finished". jadx lo había invertido (!z7).
                        if ((z7 && jSONObject.optBoolean("finished")) || z || z3) {
                            j0Var.f++;
                            w0Var.a("COMPLETION_CHECK", "CONFIRMED");
                            j0Var.c.b();
                        }
                    }
                }
            }
        }
        } catch (Throwable __t) {
        throw SneakyThrow.of(__t);
    }
    }
}
