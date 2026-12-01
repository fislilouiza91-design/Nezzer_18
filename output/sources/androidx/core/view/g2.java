package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f2483a;

    @RequiresApi(20)
    public static class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Window f2484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final View f2485b;

        public a(@NonNull Window window, @NonNull View view) {
            this.f2484a = window;
            this.f2485b = view;
        }
    }

    @RequiresApi(23)
    public static class b extends a {
        @Override // androidx.core.view.g2.e
        public final void b(boolean z12) {
            Window window = this.f2484a;
            if (!z12) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            } else {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
            }
        }
    }

    @RequiresApi(26)
    public static class c extends b {
        @Override // androidx.core.view.g2.e
        public final void a(boolean z12) {
            Window window = this.f2484a;
            if (!z12) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
            } else {
                window.clearFlags(134217728);
                window.addFlags(Integer.MIN_VALUE);
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
            }
        }
    }

    @RequiresApi(30)
    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsetsController f2486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Window f2487b;

        public d(@NonNull Window window) {
            WindowInsetsController insetsController = window.getInsetsController();
            new androidx.collection.h();
            this.f2486a = insetsController;
            this.f2487b = window;
        }

        @Override // androidx.core.view.g2.e
        public final void a(boolean z12) {
            Window window = this.f2487b;
            if (z12) {
                if (window != null) {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                }
                this.f2486a.setSystemBarsAppearance(16, 16);
                return;
            }
            if (window != null) {
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
            }
            this.f2486a.setSystemBarsAppearance(0, 16);
        }

        @Override // androidx.core.view.g2.e
        public final void b(boolean z12) {
            Window window = this.f2487b;
            if (z12) {
                if (window != null) {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                }
                this.f2486a.setSystemBarsAppearance(8, 8);
                return;
            }
            if (window != null) {
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
            }
            this.f2486a.setSystemBarsAppearance(0, 8);
        }
    }

    public static class e {
        public void a(boolean z12) {
        }

        public void b(boolean z12) {
        }
    }

    public g2(@NonNull Window window, @NonNull View view) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 30) {
            this.f2483a = new d(window);
            return;
        }
        if (i12 >= 26) {
            this.f2483a = new c(window, view);
        } else if (i12 >= 23) {
            this.f2483a = new b(window, view);
        } else {
            this.f2483a = new a(window, view);
        }
    }
}
