package com.ahe.android.hybridengine;

import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.recycler.loadmore.AHEAbsOnLoadMoreView;
import com.ahe.android.hybridengine.widget.recycler.refresh.TBAbsRefreshHeader;
import com.ahe.android.hybridengine.widget.recycler.refresh.TBSwipeRefreshLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final TBSwipeRefreshLayout.e a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709255664")) {
            return (TBSwipeRefreshLayout.e) iSurgeon.surgeon$dispatch("-709255664", new Object[]{this, str});
        }
        return null;
    }

    public final RecyclerView.OnScrollListener b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683068015")) {
            return (RecyclerView.OnScrollListener) iSurgeon.surgeon$dispatch("683068015", new Object[]{this, str});
        }
        return null;
    }

    public final AHEAbsOnLoadMoreView c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305171952")) {
            return (AHEAbsOnLoadMoreView) iSurgeon.surgeon$dispatch("-305171952", new Object[]{this, str});
        }
        return null;
    }

    public final TBAbsRefreshHeader d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941040079")) {
            return (TBAbsRefreshHeader) iSurgeon.surgeon$dispatch("941040079", new Object[]{this, str});
        }
        return null;
    }
}
