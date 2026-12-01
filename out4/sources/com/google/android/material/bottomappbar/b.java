package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends AnimatorListenerAdapter {
    public final /* synthetic */ BottomAppBar a;

    public b(BottomAppBar bottomAppBar) {
        this.a = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        BottomAppBar bottomAppBar = this.a;
        bottomAppBar.fabAnimationListener.onAnimationStart(animator);
        FloatingActionButton floatingActionButtonAccess$2200 = BottomAppBar.access$2200(bottomAppBar);
        if (floatingActionButtonAccess$2200 != null) {
            floatingActionButtonAccess$2200.setTranslationX(bottomAppBar.getFabTranslationX());
        }
    }
}
