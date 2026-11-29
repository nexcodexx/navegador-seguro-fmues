package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import sv.edu.ues.fm.navegadorseguro.BrowserActivity;
import sv.edu.ues.fm.navegadorseguro.StartActivity;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ l(byte b) {
        this.a = b;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                int i = BrowserActivity.c0;
                view.getClass();
                windowInsets.getClass();
                Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                insets.getClass();
                view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
                break;
            default:
                int i2 = StartActivity.f;
                view.getClass();
                windowInsets.getClass();
                Insets insets2 = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                insets2.getClass();
                view.setPadding(insets2.left, insets2.top, insets2.right, insets2.bottom);
                break;
        }
        return windowInsets;
    }
}
