package androidx.fragment.app;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g0 implements androidx.core.view.g0 {
    public static int a(int i12, int i13, int i14, int i15) {
        return (i14 - (i12 * i13)) / i15;
    }

    public static /* synthetic */ boolean b(Object obj) {
        return obj != null;
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i12 = windowInsetsCompat.f2439a.f(2).f63597d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = i12;
        view.setLayoutParams(layoutParams);
        return windowInsetsCompat;
    }
}
