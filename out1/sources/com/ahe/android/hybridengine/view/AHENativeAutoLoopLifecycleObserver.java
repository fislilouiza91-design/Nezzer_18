package com.ahe.android.hybridengine.view;

import androidx.annotation.NonNull;
import androidx.p002lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeAutoLoopLifecycleObserver implements androidx.p002lifecycle.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AHENativeAutoLoopRecyclerView f5369a;

    public AHENativeAutoLoopLifecycleObserver(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView) {
        this.f5369a = aHENativeAutoLoopRecyclerView;
    }

    @Override // androidx.p002lifecycle.i
    public final void onCreate(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468126225")) {
            iSurgeon.surgeon$dispatch("1468126225", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onDestroy(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913270389")) {
            iSurgeon.surgeon$dispatch("913270389", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onPause(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2016517071")) {
            iSurgeon.surgeon$dispatch("-2016517071", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onResume(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558108290")) {
            iSurgeon.surgeon$dispatch("558108290", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onStart(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931320221")) {
            iSurgeon.surgeon$dispatch("931320221", new Object[]{this, xVar});
            return;
        }
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = this.f5369a;
        if (aHENativeAutoLoopRecyclerView != null) {
            try {
                if (aHENativeAutoLoopRecyclerView.isShown()) {
                    aHENativeAutoLoopRecyclerView.startTimer();
                } else {
                    aHENativeAutoLoopRecyclerView.stopTimer();
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onStop(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750227415")) {
            iSurgeon.surgeon$dispatch("1750227415", new Object[]{this, xVar});
            return;
        }
        try {
            AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = this.f5369a;
            if (aHENativeAutoLoopRecyclerView != null) {
                aHENativeAutoLoopRecyclerView.stopTimer();
            }
        } catch (Exception unused) {
        }
    }
}
