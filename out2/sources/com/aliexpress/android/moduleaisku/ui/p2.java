package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p2 implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuPanelFragment a;

    public p2(AISkuPanelFragment aISkuPanelFragment) {
        this.a = aISkuPanelFragment;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258373326")) {
            iSurgeon.surgeon$dispatch("258373326", new Object[]{this});
            return;
        }
        AISkuPanelFragment aISkuPanelFragment = this.a;
        IAncItemModel iAncItemModel = aISkuPanelFragment.C;
        if (iAncItemModel != null) {
            ANCContainerView aNCContainerView = aISkuPanelFragment.g;
            if (aNCContainerView == null) {
                kotlin.jvm.internal.i.o("floorContainer");
                throw null;
            }
            RecyclerView.ViewHolder viewHolderByModel = aNCContainerView.getViewHolderByModel(iAncItemModel);
            View view = viewHolderByModel != null ? viewHolderByModel.itemView : null;
            aISkuPanelFragment.F = view;
            if (view == null || aISkuPanelFragment.G != null) {
                return;
            }
            SwipeRefreshLayout swipeRefreshLayout = aISkuPanelFragment.g;
            if (swipeRefreshLayout == null) {
                kotlin.jvm.internal.i.o("floorContainer");
                throw null;
            }
            ViewTreeObserver viewTreeObserver = swipeRefreshLayout.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            boolean z = iAncItemModel instanceof com.aliexpress.android.moduleaisku.viewmodel.h2;
            com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var = z ? (com.aliexpress.android.moduleaisku.viewmodel.h2) iAncItemModel : null;
            boolean zX0 = h2Var != null ? h2Var.X0() : false;
            com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var2 = z ? (com.aliexpress.android.moduleaisku.viewmodel.h2) iAncItemModel : null;
            boolean zS0 = h2Var2 != null ? h2Var2.S0() : false;
            View view2 = aISkuPanelFragment.F;
            kotlin.jvm.internal.i.c(view2);
            aISkuPanelFragment.G = new com.aliexpress.android.moduleaisku.ui.view.j(view2, zX0, zS0);
            if (zS0) {
                View view3 = aISkuPanelFragment.h;
                if (view3 != null) {
                    view3.setBackground(null);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("ivCloseIcon");
                    throw null;
                }
            }
            View view4 = aISkuPanelFragment.h;
            if (view4 != null) {
                view4.setBackground(ContextCompat.c.b(view4.getContext(), 2131230956));
            } else {
                kotlin.jvm.internal.i.o("ivCloseIcon");
                throw null;
            }
        }
    }
}
