package com.alibaba.felin.core.splash;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SplashView f10079a;

    public a(SplashView splashView) {
        this.f10079a = splashView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        SplashView splashView = this.f10079a;
        splashView.setAlpha(1.0f - (2.0f * fFloatValue));
        float f10 = fFloatValue + 1.0f;
        splashView.setScaleX(f10);
        splashView.setScaleY(f10);
    }
}
