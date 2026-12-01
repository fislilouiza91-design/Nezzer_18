package com.aliexpress.module.cart.biz.components.cart_summary.data;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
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

    @JSONField(alternateNames = {"skuImage", "skuImageUrl"})
    @Nullable
    public String skuImage;

    @JSONField(name = "skuImageUrl")
    @Nullable
    public String skuImageUrl;

    @Nullable
    public String getSkuImageMix() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320118492")) {
            return (String) iSurgeon.surgeon$dispatch("320118492", new Object[]{this});
        }
        return !TextUtils.isEmpty(this.skuImage) ? this.skuImage : this.skuImageUrl;
    }
}
