package com.alibaba.felin.core.step.vertical;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FelinVerticalStepperItemView f12231a;

    public a(FelinVerticalStepperItemView felinVerticalStepperItemView) {
        this.f12231a = felinVerticalStepperItemView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        FelinVerticalStepperItemView felinVerticalStepperItemView = this.f12231a;
        int measuredHeight = felinVerticalStepperItemView.f12196d.getMeasuredHeight();
        ((ViewGroup.MarginLayoutParams) felinVerticalStepperItemView.f12196d.getLayoutParams()).topMargin = (felinVerticalStepperItemView.f12199g.getMeasuredHeight() - measuredHeight) / 2;
    }
}
