package com.aliexpress.module.message.api.pojo;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Keep
public class ProductCardModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String actionCode;

    @Nullable
    public String actionUrl;

    @Nullable
    public String bulkBuyInfo;

    @Nullable
    public String buttonName;

    @Nullable
    public String head;

    @Nullable
    public String imageUrl;

    @Nullable
    public String itemId;

    @Nullable
    public String promotionPrice;

    @Nullable
    public String skuId;

    @Nullable
    public String title;

    @Nullable
    public Vehicle vehicleInfo;

    public boolean isValidModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117656789")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2117656789", new Object[]{this})).booleanValue();
        }
        return (TextUtils.isEmpty(this.title) || TextUtils.isEmpty(this.actionUrl) || TextUtils.isEmpty(this.buttonName) || TextUtils.isEmpty(this.actionCode)) ? false : true;
    }
}
