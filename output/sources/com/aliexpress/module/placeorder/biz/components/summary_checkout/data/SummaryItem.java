package com.aliexpress.module.placeorder.biz.components.summary_checkout.data;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.placeorder.biz.pojo.CssStyle;
import com.aliexpress.module.placeorder.engine.data.WithUtParams;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SummaryItem extends WithUtParams implements Serializable {

    @Nullable
    public Content content;

    @Nullable
    public ErrorMsg errorMsg;
    public boolean hideBottomLine = false;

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

    public static class Button implements Serializable {

        @Nullable
        public String actionType;

        @Nullable
        public String icon;

        @Nullable
        public CssStyle style;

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

    public static class DialogData implements Serializable {

        @Nullable
        public String desc;

        @Nullable
        public DialogData subDesc;

        @Nullable
        public String title;
    }

    public static class DialogSubData implements Serializable {

        @Nullable
        public String checkDesc;

        @Nullable
        public String checked;

        @Nullable
        public String warning;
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
