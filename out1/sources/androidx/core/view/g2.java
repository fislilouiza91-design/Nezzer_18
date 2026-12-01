package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1955a;

    @RequiresApi(20)
    public static class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Window f1956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final View f1957b;

        public a(@NonNull Window window, @NonNull View view) {
            this.f1956a = window;
            this.f1957b = view;
        }
    }

    @RequiresApi(23)
    public static class b extends a {
        @Override // androidx.core.view.g2.e
        public final void b(boolean z10) {
            Window window = this.f1956a;
            if (!z10) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            } else {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
            }
        }
    }

    @RequiresApi(26)
    public static class c extends b {
        @Override // androidx.core.view.g2.e
        public final void a(boolean z10) {
            Window window = this.f1956a;
            if (!z10) {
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

    @RequiresApi(v0.b.HIGH_LIMITED_APP_NUM)
    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsetsController f1958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Window f1959b;

        public d(@NonNull Window window) {
            WindowInsetsController insetsController = window.getInsetsController();
            new androidx.collection.h();
            this.f1958a = insetsController;
            this.f1959b = window;
        }

        @Override // androidx.core.view.g2.e
        public final void a(boolean z10) {
            Window window = this.f1959b;
            if (z10) {
                if (window != null) {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                }
                this.f1958a.setSystemBarsAppearance(16, 16);
                return;
            }
            if (window != null) {
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
            }
            this.f1958a.setSystemBarsAppearance(0, 16);
        }

        @Override // androidx.core.view.g2.e
        public final void b(boolean z10) {
            Window window = this.f1959b;
            if (z10) {
                if (window != null) {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                }
                this.f1958a.setSystemBarsAppearance(8, 8);
                return;
            }
            if (window != null) {
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
            }
            this.f1958a.setSystemBarsAppearance(0, 8);
        }
    }

    public static class e {
        public void a(boolean z10) {
        }

        public void b(boolean z10) {
        }
    }

    public g2(@NonNull Window window, @NonNull View view) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f1955a = new d(window);
            return;
        }
        if (i10 >= 26) {
            this.f1955a = new c(window, view);
        } else if (i10 >= 23) {
            this.f1955a = new b(window, view);
        } else {
            this.f1955a = new a(window, view);
        }
    }
}
