package com.aliexpress.android.placeorder.types.half;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SemiSummaryData implements Serializable {

    @Nullable
    public List<SummaryLine> summaryLines;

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
        public List<SummaryLine> lines;

        @Nullable
        public PromoCodeDTO promoCodeDTO;
    }

    public static class LineBlock implements Serializable {

        @Nullable
        public String content;

        @Nullable
        public String data;

        @Nullable
        public String icon;

        @Nullable
        public String schema;

        @Nullable
        public JSONObject selectedPromotionInfo;

        @Nullable
        public SummaryStyle style;

        @Nullable
        public String title;

        @Nullable
        public Boolean titlePrevious;
    }

    public static class MoneyAmount implements Serializable {

        @Nullable
        public Long cent;

        @Nullable
        public String currencyCode;
    }

    public static class PromoCodeApplyRetVO implements Serializable {

        @Nullable
        public String promoTip;

        @Nullable
        public String usePromoCodeStatus;
    }

    public static class PromoCodeDTO implements Serializable {

        @Nullable
        public String applyText;

        @Nullable
        public String couponCode;

        @Nullable
        public String currentInputTxt;

        @Nullable
        public String inputPlaceholder;

        @Nullable
        public String resultTip;

        @Nullable
        public String tip;

        @Nullable
        public String usePromoCodeStatus;
    }

    public static class SummaryLine implements Serializable {

        @Nullable
        public MoneyAmount amount;

        @Nullable
        public Boolean calcFromUmp;

        @Nullable
        public LineBlock content;

        @Nullable
        public EdgeInset edgeInset;

        @Nullable
        public FoldItems foldItems;

        @Nullable
        public Boolean hideBottomLine;

        @Nullable
        public PromoCodeApplyRetVO promoCodeApplyRetVO;

        @Nullable
        public Boolean showRightArrow;

        @Nullable
        public LineBlock subTitle;

        @Nullable
        public String subType;

        @Nullable
        public MoneyAmount summaryLineAmount;

        @Nullable
        public LineBlock title;

        @Nullable
        public String type;

        @Nullable
        public SummaryUtParams utParams;
    }

    public static class SummaryStyle implements Serializable {

        @Nullable
        public Boolean bold;

        @Nullable
        public String color;

        @Nullable
        public Integer fontSize;

        @Nullable
        public Integer fontWeight;

        @Nullable
        public Boolean strikethrough;

        @Nullable
        public Boolean useRichText;
    }

    public static class SummaryUtParams implements Serializable {

        @Nullable
        public Map<String, String> args;

        @Nullable
        public String clickName;
    }
}
