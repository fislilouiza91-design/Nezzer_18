package com.etao.feimagesearch.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ NewDotAnimView a;

    public f(NewDotAnimView newDotAnimView) {
        this.a = newDotAnimView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        NewDotAnimView newDotAnimView = this.a;
        if (!newDotAnimView.t || newDotAnimView.s == null) {
            return;
        }
        newDotAnimView.s.start();
    }
}
