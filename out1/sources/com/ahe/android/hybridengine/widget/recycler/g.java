package com.ahe.android.hybridengine.widget.recycler;

import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader;
import com.ahe.android.hybridengine.widget.recycler.refresh.TBSwipeRefreshLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements TBSwipeRefreshLayout.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p4.c f5900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AHERecyclerLayout f5901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TBSwipeRefreshLayout.e f5902c;

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBSwipeRefreshLayout.e
    public final void a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1323938121")) {
            iSurgeon.surgeon$dispatch("1323938121", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        TBSwipeRefreshLayout.e eVar = this.f5902c;
        if (eVar != null) {
            eVar.a(i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBSwipeRefreshLayout.e
    public final void b(TBAbsRefreshHeader.RefreshState refreshState, TBAbsRefreshHeader.RefreshState refreshState2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "48168288")) {
            iSurgeon.surgeon$dispatch("48168288", new Object[]{this, refreshState, refreshState2});
            return;
        }
        TBSwipeRefreshLayout.e eVar = this.f5902c;
        if (eVar != null) {
            eVar.b(refreshState, refreshState2);
        }
    }

    public final void c(TBSwipeRefreshLayout.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2061690726")) {
            iSurgeon.surgeon$dispatch("2061690726", new Object[]{this, eVar});
        } else {
            this.f5902c = eVar;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.refresh.TBSwipeRefreshLayout.e
    public final void onRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "967105083")) {
            iSurgeon.surgeon$dispatch("967105083", new Object[]{this});
            return;
        }
        AHERecyclerLayout aHERecyclerLayout = this.f5901b;
        if (aHERecyclerLayout != null) {
            aHERecyclerLayout.postEvent(this.f5900a);
        }
        TBSwipeRefreshLayout.e eVar = this.f5902c;
        if (eVar != null) {
            eVar.onRefresh();
        }
    }
}
