package pj1;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.google.android.material.snackbar.BaseTransientBottomBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements g0 {
    public final /* synthetic */ BaseTransientBottomBar a;

    public e(BaseTransientBottomBar baseTransientBottomBar) {
        this.a = baseTransientBottomBar;
    }

    @NonNull
    public final WindowInsetsCompat onApplyWindowInsets(View view, @NonNull WindowInsetsCompat windowInsetsCompat) {
        int iA = windowInsetsCompat.a();
        BaseTransientBottomBar baseTransientBottomBar = this.a;
        baseTransientBottomBar.h = iA;
        baseTransientBottomBar.i = windowInsetsCompat.b();
        baseTransientBottomBar.j = windowInsetsCompat.c();
        baseTransientBottomBar.f();
        return windowInsetsCompat;
    }
}
