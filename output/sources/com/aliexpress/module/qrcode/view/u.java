package com.aliexpress.module.qrcode.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class u extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ XSLayout f34994a;

    public u(XSLayout xSLayout) {
        this.f34994a = xSLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702401380")) {
            iSurgeon.surgeon$dispatch("-1702401380", new Object[]{this, animator});
            return;
        }
        XSLayout xSLayout = this.f34994a;
        if (animator == xSLayout.f34921k) {
            xSLayout.f34921k = null;
        }
    }
}
