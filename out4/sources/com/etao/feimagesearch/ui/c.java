package com.etao.feimagesearch.ui;

import android.view.animation.Animation;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Animation.AnimationListener {
    public final /* synthetic */ DetectView a;

    public c(DetectView detectView) {
        this.a = detectView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        DetectView detectView = this.a;
        detectView.n = 0;
        detectView.invalidate();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
