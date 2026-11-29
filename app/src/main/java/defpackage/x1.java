package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class x1 {
    public final AudioManager a;
    public final Handler b;
    public ToneGenerator c;
    public AudioFocusRequest d;
    public final ArrayList e;

    public x1(BrowserActivity browserActivity) {
        Object systemService = browserActivity.getSystemService("audio");
        systemService.getClass();
        this.a = (AudioManager) systemService;
        this.b = new Handler(Looper.getMainLooper());
        this.e = new ArrayList();
    }

    public final boolean a() throws Exception {
        b();
        AudioFocusRequest.Builder audioAttributes = new AudioFocusRequest.Builder(3).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(4).build());
        v1 v1Var = new v1(this);
        Handler handler = this.b;
        AudioFocusRequest audioFocusRequestBuild = audioAttributes.setOnAudioFocusChangeListener(v1Var, handler).build();
        this.d = audioFocusRequestBuild;
        try {
            if (this.a.requestAudioFocus(audioFocusRequestBuild) != 1) {
                b();
                return false;
            }
            ToneGenerator toneGenerator = new ToneGenerator(3, 100);
            this.c = toneGenerator;
            if (!toneGenerator.startTone(0, 700)) {
                b();
                return false;
            }
            Iterator it = b0.v(1000L, 2000L).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                ArrayList arrayList = this.e;
                if (!zHasNext) {
                    w1 w1Var = new w1(this, (byte) 1);
                    arrayList.add(w1Var);
                    handler.postDelayed(w1Var, 2800L);
                    return true;
                }
                long jLongValue = ((Number) it.next()).longValue();
                w1 w1Var2 = new w1(this, (byte) 0);
                arrayList.add(w1Var2);
                handler.postDelayed(w1Var2, jLongValue);
            }
        } catch (Exception e) {
            b();
            throw e;
        }
    }

    public final void b() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            this.b.removeCallbacks((Runnable) obj);
        }
        arrayList.clear();
        ToneGenerator toneGenerator = this.c;
        if (toneGenerator != null) {
            toneGenerator.release();
        }
        this.c = null;
        AudioFocusRequest audioFocusRequest = this.d;
        this.d = null;
        if (audioFocusRequest != null) {
            this.a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }
}
