package com.etao.feimagesearch.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewDotAnimView f42186a;

    public f(NewDotAnimView newDotAnimView) {
        this.f42186a = newDotAnimView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        NewDotAnimView newDotAnimView = this.f42186a;
        if (!newDotAnimView.f42138t || newDotAnimView.f42137s == null) {
            return;
        }
        newDotAnimView.f42137s.start();
    }
}
