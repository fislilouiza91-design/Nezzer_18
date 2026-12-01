package com.alibaba.felin.optional.bottomsheet;

import android.animation.Animator;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends BottomSheetLayout.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f12561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BottomSheetLayout f12562c;

    public a(BottomSheetLayout bottomSheetLayout, View view) {
        this.f12562c = bottomSheetLayout;
        this.f12561b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f12560a) {
            return;
        }
        BottomSheetLayout bottomSheetLayout = this.f12562c;
        bottomSheetLayout.f12540p = null;
        bottomSheetLayout.setState(BottomSheetLayout.State.HIDDEN);
        bottomSheetLayout.setSheetLayerTypeIfEnabled(0);
        bottomSheetLayout.removeView(this.f12561b);
        if (bottomSheetLayout.f12537m != null) {
            bottomSheetLayout.f12537m.onDismissed(bottomSheetLayout);
        }
        bottomSheetLayout.f12536l = null;
        bottomSheetLayout.f12537m = null;
        if (bottomSheetLayout.f12525a != null) {
            bottomSheetLayout.f12525a.run();
            bottomSheetLayout.f12525a = null;
        }
    }
}
