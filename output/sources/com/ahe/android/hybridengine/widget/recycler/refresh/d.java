package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.animation.ValueAnimator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TBSwipeRefreshLayout f8115a;

    public d(TBSwipeRefreshLayout tBSwipeRefreshLayout) {
        this.f8115a = tBSwipeRefreshLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51150876")) {
            iSurgeon.surgeon$dispatch("-51150876", new Object[]{this, valueAnimator});
            return;
        }
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.f8115a;
        TBAbsRefreshHeader tBAbsRefreshHeader = tBSwipeRefreshLayout.f8083b;
        int i12 = tBSwipeRefreshLayout.mFrom;
        tBAbsRefreshHeader.setProgress((iIntValue - i12) / ((tBSwipeRefreshLayout.mOriginalOffsetTop - i12) * 1.0f));
        tBSwipeRefreshLayout.i(iIntValue - tBSwipeRefreshLayout.f8083b.getTop());
    }
}
