package com.aliexpress.android.aeaicart.types.summary;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ChosenCartLineItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean canDelete;

    @Nullable
    public String cartId;

    @Nullable
    public String lowStockTip;

    @Nullable
    public String quantityStr;

    @Nullable
    public String retailPriceStr;

    @Nullable
    @JSONField(alternateNames = {"skuImage", "skuImageUrl"})
    public String skuImage;

    @Nullable
    @JSONField(name = "skuImageUrl")
    public String skuImageUrl;

    @Nullable
    public String getSkuImageMix() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53255726")) {
            return (String) iSurgeon.surgeon$dispatch("53255726", new Object[]{this});
        }
        String str = this.skuImage;
        return (str == null || str.isEmpty()) ? this.skuImageUrl : this.skuImage;
    }
}
