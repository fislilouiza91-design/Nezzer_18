package com.aliexpress.android.aesearch.category.module.content.floor.ahe;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ax.b;
import ax.d;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategoryCommonAHEViewDelegate extends a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final x0 b;

    @Nullable
    public final yw.a c;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/floor/ahe/CategoryCommonAHEViewDelegate$CategoryCommonAHEViewHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lax/d;", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class CategoryCommonAHEViewHolder extends ANCHolder<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final FrameLayout a;
        public boolean b;

        public CategoryCommonAHEViewHolder(FrameLayout frameLayout) {
            super(frameLayout);
            this.a = frameLayout;
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
        public final boolean isStaggered() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-601786596") ? ((Boolean) iSurgeon.surgeon$dispatch("-601786596", new Object[]{this})).booleanValue() : this.b;
        }

        @Override // com.aliexpress.anc.core.container.vh.ANCHolder
        public final void onBind(dt.a aVar) {
            b bVarT0;
            d dVar = (d) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1470562396")) {
                iSurgeon.surgeon$dispatch("-1470562396", new Object[]{this, dVar});
                return;
            }
            if (dVar == null || (bVarT0 = dVar.T0()) == null) {
                return;
            }
            FrameLayout frameLayout = this.a;
            frameLayout.removeAllViews();
            if (bVarT0.b() != null) {
                CategoryCommonAHEViewDelegate categoryCommonAHEViewDelegate = CategoryCommonAHEViewDelegate.this;
                new ax.a(frameLayout, categoryCommonAHEViewDelegate.b, categoryCommonAHEViewDelegate.c).c(bVarT0.a(), bVarT0.b(), categoryCommonAHEViewDelegate.a);
            }
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
        public final void setStaggered(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1235598446")) {
                iSurgeon.surgeon$dispatch("1235598446", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.b = z;
            }
        }
    }

    public CategoryCommonAHEViewDelegate(@NotNull Context context, @Nullable x0 x0Var, @Nullable yw.a aVar) {
        this.a = context;
        this.b = x0Var;
        this.c = aVar;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<d> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985515125")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("1985515125", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new CategoryCommonAHEViewHolder(frameLayout);
    }
}
