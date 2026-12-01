package com.aliexpress.component.countrypicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShippingAddressSelectActivity a;

    public w(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        this.a = shippingAddressSelectActivity;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560463402")) {
            iSurgeon.surgeon$dispatch("-560463402", new Object[]{this, animator});
        } else {
            this.a.dismissTipView();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1154859192")) {
            iSurgeon.surgeon$dispatch("1154859192", new Object[]{this, animator});
            return;
        }
        animator.pause();
        this.a.E.sendEmptyMessageDelayed(7, 300L);
        com.aliexpress.service.utils.l.e("ShippingAddressSelectActivity", "repeat", new Object[0]);
    }
}
