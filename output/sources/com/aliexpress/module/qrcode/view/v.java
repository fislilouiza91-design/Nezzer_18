package com.aliexpress.module.qrcode.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class v extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f34995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ XSLayout f34996b;

    public v(XSLayout xSLayout, Integer num) {
        this.f34996b = xSLayout;
        this.f34995a = num;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-732820357")) {
            iSurgeon.surgeon$dispatch("-732820357", new Object[]{this, animator});
        } else if (this.f34995a != null) {
            XSLayout xSLayout = this.f34996b;
            xSLayout.c(xSLayout.f34912b, true);
        }
    }
}
