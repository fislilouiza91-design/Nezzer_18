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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.uc.crashsdk.export.LogType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f64325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArgbEvaluator f64326d = new ArgbEvaluator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64327a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f64328b = -1;

    public static int a(@Nullable Context context, float f12) {
        float f13 = context != null ? context.getResources().getDisplayMetrics().density : Resources.getSystem().getDisplayMetrics().density;
        if (f13 <= 0.0f) {
            f13 = 160.0f;
        }
        return (int) ((f12 * f13) + 0.5f);
    }

    public static int c(float f12, int i12) {
        return (Math.min(CommonSearchBar.STROKE_ALPHA_OPAQUE, Math.max(0, (int) (f12 * 255.0f))) << 24) + (i12 & AHEWidgetNode.MEASURED_SIZE_MASK);
    }

    public static c d() {
        if (f64325c == null) {
            synchronized (c.class) {
                try {
                    if (f64325c == null) {
                        f64325c = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f64325c;
    }

    @SuppressLint({"NewApi"})
    public static void f(int i12, Activity activity) {
        Window window;
        int statusBarColor;
        if (activity == null || (window = activity.getWindow()) == null || (statusBarColor = window.getStatusBarColor()) == i12) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(f64326d, Integer.valueOf(statusBarColor), Integer.valueOf(i12));
        valueAnimatorOfObject.addUpdateListener(new b(window));
        valueAnimatorOfObject.setDuration(200);
        valueAnimatorOfObject.setInterpolator(a.f64323a);
        valueAnimatorOfObject.start();
    }

    @SuppressLint({"NewApi"})
    public static void g(int i12, Activity activity) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null || window.getStatusBarColor() == i12) {
            return;
        }
        window.setStatusBarColor(i12);
    }

    public static void h(Activity activity) {
        Window window;
        View decorView;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(LogType.UNEXP_ANR);
    }

    public final void b(Activity activity, View view) {
        if (view != null) {
            view.setPadding(0, e(activity), 0, 0);
        }
    }

    public final int e(Context context) {
        int i12 = this.f64327a;
        if (i12 >= 0) {
            return i12;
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
        this.f64327a = dimensionPixelSize;
        return dimensionPixelSize;
    }
}
