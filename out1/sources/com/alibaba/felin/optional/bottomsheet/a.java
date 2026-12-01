package com.alibaba.felin.optional.bottomsheet;

import android.animation.Animator;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends BottomSheetLayout.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f10452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BottomSheetLayout f10453c;

    public a(BottomSheetLayout bottomSheetLayout, View view) {
        this.f10453c = bottomSheetLayout;
        this.f10452b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f10451a) {
            return;
        }
        BottomSheetLayout bottomSheetLayout = this.f10453c;
        bottomSheetLayout.f10431p = null;
        bottomSheetLayout.setState(BottomSheetLayout.State.HIDDEN);
        bottomSheetLayout.setSheetLayerTypeIfEnabled(0);
        bottomSheetLayout.removeView(this.f10452b);
        if (bottomSheetLayout.f10428m != null) {
            bottomSheetLayout.f10428m.onDismissed(bottomSheetLayout);
        }
        bottomSheetLayout.f10427l = null;
        bottomSheetLayout.f10428m = null;
        if (bottomSheetLayout.f10416a != null) {
            bottomSheetLayout.f10416a.run();
            bottomSheetLayout.f10416a = null;
        }
    }
}
