package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuSkuPropertiesContainer$addPropertySkuView$skuPropertyView$1 extends FunctionReferenceImpl implements l<GalaxySKUPropertyValue, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuSkuPropertiesContainer$addPropertySkuView$skuPropertyView$1(Object obj) {
        super(1, obj, AISkuSkuPropertiesContainer.class, "onSelectItem", "onSelectItem(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GalaxySKUPropertyValue) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000777924")) {
            iSurgeon.surgeon$dispatch("-2000777924", new Object[]{this, galaxySKUPropertyValue});
        } else {
            kotlin.jvm.internal.i.f(galaxySKUPropertyValue, "p0");
            AISkuSkuPropertiesContainer.access$onSelectItem((AISkuSkuPropertiesContainer) ((CallableReference) this).receiver, galaxySKUPropertyValue);
        }
    }
}
