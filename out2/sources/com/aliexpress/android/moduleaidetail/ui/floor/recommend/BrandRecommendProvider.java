package com.aliexpress.android.moduleaidetail.ui.floor.recommend;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.component.searchframework.rcmd.detail.DetailStoreRcmdManager;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BrandRecommendProvider extends a<z60.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c70.a a;

    @Nullable
    public final j50.a b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/recommend/BrandRecommendProvider$BrandRecommendHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lz60/a;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BrandRecommendHolder extends AIDetailBaseHolder<z60.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final FrameLayout e;

        @NotNull
        public final c70.a f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BrandRecommendHolder(@NotNull FrameLayout frameLayout, @NotNull c70.a aVar, @Nullable j50.a aVar2) {
            super(frameLayout, aVar2);
            i.f(aVar, "storeRcmdHelper");
            this.e = frameLayout;
            this.f = aVar;
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            FrameLayout frameLayout;
            View viewF;
            z60.a aVar2 = (z60.a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-244423912")) {
                iSurgeon.surgeon$dispatch("-244423912", new Object[]{this, aVar2});
                return;
            }
            DetailStoreRcmdManager detailStoreRcmdManagerA = this.f.a(null);
            if (detailStoreRcmdManagerA == null || (viewF = detailStoreRcmdManagerA.f((frameLayout = this.e))) == null) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1675189530")) {
                iSurgeon2.surgeon$dispatch("1675189530", new Object[]{this, viewF});
            } else if (viewF.getParent() != frameLayout) {
                ViewParent parent = viewF.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(viewF);
                }
                frameLayout.removeAllViews();
                frameLayout.addView(viewF, new ViewGroup.LayoutParams(-1, -2));
            }
            if (aVar2 != null && aVar2.O0()) {
                aVar2.S0(false);
                detailStoreRcmdManagerA.h();
            }
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder, com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            DetailStoreRcmdManager detailStoreRcmdManagerA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1561869283")) {
                iSurgeon.surgeon$dispatch("-1561869283", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            super.onVisibleChanged(z);
            if (this.e.getChildCount() == 0 || (detailStoreRcmdManagerA = this.f.a(null)) == null) {
                return;
            }
            if (z) {
                detailStoreRcmdManagerA.onMiddleRcmdDisplayPosChanged(getVisibleRect().top, getVisibleRect().bottom);
            } else {
                detailStoreRcmdManagerA.onMiddleRcmdDisplayPosChanged(0, 0);
            }
        }
    }

    public BrandRecommendProvider(@NotNull c70.a aVar, @Nullable j50.a aVar2) {
        i.f(aVar, "storeRcmdHelper");
        this.a = aVar;
        this.b = aVar2;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<z60.a> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189749628")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("189749628", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new BrandRecommendHolder(frameLayout, this.a, this.b);
    }
}
