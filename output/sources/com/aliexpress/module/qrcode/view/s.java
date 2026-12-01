package com.aliexpress.module.qrcode.view;

import android.animation.ValueAnimator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class s implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TakePhotoView f34991a;

    public s(TakePhotoView takePhotoView) {
        this.f34991a = takePhotoView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1617107419")) {
            iSurgeon.surgeon$dispatch("1617107419", new Object[]{this, valueAnimator});
            return;
        }
        long currentPlayTime = valueAnimator.getCurrentPlayTime() % valueAnimator.getDuration();
        if (currentPlayTime > 800) {
            return;
        }
        float f12 = currentPlayTime / 800.0f;
        TakePhotoView takePhotoView = this.f34991a;
        int i12 = (int) (((takePhotoView.D - takePhotoView.C) * f12) + takePhotoView.C);
        takePhotoView.E.setAlpha((int) ((1.0f - f12) * 51.0f));
        takePhotoView.G = i12;
        takePhotoView.invalidate();
    }
}
