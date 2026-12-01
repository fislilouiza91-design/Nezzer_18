package com.aliexpress.module.cart.engine.data.bean;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CartReducePriceItem implements Serializable {
    public static final String REDUCE_TYPE_RECOMMEND = "ITEM_RECOMMEND";
    public static final String REDUCE_TYPE_SHOP_COUPON = "SHOP_RED_PACKET";
    public static final String REDUCE_TYPE_SUBVENTION = "PRODUCT_SUBVENTION";

    @Nullable
    public String bgColor;

    @Nullable
    public String bgImg;

    @Nullable
    public String businessType;

    @Nullable
    public ButtonDTO button;

    @Nullable
    public JSONObject extendDTO;
    public boolean hasCollected;

    @Nullable
    public JSONObject popInfo;

    @Nullable
    public String recommendContent;

    @Nullable
    public String recommendImg;

    @Nullable
    public String subBizType;

    public static class ButtonDTO implements Serializable {
        public boolean showButton;

        @Nullable
        public String text;

        @Nullable
        public String transitionText;
    }
}
