package com.aliexpress.android.placeorder.types.productitem;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.WithUtParams;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Product implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject actionItemInfo;

    @Nullable
    public BadgeTagContainer badgeTagContainer;

    @Nullable
    public String bgColor;

    @Nullable
    @JSONField(alternateNames = {"bottomRightIcon"}, name = "bottomRightIconUrl")
    public String bottomRightIconUrl;

    @Nullable
    public String cartId;

    @Nullable
    public TagContainer expressTextTags;
    public boolean hidden;

    @Nullable
    public TagContainer iconTagContainer;

    @Nullable
    @JSONField(alternateNames = {"imageUrl"}, name = "img")
    public String img;

    @Nullable
    public String invalidRichText;

    @Nullable
    public String invalidText;

    @Nullable
    public String itemId;

    @Nullable
    @JSONField(alternateNames = {"itemDetailUrl"}, name = "itemUrl")
    public String itemUrl;

    @Nullable
    public String overlayText;

    @Nullable
    public ProductPriceContainer prices;

    @Nullable
    @JSONField(alternateNames = {"itemType"}, name = "productType")
    public String productType;

    @Nullable
    public Quantity quantity;
    public boolean restriction;

    @Nullable
    public String sellerId;

    @Nullable
    public String semiTitle;

    @Nullable
    public Sku sku;

    @Nullable
    public String skuId;

    @Nullable
    public String status;

    @Nullable
    public TagContainer textTagContainer;

    @Nullable
    public String title;

    @Nullable
    public WithUtParams.UtParams utParams;
    public boolean valid;

    public boolean isGift() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "866391321") ? ((Boolean) iSurgeon.surgeon$dispatch("866391321", new Object[]{this})).booleanValue() : "gift".equals(this.productType);
    }
}
