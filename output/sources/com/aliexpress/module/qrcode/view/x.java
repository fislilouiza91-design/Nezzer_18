package com.aliexpress.module.qrcode.view;

import android.animation.ValueAnimator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class x implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ XSLayout f34998a;

    public x(XSLayout xSLayout) {
        this.f34998a = xSLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809007606")) {
            iSurgeon.surgeon$dispatch("-1809007606", new Object[]{this, valueAnimator});
            return;
        }
        Float f12 = (Float) valueAnimator.getAnimatedValue();
        if (f12 == null) {
            return;
        }
        float fFloatValue = f12.floatValue();
        XSLayout xSLayout = this.f34998a;
        xSLayout.setTranslationY(xSLayout.f34917g - fFloatValue);
    }
}
