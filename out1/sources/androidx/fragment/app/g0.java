package androidx.fragment.app;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g0 implements androidx.core.view.g0 {
    public static int a(int i10, int i11, int i12, int i13) {
        return (i12 - (i10 * i11)) / i13;
    }

    public static /* synthetic */ boolean b(Object obj) {
        return obj != null;
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i10 = windowInsetsCompat.f1911a.f(2).f14918d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = i10;
        view.setLayoutParams(layoutParams);
        return windowInsetsCompat;
    }
}
