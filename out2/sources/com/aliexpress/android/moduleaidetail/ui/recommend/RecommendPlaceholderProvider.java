package com.aliexpress.android.moduleaidetail.ui.recommend;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RecommendPlaceholderProvider extends a<n60.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailViewModel a;

    @Nullable
    public final j50.a b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/recommend/RecommendPlaceholderProvider$RecommendPlaceholderHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Ln60/a;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class RecommendPlaceholderHolder extends AIDetailBaseHolder<n60.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AIProductDetailViewModel e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendPlaceholderHolder(@NotNull View view, @NotNull AIProductDetailViewModel aIProductDetailViewModel, @Nullable j50.a aVar) {
            super(view, aVar);
            i.f(aIProductDetailViewModel, "detailViewModel");
            this.e = aIProductDetailViewModel;
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            n60.a aVar2 = (n60.a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "82635038")) {
                iSurgeon.surgeon$dispatch("82635038", new Object[]{this, aVar2});
            } else {
                if (aVar2 == null) {
                    return;
                }
                this.e.B3(aVar2.T0(), aVar2.U0());
            }
        }
    }

    public RecommendPlaceholderProvider(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @Nullable j50.a aVar) {
        i.f(aIProductDetailViewModel, "detailViewModel");
        this.a = aIProductDetailViewModel;
        this.b = aVar;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<n60.a> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1678561668")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1678561668", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        View view = new View(viewGroup.getContext());
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, 0));
        return new RecommendPlaceholderHolder(view, this.a, this.b);
    }
}
