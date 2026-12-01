package androidx.core.view;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f1952a;

    @RequiresApi(16)
    public static class a {
        @DoNotInline
        public static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
            return viewPropertyAnimator.withEndAction(runnable);
        }

        @DoNotInline
        public static ViewPropertyAnimator b(ViewPropertyAnimator viewPropertyAnimator) {
            return viewPropertyAnimator.withLayer();
        }

        @DoNotInline
        public static ViewPropertyAnimator c(ViewPropertyAnimator viewPropertyAnimator, Runnable runnable) {
            return viewPropertyAnimator.withStartAction(runnable);
        }
    }

    @RequiresApi(19)
    public static class b {
        @DoNotInline
        public static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    public d1(View view) {
        this.f1952a = new WeakReference<>(view);
    }

    @NonNull
    public final void a(float f10) {
        View view = this.f1952a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
    }

    public final void b() {
        View view = this.f1952a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    @NonNull
    public final void c(long j10) {
        View view = this.f1952a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
    }

    @NonNull
    public final void d(@Nullable Interpolator interpolator) {
        View view = this.f1952a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
    }

    @NonNull
    public final void e(@Nullable e1 e1Var) {
        View view = this.f1952a.get();
        if (view != null) {
            if (e1Var != null) {
                view.animate().setListener(new c1(e1Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    @NonNull
    public final void f(long j10) {
        View view = this.f1952a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
    }

    public final void g() {
        View view = this.f1952a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    @NonNull
    public final void h(float f10) {
        View view = this.f1952a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
    }

    @NonNull
    @SuppressLint({"WrongConstant"})
    public final void i() {
        View view = this.f1952a.get();
        if (view != null) {
            a.b(view.animate());
        }
    }
}
