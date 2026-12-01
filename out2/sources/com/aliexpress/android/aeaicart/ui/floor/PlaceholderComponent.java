package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PlaceholderComponent extends CartBaseComponent<com.aliexpress.android.aeaicart.viewmodel.floor.e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/PlaceholderComponent$VH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/e;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class VH extends CartBaseComponent.CartBaseViewHolder<com.aliexpress.android.aeaicart.viewmodel.floor.e> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        /* JADX INFO: renamed from: V */
        public final void onBind(com.aliexpress.android.aeaicart.viewmodel.a aVar) {
            com.aliexpress.android.aeaicart.viewmodel.floor.e eVar = (com.aliexpress.android.aeaicart.viewmodel.floor.e) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1772142891")) {
                iSurgeon.surgeon$dispatch("-1772142891", new Object[]{this, eVar});
            }
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final boolean W() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1935630015")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1935630015", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        public final void onBind(dt.a aVar) {
            com.aliexpress.android.aeaicart.viewmodel.floor.e eVar = (com.aliexpress.android.aeaicart.viewmodel.floor.e) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1772142891")) {
                iSurgeon.surgeon$dispatch("-1772142891", new Object[]{this, eVar});
            }
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1095385727")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("1095385727", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, com.aliexpress.service.utils.a.a(context, 120.0f)));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        dh0.f.j(imageView);
        imageView.setImageResource(dh0.f.d() ? 2131231507 : 2131231506);
        return new VH(imageView);
    }
}
