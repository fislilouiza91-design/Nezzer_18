package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.aliexpress.framework.base.AEBasicActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RecommendFloorComponent extends CartBaseComponent<com.aliexpress.android.aeaicart.viewmodel.floor.f> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e a = kotlin.f.b(new kv1.a<CommonRecommendService>() { // from class: com.aliexpress.android.aeaicart.ui.floor.RecommendFloorComponent$recommendModule$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final CommonRecommendService m113invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1756571380") ? (CommonRecommendService) iSurgeon.surgeon$dispatch("1756571380", new Object[]{this}) : new CommonRecommendService();
        }
    });

    @Nullable
    public ANCContainerView b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/RecommendFloorComponent$RecommendVH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/f;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class RecommendVH extends CartBaseComponent.CartBaseViewHolder<com.aliexpress.android.aeaicart.viewmodel.floor.f> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final com.alibaba.aliexpress.android.search.recommend.service.b b;
        public boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendVH(@NotNull View view, @NotNull com.alibaba.aliexpress.android.search.recommend.service.b bVar) {
            super(view);
            kotlin.jvm.internal.i.f(bVar, "recommendModule");
            this.b = bVar;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final void U(@Nullable String str, @Nullable View view, @Nullable String str2, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "64387620")) {
                iSurgeon.surgeon$dispatch("64387620", new Object[]{this, str, view, null, Boolean.valueOf(z)});
            } else if (view != null) {
                view.setBackgroundColor(Color.parseColor("#F5F5F5"));
            }
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final boolean W() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-852311734")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-852311734", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.aeaicart.viewmodel.floor.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2109011094")) {
                iSurgeon.surgeon$dispatch("2109011094", new Object[]{this, fVar});
                return;
            }
            super.onBind(fVar);
            ((RecyclerView.ViewHolder) this).itemView.setBackgroundColor(-1);
            if (fVar == null || fVar.c1()) {
                return;
            }
            if (fVar.b1()) {
                this.c = false;
            }
            String strD1 = fVar.d1();
            com.alibaba.aliexpress.android.search.recommend.service.b bVar = this.b;
            bVar.q("recommendInfo", strD1);
            if (!this.c) {
                bVar.b(!fVar.b1());
            }
            this.c = true;
        }

        @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1857472896")) {
                iSurgeon.surgeon$dispatch("-1857472896", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            com.alibaba.aliexpress.android.search.recommend.service.b bVar = this.b;
            if (z) {
                bVar.onDisplayPosChanged(getVisibleRect().top, getVisibleRect().bottom);
            } else {
                bVar.onDisplayPosChanged(0, 0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View, com.aliexpress.anc.core.container.ANCContainerView] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View, com.aliexpress.anc.core.container.ANCContainerView] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "924405010")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("924405010", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        ?? S = this.b;
        kotlin.e eVar = this.a;
        ?? r5 = 0;
        if (S != 0) {
            ViewParent parent = S.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            }
            if (r5 != 0) {
                r5 = viewGroup2;
                r5.removeView(S);
            }
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            com.alibaba.aliexpress.android.search.recommend.service.b bVar = InstrumentAPI.support(iSurgeon2, "1949257524") ? (com.alibaba.aliexpress.android.search.recommend.service.b) iSurgeon2.surgeon$dispatch("1949257524", new Object[]{this}) : (com.alibaba.aliexpress.android.search.recommend.service.b) eVar.getValue();
            Context context = viewGroup.getContext();
            S = bVar.s(context instanceof AEBasicActivity ? (AEBasicActivity) context : null, "appShoppingCartRecommend");
            if (S != 0) {
                this.b = S;
                S.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            } else {
                S = new FrameLayout(viewGroup.getContext());
            }
        }
        r5 = viewGroup2;
        ISurgeon iSurgeon3 = $surgeonFlag;
        return new RecommendVH(S, InstrumentAPI.support(iSurgeon3, "1949257524") ? (com.alibaba.aliexpress.android.search.recommend.service.b) iSurgeon3.surgeon$dispatch("1949257524", new Object[]{this}) : (com.alibaba.aliexpress.android.search.recommend.service.b) eVar.getValue());
    }
}
