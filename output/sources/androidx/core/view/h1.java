package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h1 {

    @RequiresApi(16)
    public static class a {
        @DoNotInline
        public static void a(@NonNull Window window, boolean z12) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z12 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    @RequiresApi(30)
    public static class b {
        @DoNotInline
        public static void a(@NonNull Window window, boolean z12) {
            window.setDecorFitsSystemWindows(z12);
        }
    }

    public static void a(@NonNull Window window, boolean z12) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.a(window, z12);
        } else {
            a.a(window, z12);
        }
    }
}
