package com.alibaba.felin.core.pager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f9824b;

    public /* synthetic */ b(View view, int i10) {
        this.f9823a = i10;
        this.f9824b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f9823a) {
            case 0:
                MaterialPagerIndicator materialPagerIndicator = (MaterialPagerIndicator) this.f9824b;
                materialPagerIndicator.b();
                materialPagerIndicator.f9800w = false;
                break;
            default:
                BottomAppBar bottomAppBar = this.f9824b;
                BottomAppBar.access$1600(bottomAppBar);
                BottomAppBar.access$1702(bottomAppBar, (Animator) null);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f9823a) {
            case 1:
                BottomAppBar.access$1500(this.f9824b);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
