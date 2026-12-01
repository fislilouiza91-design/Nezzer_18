package com.aliexpress.android.aeaicart.ui.floor;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage;
import com.aliexpress.android.aeaicart.ui.recommend.repo.AddOnPageSource;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AddOnRecommendComponent extends CartBaseComponent<com.aliexpress.android.aeaicart.viewmodel.floor.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public View a;

    @Nullable
    public AddOnRecommendListPage b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/AddOnRecommendComponent$AddOnRecommendVH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/a;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class AddOnRecommendVH extends CartBaseComponent.CartBaseViewHolder<com.aliexpress.android.aeaicart.viewmodel.floor.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AddOnRecommendVH(View view) {
            super(view);
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final boolean W() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "566019572")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("566019572", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.aeaicart.viewmodel.floor.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "256799464")) {
                iSurgeon.surgeon$dispatch("256799464", new Object[]{this, aVar});
                return;
            }
            super.onBind(aVar);
            AddOnRecommendComponent addOnRecommendComponent = AddOnRecommendComponent.this;
            if (addOnRecommendComponent.b == null && addOnRecommendComponent.getAheEngine() != null) {
                View view = ((RecyclerView.ViewHolder) this).itemView;
                kotlin.jvm.internal.i.e(view, "itemView");
                x0 aheEngine = addOnRecommendComponent.getAheEngine();
                kotlin.jvm.internal.i.c(aheEngine);
                addOnRecommendComponent.b = new AddOnRecommendListPage(view, aheEngine, new AddOnPageSource(), aVar != null ? aVar.c1() : null);
            }
            if (aVar == null || !aVar.d1()) {
                AddOnRecommendListPage addOnRecommendListPage = addOnRecommendComponent.b;
                if (addOnRecommendListPage != null) {
                    addOnRecommendListPage.k(aVar);
                    return;
                }
                return;
            }
            aVar.e1();
            AddOnRecommendListPage addOnRecommendListPage2 = addOnRecommendComponent.b;
            if (addOnRecommendListPage2 != null) {
                addOnRecommendListPage2.l(aVar);
            }
        }

        @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            AddOnRecommendListPage addOnRecommendListPage;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1996512682")) {
                iSurgeon.surgeon$dispatch("1996512682", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            super.onVisibleChanged(z);
            if (!z || (addOnRecommendListPage = AddOnRecommendComponent.this.b) == null) {
                return;
            }
            addOnRecommendListPage.i();
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919448838")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("919448838", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        View viewA = this.a;
        if (viewA != null) {
            ViewParent parent = viewA.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewA);
            }
        } else {
            viewA = ag0.i.a(viewGroup, 2131559434, viewGroup, false);
            this.a = viewA;
        }
        kotlin.jvm.internal.i.e(viewA, "view");
        return new AddOnRecommendVH(viewA);
    }

    @Nullable
    public final x0 getAheEngine() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1122222318")) {
            return (x0) iSurgeon.surgeon$dispatch("1122222318", new Object[]{this});
        }
        return null;
    }
}
