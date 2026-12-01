package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TBSwipeRefreshLayout f6011a;

    public c(TBSwipeRefreshLayout tBSwipeRefreshLayout) {
        this.f6011a = tBSwipeRefreshLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157239893")) {
            iSurgeon.surgeon$dispatch("157239893", new Object[]{this, animator});
            return;
        }
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.f6011a;
        tBSwipeRefreshLayout.f5992n = false;
        tBSwipeRefreshLayout.f5981c.changeToState(TBLoadMoreFooter.LoadMoreState.NONE);
    }
}
