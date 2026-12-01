package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.animation.ValueAnimator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TBSwipeRefreshLayout f8113a;

    public b(TBSwipeRefreshLayout tBSwipeRefreshLayout) {
        this.f8113a = tBSwipeRefreshLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112163001")) {
            iSurgeon.surgeon$dispatch("-112163001", new Object[]{this, valueAnimator});
            return;
        }
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.f8113a;
        tBSwipeRefreshLayout.f8103v = iIntValue;
        tBSwipeRefreshLayout.h();
    }
}
