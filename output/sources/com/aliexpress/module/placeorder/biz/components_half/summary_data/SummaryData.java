package com.aliexpress.module.placeorder.biz.components_half.summary_data;

import androidx.annotation.Nullable;
import com.aliexpress.module.placeorder.biz.components.summary_checkout.data.SummaryItem;
import com.aliexpress.module.placeorder.engine.data.WithUtParams;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SummaryData extends WithUtParams implements Serializable {

    @Nullable
    public List<SummaryLineItem> summaryLines;

    @Nullable
    public String title;

    public static class EdgeInset implements Serializable {

        @Nullable
        public Float bottom;

        @Nullable
        public Float top;
    }

    public static class FoldItems implements Serializable {

        @Nullable
        public List<SummaryLineItem> lines;

        @Nullable
        public PromoCode promoCodeDTO;
    }

    public static class PromoCode implements Serializable {

        @Nullable
        public String applyText;

        @Nullable
        public String couponCode;

        @Nullable
        public String inputPlaceholder;

        @Nullable
        public String resultTip;

        @Nullable
        public String tip;

        @Nullable
        public String usePromoCodeStatus;
    }

    public static class SummaryLineItem extends SummaryItem {

        @Nullable
        public EdgeInset edgeInset;

        @Nullable
        public FoldItems foldItems;
    }
}
