package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuNPFlatStylePropertiesProvider$AISkuNPAncPropertiesViewHolder$onBind$1$4 extends AdaptedFunctionReference implements kv1.l<GalaxySKUPropertyValue, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuNPFlatStylePropertiesProvider$AISkuNPAncPropertiesViewHolder$onBind$1$4(Object obj) {
        super(1, obj, AISkuPanelViewModel.class, "clickSKUPropertyValue", "clickSKUPropertyValue(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GalaxySKUPropertyValue) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982516096")) {
            iSurgeon.surgeon$dispatch("1982516096", new Object[]{this, galaxySKUPropertyValue});
        } else {
            kotlin.jvm.internal.i.f(galaxySKUPropertyValue, "p0");
            ((AISkuPanelViewModel) ((AdaptedFunctionReference) this).receiver).y1(galaxySKUPropertyValue, "ChangeSku");
        }
    }
}
