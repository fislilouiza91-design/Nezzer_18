package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y0 extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuNPAncScaleImageHeaderVH a;

    public y0(AISkuNPAncScaleImageHeaderVH aISkuNPAncScaleImageHeaderVH) {
        this.a = aISkuNPAncScaleImageHeaderVH;
    }

    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        Integer numValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205125740")) {
            iSurgeon.surgeon$dispatch("205125740", new Object[]{this, recyclerView, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            AISkuNPAncScaleImageHeaderVH aISkuNPAncScaleImageHeaderVH = this.a;
            PagerSnapHelper pagerSnapHelper = aISkuNPAncScaleImageHeaderVH.l;
            View viewFindSnapView = pagerSnapHelper != null ? pagerSnapHelper.findSnapView(layoutManager) : null;
            if (viewFindSnapView != null) {
                RecyclerView recyclerView2 = aISkuNPAncScaleImageHeaderVH.k;
                if (recyclerView2 == null) {
                    kotlin.jvm.internal.i.o("viewPager");
                    throw null;
                }
                numValueOf = Integer.valueOf(recyclerView2.getChildAdapterPosition(viewFindSnapView));
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var = aISkuNPAncScaleImageHeaderVH.h;
                if (h2Var == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                GalaxySKUPropertyValue galaxySKUPropertyValueP0 = h2Var.P0(iIntValue);
                if ((galaxySKUPropertyValueP0 == null || !galaxySKUPropertyValueP0.isSelected()) && galaxySKUPropertyValueP0 != null) {
                    com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var2 = aISkuNPAncScaleImageHeaderVH.h;
                    if (h2Var2 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    h2Var2.N0().y1(galaxySKUPropertyValueP0, "ChangeHeadSkuImage");
                }
                RecyclerView recyclerView3 = aISkuNPAncScaleImageHeaderVH.k;
                if (recyclerView3 == null) {
                    kotlin.jvm.internal.i.o("viewPager");
                    throw null;
                }
                RecyclerView.Adapter adapter = recyclerView3.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                RemoteImageView remoteImageView = aISkuNPAncScaleImageHeaderVH.e;
                if (itemCount == 1) {
                    if (com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) {
                        ViewGroup.LayoutParams layoutParams = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                        marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                        if (marginLayoutParams == null) {
                            return;
                        }
                        marginLayoutParams.rightMargin = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) * 0.15d);
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams2 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                    marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams == null) {
                        return;
                    }
                    marginLayoutParams.leftMargin = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) * 0.15d);
                    return;
                }
                if (itemCount > 1 && numValueOf.intValue() == itemCount - 1) {
                    if (com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) {
                        ViewGroup.LayoutParams layoutParams3 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                        marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                        if (marginLayoutParams == null) {
                            return;
                        }
                        marginLayoutParams.rightMargin = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) * 0.3d);
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams4 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                    marginLayoutParams = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                    if (marginLayoutParams == null) {
                        return;
                    }
                    marginLayoutParams.leftMargin = (int) (((double) com.aliexpress.service.utils.a.i(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) * 0.3d);
                    return;
                }
                if (com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext())) {
                    ViewGroup.LayoutParams layoutParams5 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                    if (marginLayoutParams2 == null) {
                        return;
                    }
                    com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var3 = aISkuNPAncScaleImageHeaderVH.h;
                    if (h2Var3 != null) {
                        marginLayoutParams2.rightMargin = h2Var3.S0() ? com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext(), 12.0f) : 0;
                        return;
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
                ViewGroup.LayoutParams layoutParams6 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                if (marginLayoutParams3 == null) {
                    return;
                }
                com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var4 = aISkuNPAncScaleImageHeaderVH.h;
                if (h2Var4 != null) {
                    marginLayoutParams3.leftMargin = h2Var4.S0() ? com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) aISkuNPAncScaleImageHeaderVH).itemView.getContext(), 12.0f) : 0;
                } else {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }
        }
    }

    public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805464525")) {
            iSurgeon.surgeon$dispatch("-805464525", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
        }
    }
}
