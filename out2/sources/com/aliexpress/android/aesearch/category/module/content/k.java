package com.aliexpress.android.aesearch.category.module.content;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.content.feedback.NegativeFeedbackDismissHelper;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CategoryFeedFragment a;

    public k(CategoryFeedFragment categoryFeedFragment) {
        this.a = categoryFeedFragment;
    }

    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        int[] iArrFindLastVisibleItemPositions;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980458586")) {
            iSurgeon.surgeon$dispatch("980458586", new Object[]{this, recyclerView, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
        if (i == 1) {
            NegativeFeedbackDismissHelper.a.a();
        }
        if (i != 0) {
            return;
        }
        StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
        Integer numV = null;
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? layoutManager : null;
        if (staggeredGridLayoutManager != null && (iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions((int[]) null)) != null) {
            numV = kotlin.collections.o.v(iArrFindLastVisibleItemPositions);
        }
        if (numV != null) {
            this.a.a3().v1(numV.intValue());
        }
    }
}
