package av0;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.picview.PicViewActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5214a;

    public /* synthetic */ b(int i12) {
        this.f5214a = i12;
    }

    public static boolean a() {
        return y51.c.b().a().isDebug();
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        switch (this.f5214a) {
            case 0:
                int i12 = PicViewActivity.f33357d;
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.f2439a.f(2).f63597d);
                return windowInsetsCompat;
            default:
                return ol0.a.a(view, windowInsetsCompat);
        }
    }
}
