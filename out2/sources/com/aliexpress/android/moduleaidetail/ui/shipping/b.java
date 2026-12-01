package com.aliexpress.android.moduleaidetail.ui.shipping;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.List;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AICardShippingProvider.AICardShippingHolder a;

    public b(AICardShippingProvider.AICardShippingHolder aICardShippingHolder) {
        this.a = aICardShippingHolder;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        PagerSnapHelper pagerSnapHelper;
        View viewFindSnapView;
        int position;
        SelectedShippingInfo selectedShippingInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2100767033")) {
            iSurgeon.surgeon$dispatch("2100767033", new Object[]{this, recyclerView, Integer.valueOf(i)});
            return;
        }
        i.f(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        AICardShippingProvider.AICardShippingHolder aICardShippingHolder = this.a;
        if (i == 1 && (selectedShippingInfo = (SelectedShippingInfo) y.J(aICardShippingHolder.i, (List) aICardShippingHolder.j)) != null) {
            AICardShippingProvider.AICardShippingHolder.c0(aICardShippingHolder, selectedShippingInfo, "DetailShipping_options_swipe", 0);
        }
        if (i != 0 || (linearLayoutManager = aICardShippingHolder.p) == null || (pagerSnapHelper = aICardShippingHolder.o) == null || (viewFindSnapView = pagerSnapHelper.findSnapView(linearLayoutManager)) == null || (position = linearLayoutManager.getPosition(viewFindSnapView)) == -1) {
            return;
        }
        aICardShippingHolder.e0(position);
    }
}
