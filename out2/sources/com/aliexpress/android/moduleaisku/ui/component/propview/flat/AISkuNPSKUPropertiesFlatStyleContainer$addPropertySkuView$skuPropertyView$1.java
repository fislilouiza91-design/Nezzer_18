package com.aliexpress.android.moduleaisku.ui.component.propview.flat;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuNPSKUPropertiesFlatStyleContainer$addPropertySkuView$skuPropertyView$1 extends FunctionReferenceImpl implements l<GalaxySKUPropertyValue, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuNPSKUPropertiesFlatStyleContainer$addPropertySkuView$skuPropertyView$1(Object obj) {
        super(1, obj, AISkuNPSKUPropertiesFlatStyleContainer.class, "onSelectItem", "onSelectItem(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GalaxySKUPropertyValue) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110210299")) {
            iSurgeon.surgeon$dispatch("2110210299", new Object[]{this, galaxySKUPropertyValue});
        } else {
            i.f(galaxySKUPropertyValue, "p0");
            AISkuNPSKUPropertiesFlatStyleContainer.access$onSelectItem((AISkuNPSKUPropertiesFlatStyleContainer) ((CallableReference) this).receiver, galaxySKUPropertyValue);
        }
    }
}
