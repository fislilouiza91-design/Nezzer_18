package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.ui.component.AISkuFoldableTextViewUS;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q2 implements ANCContainerView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuPanelFragment a;

    public q2(AISkuPanelFragment aISkuPanelFragment) {
        this.a = aISkuPanelFragment;
    }

    @Override // com.aliexpress.anc.core.container.ANCContainerView.c
    public final boolean a(float f, boolean z, boolean z2) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360588090")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1360588090", new Object[]{this, Float.valueOf(f), Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
        }
        AISkuPanelFragment aISkuPanelFragment = this.a;
        IAncItemModel iAncItemModel = aISkuPanelFragment.C;
        AISkuFoldableTextViewUS aISkuFoldableTextViewUS = null;
        com.aliexpress.android.moduleaisku.viewmodel.h2 h2Var = iAncItemModel instanceof com.aliexpress.android.moduleaisku.viewmodel.h2 ? (com.aliexpress.android.moduleaisku.viewmodel.h2) iAncItemModel : null;
        if (h2Var != null && h2Var.a1() && h2Var.Z0() && (!z || z2 || f <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT)) {
            IAncItemModel iAncItemModel2 = aISkuPanelFragment.D;
            if (iAncItemModel2 != null) {
                ANCContainerView aNCContainerView = aISkuPanelFragment.g;
                if (aNCContainerView == null) {
                    kotlin.jvm.internal.i.o("floorContainer");
                    throw null;
                }
                RecyclerView.ViewHolder viewHolderByModel = aNCContainerView.getViewHolderByModel(iAncItemModel2);
                if (viewHolderByModel != null && (view = viewHolderByModel.itemView) != null) {
                    aISkuFoldableTextViewUS = (AISkuFoldableTextViewUS) view.findViewById(2131368073);
                }
            }
            com.aliexpress.android.moduleaisku.ui.view.j jVar = aISkuPanelFragment.G;
            if (jVar != null) {
                return jVar.f(f <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? 0 : 1, aISkuFoldableTextViewUS);
            }
        }
        return false;
    }
}
