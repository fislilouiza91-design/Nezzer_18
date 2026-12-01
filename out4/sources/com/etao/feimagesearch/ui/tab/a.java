package com.etao.feimagesearch.ui.tab;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ScanIcon a;

    public a(ScanIcon scanIcon) {
        this.a = scanIcon;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ScanIcon scanIcon = this.a;
        scanIcon.l = fFloatValue;
        scanIcon.invalidate();
    }
}
