package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class LoadingFooterComponent extends CartBaseComponent<com.aliexpress.android.aeaicart.viewmodel.floor.d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/LoadingFooterComponent$VH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/d;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class VH extends CartBaseComponent.CartBaseViewHolder<com.aliexpress.android.aeaicart.viewmodel.floor.d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CircularProgressIndicator b;

        public VH(@NotNull FrameLayout frameLayout, @NotNull CircularProgressIndicator circularProgressIndicator) {
            super(frameLayout);
            this.b = circularProgressIndicator;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        /* JADX INFO: renamed from: V */
        public final void onBind(com.aliexpress.android.aeaicart.viewmodel.a aVar) {
            com.aliexpress.android.aeaicart.viewmodel.floor.d dVar = (com.aliexpress.android.aeaicart.viewmodel.floor.d) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-627356240")) {
                iSurgeon.surgeon$dispatch("-627356240", new Object[]{this, dVar});
            } else {
                this.b.setVisibility(0);
            }
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final boolean W() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "645310275")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("645310275", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        public final void onBind(dt.a aVar) {
            com.aliexpress.android.aeaicart.viewmodel.floor.d dVar = (com.aliexpress.android.aeaicart.viewmodel.floor.d) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-627356240")) {
                iSurgeon.surgeon$dispatch("-627356240", new Object[]{this, dVar});
            } else {
                this.b.setVisibility(0);
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401531269")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("-1401531269", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        int iA = com.aliexpress.service.utils.a.a(context, 16.0f);
        int iA2 = com.aliexpress.service.utils.a.a(context, 18.0f);
        int iA3 = com.aliexpress.service.utils.a.a(context, 22.0f);
        int iA4 = com.aliexpress.service.utils.a.a(context, 2.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        frameLayout.setPadding(0, iA, 0, iA);
        View circularProgressIndicator = new CircularProgressIndicator(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA2, iA2);
        layoutParams.gravity = 17;
        circularProgressIndicator.setLayoutParams(layoutParams);
        circularProgressIndicator.setIndeterminate(true);
        circularProgressIndicator.setIndicatorSize(iA3);
        circularProgressIndicator.setTrackThickness(iA4);
        frameLayout.addView(circularProgressIndicator);
        return new VH(frameLayout, circularProgressIndicator);
    }
}
