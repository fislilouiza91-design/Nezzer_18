package com.aliexpress.android.aesearch.srp.module.waterfall;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.collections.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ItemListModule a;

    public f(ItemListModule itemListModule) {
        this.a = itemListModule;
    }

    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273774038")) {
            iSurgeon.surgeon$dispatch("273774038", new Object[]{this, recyclerView, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "rv");
        Boolean boolValueOf = Boolean.valueOf(i != 0);
        ItemListModule itemListModule = this.a;
        itemListModule.k(boolValueOf, "event_list_scroll_state_changed");
        com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar = itemListModule.k;
        if (bVar != null) {
            bVar.n(i != 0);
        }
        if (i == 0) {
            ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
            if (itemListModuleViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (itemListModuleViewModel.j1()) {
                ItemListModule.u(itemListModule);
            }
        }
    }

    public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000779657")) {
            iSurgeon.surgeon$dispatch("2000779657", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "rv");
        ItemListModule itemListModule = this.a;
        int i3 = itemListModule.p + i2;
        itemListModule.p = i3;
        itemListModule.k(Integer.valueOf(i3), "event_list_scrolled_offset");
        StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? layoutManager : null;
        if (staggeredGridLayoutManager == null) {
            return;
        }
        int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(new int[staggeredGridLayoutManager.getSpanCount()]);
        kotlin.jvm.internal.i.e(iArrFindLastVisibleItemPositions, "lm.findLastVisibleItemPositions(positions)");
        Integer numV = o.v(iArrFindLastVisibleItemPositions);
        if (numV != null) {
            itemListModule.k(numV, "event_list_last_visible_position");
        }
    }
}
