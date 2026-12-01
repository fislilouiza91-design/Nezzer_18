package com.aliexpress.android.aeaicart.ui.recommend;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AddOnRecommendListPage a;

    public e(AddOnRecommendListPage addOnRecommendListPage) {
        this.a = addOnRecommendListPage;
    }

    public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
        int iFindLastVisibleItemPosition = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439284855")) {
            iSurgeon.surgeon$dispatch("-1439284855", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        i.f(recyclerView, "recyclerView");
        StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        try {
            int itemCount = layoutManager.getItemCount();
            boolean z = layoutManager instanceof StaggeredGridLayoutManager;
            AddOnRecommendListPage addOnRecommendListPage = this.a;
            if (z) {
                int[] iArrFindLastVisibleItemPositions = layoutManager.findLastVisibleItemPositions((int[]) null);
                i.e(iArrFindLastVisibleItemPositions, "lastVisibleItemPositions");
                iFindLastVisibleItemPosition = AddOnRecommendListPage.f(addOnRecommendListPage, iArrFindLastVisibleItemPositions);
            } else if (layoutManager instanceof GridLayoutManager) {
                iFindLastVisibleItemPosition = ((GridLayoutManager) layoutManager).findLastVisibleItemPosition();
            } else if (layoutManager instanceof LinearLayoutManager) {
                iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
            }
            if (itemCount > addOnRecommendListPage.h) {
                addOnRecommendListPage.h = itemCount;
            }
            if (addOnRecommendListPage.m != null && itemCount != 1 && iFindLastVisibleItemPosition + addOnRecommendListPage.i > itemCount) {
                addOnRecommendListPage.j(true);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
