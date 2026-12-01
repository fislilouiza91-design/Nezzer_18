package oi;

import android.animation.ValueAnimator;
import android.view.Window;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Window f15172a;

    public b(Window window) {
        this.f15172a = window;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f15172a.setStatusBarColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
