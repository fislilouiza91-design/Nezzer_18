package com.aliexpress.module.cart.impl;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.module.cart.biz.components.beans.PromotionCard;
import com.aliexpress.module.cart.dynamic_island.data.IslandPopUp;
import com.aliexpress.module.cart.impl.data.CssStyle;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ChoiceBarBean implements Serializable {

    @Nullable
    public String addToCartText;

    @Nullable
    public String buttonColor;
    public boolean canCheckout;
    public boolean canPopUp;

    @Nullable
    public JSONObject cartImageVO;

    @Nullable
    public String cartLinesInfo;

    @Nullable
    public String cartTitle;

    @Nullable
    public String checkoutIllegalTip;

    @Nullable
    public String checkoutText;

    @Nullable
    public String couponInfo;

    @Nullable
    public String customType;

    @Nullable
    public String dialogVO;

    @Nullable
    public String emptyButtonColor;

    @Nullable
    public String emptyCartText;

    @Nullable
    public String expandedBarText;

    @Nullable
    public String foldedBarText;

    @Nullable
    public FreightCost freightCost;

    @Nullable
    public GoodsCost goodsCost;

    @Nullable
    @JSONField(name = "promotionCardVO")
    public PromotionChoiceCart promotionCardVO;
    public int skuCount;

    @Nullable
    public List<String> splitOrderItemsIds;

    @Nullable
    public String styleVersion;
    public int totalCount;

    public static class Amount implements Serializable {
        public int cent;

        @Nullable
        public String currencyCode;
    }

    public static class FreightCost implements Serializable {

        @Nullable
        public CssStyle cssStyle;

        @Nullable
        public String formattedAmount;
    }

    public static class GoodsCost implements Serializable {

        @Nullable
        public Amount amount;

        @Nullable
        public CssStyle cssStyle;

        @Nullable
        public String formattedAmount;
    }

    public static class PromotionChoiceCart extends PromotionCard {

        @org.jetbrains.annotations.Nullable
        public IslandPopUp progressBarAnimation;
    }
}
