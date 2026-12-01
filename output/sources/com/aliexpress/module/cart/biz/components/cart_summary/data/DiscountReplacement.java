package com.aliexpress.module.cart.biz.components.cart_summary.data;

import com.alibaba.fastjson.JSONArray;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DiscountReplacement implements Serializable {

    @Nullable
    public String confirmButtonText;

    @Nullable
    public String content;
    public List<ContentLine> contentLines;

    @Nullable
    public String dialogKey;
    public int maxShowCount;

    @Nullable
    public String tip;

    @Nullable
    public String title;

    @Nullable
    public String uniqueKey;

    public static class ContentLine implements Serializable {

        @Nullable
        public String bgImg;

        @Nullable
        public String imgUrl;

        @Nullable
        public JSONArray priceViewList;

        @Nullable
        public String title;
    }
}
