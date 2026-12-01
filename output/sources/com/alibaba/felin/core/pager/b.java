package com.alibaba.felin.core.pager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f11933b;

    public /* synthetic */ b(View view, int i12) {
        this.f11932a = i12;
        this.f11933b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f11932a) {
            case 0:
                MaterialPagerIndicator materialPagerIndicator = (MaterialPagerIndicator) this.f11933b;
                materialPagerIndicator.b();
                materialPagerIndicator.f11909w = false;
                break;
            default:
                BottomAppBar bottomAppBar = (BottomAppBar) this.f11933b;
                BottomAppBar.access$1600(bottomAppBar);
                bottomAppBar.f44892c = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f11932a) {
            case 1:
                ((BottomAppBar) this.f11933b).a();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
