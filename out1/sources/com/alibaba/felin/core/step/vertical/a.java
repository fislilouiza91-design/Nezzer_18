package com.alibaba.felin.core.step.vertical;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FelinVerticalStepperItemView f10122a;

    public a(FelinVerticalStepperItemView felinVerticalStepperItemView) {
        this.f10122a = felinVerticalStepperItemView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        FelinVerticalStepperItemView felinVerticalStepperItemView = this.f10122a;
        int measuredHeight = felinVerticalStepperItemView.f10087d.getMeasuredHeight();
        ((ViewGroup.MarginLayoutParams) felinVerticalStepperItemView.f10087d.getLayoutParams()).topMargin = (felinVerticalStepperItemView.f10090g.getMeasuredHeight() - measuredHeight) / 2;
    }
}
