package com.etao.feimagesearch.ui.tab;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanIcon f42238a;

    public a(ScanIcon scanIcon) {
        this.f42238a = scanIcon;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ScanIcon scanIcon = this.f42238a;
        scanIcon.f42217l = fFloatValue;
        scanIcon.invalidate();
    }
}
