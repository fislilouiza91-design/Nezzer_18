package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f3466a;

    public f(SwipeRefreshLayout swipeRefreshLayout) {
        this.f3466a = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        SwipeRefreshLayout swipeRefreshLayout = this.f3466a;
        float f11 = swipeRefreshLayout.mStartingScale;
        swipeRefreshLayout.setAnimationProgress(((-f11) * f10) + f11);
        swipeRefreshLayout.moveToStart(f10);
    }
}
