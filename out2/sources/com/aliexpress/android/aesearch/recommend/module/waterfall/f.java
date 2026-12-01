package com.aliexpress.android.aesearch.recommend.module.waterfall;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RcmdTabPageFragment a;

    public f(RcmdTabPageFragment rcmdTabPageFragment) {
        this.a = rcmdTabPageFragment;
    }

    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618688734")) {
            iSurgeon.surgeon$dispatch("618688734", new Object[]{this, recyclerView, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "rv");
        RcmdTabPageFragment rcmdTabPageFragment = this.a;
        com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar = rcmdTabPageFragment.c;
        if (bVar != null) {
            bVar.n(i != 0);
        }
        if (i == 0) {
            rcmdTabPageFragment.f3();
        }
    }
}
