package com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder;
import com.aliexpress.android.aesearch.common.floor.product.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/commonwaterfall/ui/CommonRecommendItemAHEFloorHolder;", "Lcom/aliexpress/android/aesearch/common/floor/product/ItemAHEFloorHolder;", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonRecommendItemAHEFloorHolder extends ItemAHEFloorHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder, com.aliexpress.anc.core.container.vh.ANCHolder
    /* JADX INFO: renamed from: g0 */
    public final void onBind(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1769663348")) {
            iSurgeon.surgeon$dispatch("1769663348", new Object[]{this, dVar});
            return;
        }
        for (int childCount = b0().getChildCount() - 1; -1 < childCount; childCount--) {
            Object tag = b0().getChildAt(childCount).getTag();
            if (i.a(tag, "jarvis_overlay") || i.a(tag, "addcart_overlay")) {
                b0().removeViewAt(childCount);
            }
        }
        super.onBind(dVar);
    }
}
