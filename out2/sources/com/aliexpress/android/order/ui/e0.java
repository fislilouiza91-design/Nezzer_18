package com.aliexpress.android.order.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicActivity;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e0 extends st.a<com.aliexpress.android.order.viewmodel.e0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public OrderRecommendHolder a;

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1804537832")) {
            return (OrderRecommendHolder) iSurgeon.surgeon$dispatch("-1804537832", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        OrderRecommendHolder orderRecommendHolder = this.a;
        if (orderRecommendHolder != null) {
            return orderRecommendHolder;
        }
        View view = new View(viewGroup.getContext());
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, 1));
        return new OrderRecommendHolder(view, null);
    }

    @Override // com.aliexpress.anc.adapter.multitype.h, com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder preInitHolder(ViewGroup viewGroup, Object obj) {
        CommonRecommendService commonRecommendService;
        SwipeRefreshLayout swipeRefreshLayoutS;
        com.aliexpress.android.order.viewmodel.e0 e0Var = (com.aliexpress.android.order.viewmodel.e0) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1577184741")) {
            return (OrderRecommendHolder) iSurgeon.surgeon$dispatch("1577184741", new Object[]{this, viewGroup, e0Var});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        kotlin.jvm.internal.i.f(e0Var, AHEWrapperView.DATA);
        if (this.a == null) {
            AEBasicActivity context = viewGroup.getContext();
            AEBasicActivity aEBasicActivity = context instanceof AEBasicActivity ? context : null;
            if (aEBasicActivity == null || (swipeRefreshLayoutS = (commonRecommendService = new CommonRecommendService()).s(aEBasicActivity, e0Var.S0())) == null) {
                return null;
            }
            ViewParent parent = swipeRefreshLayoutS.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(swipeRefreshLayoutS);
            }
            OrderRecommendHolder orderRecommendHolder = new OrderRecommendHolder(swipeRefreshLayoutS, commonRecommendService);
            orderRecommendHolder.T();
            this.a = orderRecommendHolder;
        }
        OrderRecommendHolder orderRecommendHolder2 = this.a;
        if (orderRecommendHolder2 != null) {
            orderRecommendHolder2.S(e0Var);
        }
        return this.a;
    }
}
