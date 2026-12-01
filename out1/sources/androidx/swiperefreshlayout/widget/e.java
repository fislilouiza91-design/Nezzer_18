package androidx.swiperefreshlayout.widget;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f3465c;

    public e(SwipeRefreshLayout swipeRefreshLayout, int i10, int i11) {
        this.f3465c = swipeRefreshLayout;
        this.f3463a = i10;
        this.f3464b = i11;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        CircularProgressDrawable circularProgressDrawable = this.f3465c.mProgress;
        int i10 = this.f3463a;
        circularProgressDrawable.setAlpha((int) (((this.f3464b - i10) * f10) + i10));
    }
}
