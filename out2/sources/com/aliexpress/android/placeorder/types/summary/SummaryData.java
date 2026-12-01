package com.aliexpress.android.placeorder.types.summary;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.placeorder.types.WithUtParams;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SummaryData implements Serializable {

    @Nullable
    public Content content;

    @Nullable
    public ErrorMsg errorMsg;

    @Nullable
    public Boolean expand;

    @Nullable
    public Boolean hideBottomLine;

    @Nullable
    public PromoCodeApplyRet promoCodeApplyRetVO;

    @Nullable
    public Title subTitle;

    @Nullable
    public String subType;

    @Nullable
    public Title title;

    @Nullable
    public String type;

    @Nullable
    public WithUtParams.UtParams utParams;

    public static class Button implements Serializable {

        @Nullable
        public String actionType;

        @Nullable
        public String icon;

        @Nullable
        public CssStyle style;

        @Nullable
        public String text;

        @Nullable
        public String title;
    }

    public static class Content implements Serializable {

        @Nullable
        public Button button;

        @Nullable
        public String content;

        @Nullable
        public String contentSuffix;

        @Nullable
        public String data;

        @Nullable
        public String dialogTitle;

        @Nullable
        public String preContentDesc;

        @Nullable
        public String schema;

        @Nullable
        public JSONObject selectedPromotionInfo;

        @Nullable
        public CssStyle style;
    }

    public static class ErrorMsg implements Serializable {

        @Nullable
        public String msgText;
    }

    public static class PromoCodeApplyRet implements Serializable {

        @Nullable
        public String promoTip;

        @Nullable
        public String usePromoCodeStatus;
    }

    public static class Title implements Serializable {

        @Nullable
        public String data;

        @Nullable
        public String icon;

        @Nullable
        public String schema;

        @Nullable
        public CssStyle style;

        @Nullable
        public String title;
        public boolean titlePrevious;
    }
}
