package com.alibaba.felin.core.splash;

import android.animation.Animator;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f10080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SplashView f10081b;

    public b(SplashView splashView, ViewGroup viewGroup) {
        this.f10081b = splashView;
        this.f10080a = viewGroup;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ViewGroup viewGroup = this.f10080a;
        SplashView splashView = this.f10081b;
        viewGroup.removeView(splashView);
        SplashView.access$600(splashView);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f10080a;
        SplashView splashView = this.f10081b;
        viewGroup.removeView(splashView);
        SplashView.access$600(splashView);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
