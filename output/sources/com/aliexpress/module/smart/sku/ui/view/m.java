package com.aliexpress.module.smart.sku.ui.view;

import android.animation.ValueAnimator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class m implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f38501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RollingTextView f38502b;

    public m(ValueAnimator valueAnimator, RollingTextView rollingTextView) {
        this.f38501a = valueAnimator;
        this.f38502b = rollingTextView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055326926")) {
            iSurgeon.surgeon$dispatch("-1055326926", new Object[]{this, valueAnimator});
            return;
        }
        Object animatedValue = this.f38501a.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        float fFloatValue = ((Float) animatedValue).floatValue();
        RollingTextView rollingTextView = this.f38502b;
        rollingTextView.f38402b = fFloatValue;
        rollingTextView.invalidate();
    }
}
