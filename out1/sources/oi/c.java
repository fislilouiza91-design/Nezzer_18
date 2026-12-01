package oi;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.render.common.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f15173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArgbEvaluator f15174d = new ArgbEvaluator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15175a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15176b = -1;

    public static int a(@Nullable Context context, float f10) {
        float f11 = context != null ? context.getResources().getDisplayMetrics().density : Resources.getSystem().getDisplayMetrics().density;
        if (f11 <= 0.0f) {
            f11 = 160.0f;
        }
        return (int) ((f10 * f11) + 0.5f);
    }

    public static int c(float f10, int i10) {
        return (Math.min(255, Math.max(0, (int) (f10 * 255.0f))) << 24) + (i10 & AHEWidgetNode.MEASURED_SIZE_MASK);
    }

    public static c d() {
        if (f15173c == null) {
            synchronized (c.class) {
                try {
                    if (f15173c == null) {
                        f15173c = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f15173c;
    }

    @SuppressLint({"NewApi"})
    public static void f(int i10, Activity activity) {
        Window window;
        int statusBarColor;
        if (activity == null || (window = activity.getWindow()) == null || (statusBarColor = window.getStatusBarColor()) == i10) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(f15174d, Integer.valueOf(statusBarColor), Integer.valueOf(i10));
        valueAnimatorOfObject.addUpdateListener(new b(window));
        valueAnimatorOfObject.setDuration(200);
        valueAnimatorOfObject.setInterpolator(a.f15171a);
        valueAnimatorOfObject.start();
    }

    @SuppressLint({"NewApi"})
    public static void g(int i10, Activity activity) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null || window.getStatusBarColor() == i10) {
            return;
        }
        window.setStatusBarColor(i10);
    }

    public static void h(Activity activity) {
        Window window;
        View decorView;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(1280);
    }

    public final void b(Activity activity, View view) {
        if (view != null) {
            view.setPadding(0, e(activity), 0, 0);
        }
    }

    public final int e(Context context) {
        int i10 = this.f15175a;
        if (i10 >= 0) {
            return i10;
        }
        Resources resources = context != null ? context.getResources() : Resources.getSystem();
        int identifier = resources.getIdentifier("status_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android");
        int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
        if (dimensionPixelSize <= 0) {
            dimensionPixelSize = a(context, 25.0f);
        }
        if (dimensionPixelSize < 0) {
            return 0;
        }
        this.f15175a = dimensionPixelSize;
        return dimensionPixelSize;
    }
}
