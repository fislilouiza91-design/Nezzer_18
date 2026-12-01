package com.ahe.android.preview;

import android.view.View;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends AHERootView.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AHERootView f6215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f6216b;

    public e(f fVar, AHERootView aHERootView) {
        this.f6216b = fVar;
        this.f6215a = aHERootView;
    }

    @Override // com.ahe.android.hybridengine.AHERootView.a
    public final void c(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823025960")) {
            iSurgeon.surgeon$dispatch("1823025960", new Object[]{this, aHERootView});
        } else {
            this.f6216b.f6219c.h().F(aHERootView);
        }
    }

    @Override // com.ahe.android.hybridengine.AHERootView.a
    public final void e(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1566172043")) {
            iSurgeon.surgeon$dispatch("1566172043", new Object[]{this, aHERootView});
        } else {
            this.f6216b.f6219c.h().H(aHERootView);
        }
    }

    @Override // com.ahe.android.hybridengine.AHERootView.a
    public final void h(@NonNull View view, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118427938")) {
            iSurgeon.surgeon$dispatch("-118427938", new Object[]{this, view, Integer.valueOf(i10)});
            return;
        }
        AHERootView aHERootView = this.f6215a;
        f fVar = this.f6216b;
        if (i10 == 0) {
            fVar.f6219c.h().F(aHERootView);
        } else {
            fVar.f6219c.h().H(aHERootView);
        }
    }

    @Override // com.ahe.android.hybridengine.AHERootView.a
    public final void j(int i10, AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1399618422")) {
            iSurgeon.surgeon$dispatch("-1399618422", new Object[]{this, aHERootView, Integer.valueOf(i10)});
            return;
        }
        f fVar = this.f6216b;
        if (i10 == 0) {
            fVar.f6219c.h().F(aHERootView);
        } else {
            fVar.f6219c.h().H(aHERootView);
        }
    }
}
