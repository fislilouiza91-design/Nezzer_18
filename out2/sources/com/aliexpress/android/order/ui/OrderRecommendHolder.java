package com.aliexpress.android.order.ui;

import android.view.View;
import com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderRecommendHolder;", "Lcom/aliexpress/android/order/ui/OrderBaseFloorHolder;", "Lcom/aliexpress/android/order/viewmodel/e0;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class OrderRecommendHolder extends OrderBaseFloorHolder<com.aliexpress.android.order.viewmodel.e0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final CommonRecommendService a;
    public boolean b;

    public OrderRecommendHolder(@NotNull View view, @Nullable CommonRecommendService commonRecommendService) {
        super(view);
        this.a = commonRecommendService;
    }

    public final void T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574689371")) {
            iSurgeon.surgeon$dispatch("-1574689371", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.order.ui.OrderBaseFloorHolder
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void S(@Nullable com.aliexpress.android.order.viewmodel.e0 e0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470996932")) {
            iSurgeon.surgeon$dispatch("1470996932", new Object[]{this, e0Var});
            return;
        }
        if (e0Var != null && e0Var.N0()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-944525020")) {
                iSurgeon2.surgeon$dispatch("-944525020", new Object[]{this, e0Var});
                return;
            }
            CommonRecommendService commonRecommendService = this.a;
            if (commonRecommendService == null) {
                return;
            }
            try {
                commonRecommendService.m(e0Var.S0());
                commonRecommendService.q("currentItemList", e0Var.O0());
                commonRecommendService.q("recommendInfo", e0Var.P0());
                commonRecommendService.b(!this.b);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            this.b = true;
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public final void onVisibleChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1741731703")) {
            iSurgeon.surgeon$dispatch("1741731703", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        CommonRecommendService commonRecommendService = this.a;
        if (commonRecommendService == null) {
            return;
        }
        if (z) {
            try {
                commonRecommendService.onDisplayPosChanged(getVisibleRect().top, getVisibleRect().bottom);
                Result.constructor-impl(kotlin.l.a);
                return;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        try {
            commonRecommendService.onDisplayPosChanged(0, 0);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
