package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.animation.ValueAnimator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f8116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TBSwipeRefreshLayout f8117b;

    public e(TBSwipeRefreshLayout tBSwipeRefreshLayout, ValueAnimator valueAnimator) {
        this.f8117b = tBSwipeRefreshLayout;
        this.f8116a = valueAnimator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30813501")) {
            iSurgeon.surgeon$dispatch("-30813501", new Object[]{this, valueAnimator});
            return;
        }
        int iIntValue = ((Integer) this.f8116a.getAnimatedValue()).intValue();
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.f8117b;
        tBSwipeRefreshLayout.i(iIntValue - tBSwipeRefreshLayout.f8083b.getTop());
    }
}
