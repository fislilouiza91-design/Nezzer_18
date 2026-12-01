package com.aliexpress.android.aeaicart.ui.floor;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class StickyGroupTitleComponent extends CartBaseComponent<com.aliexpress.android.aeaicart.viewmodel.floor.i> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/StickyGroupTitleComponent$VH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/i;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class VH extends CartBaseComponent.CartBaseViewHolder<com.aliexpress.android.aeaicart.viewmodel.floor.i> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public VH() {
            throw null;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final boolean W() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1201509502")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1201509502", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.aeaicart.viewmodel.floor.i iVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1860443623")) {
                iSurgeon.surgeon$dispatch("-1860443623", new Object[]{this, iVar});
                return;
            }
            ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = 1;
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709695520")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("1709695520", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        View view = new View(viewGroup.getContext());
        view.setBackgroundColor(0);
        return new VH(view);
    }
}
