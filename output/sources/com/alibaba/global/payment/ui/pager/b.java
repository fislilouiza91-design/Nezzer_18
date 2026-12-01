package com.alibaba.global.payment.ui.pager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentMaterialPagerIndicator f13443a;

    public b(PaymentMaterialPagerIndicator paymentMaterialPagerIndicator) {
        this.f13443a = paymentMaterialPagerIndicator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "724269845")) {
            iSurgeon.surgeon$dispatch("724269845", new Object[]{this, animator});
            return;
        }
        PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = this.f13443a;
        paymentMaterialPagerIndicator.b();
        paymentMaterialPagerIndicator.f13420w = false;
    }
}
