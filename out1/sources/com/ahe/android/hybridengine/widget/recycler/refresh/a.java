package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TBSwipeRefreshLayout f6009a;

    public a(TBSwipeRefreshLayout tBSwipeRefreshLayout) {
        this.f6009a = tBSwipeRefreshLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488340951")) {
            iSurgeon.surgeon$dispatch("488340951", new Object[]{this, animator});
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1543464120")) {
            iSurgeon.surgeon$dispatch("1543464120", new Object[]{this, animator});
        } else {
            this.f6009a.f5980b.changeToState(TBAbsRefreshHeader.RefreshState.SECOND_FLOOR_END);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1493050730")) {
            iSurgeon.surgeon$dispatch("-1493050730", new Object[]{this, animator});
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "60900369")) {
            iSurgeon.surgeon$dispatch("60900369", new Object[]{this, animator});
        }
    }
}
