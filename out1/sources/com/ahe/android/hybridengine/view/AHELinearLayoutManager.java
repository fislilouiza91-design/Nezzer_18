package com.ahe.android.hybridengine.view;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHELinearLayoutManager extends LinearLayoutManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5367a;

    public AHELinearLayoutManager(Context context) {
        super(context);
        this.f5367a = true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933988431")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-933988431", new Object[]{this})).booleanValue();
        }
        return this.f5367a && super.canScrollHorizontally();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1088557601")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1088557601", new Object[]{this})).booleanValue();
        }
        return this.f5367a && super.canScrollVertically();
    }

    public final void k(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240711031")) {
            iSurgeon.surgeon$dispatch("240711031", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5367a = z10;
        }
    }
}
