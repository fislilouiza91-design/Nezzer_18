package com.aliexpress.module.global.payment.one_click.floor.summary_checkout.data;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SummaryItem implements Serializable {

    @Nullable
    public Content content;

    @Nullable
    public ErrorMsg errorMsg;

    @Nullable
    public PromoCodeApplyRet promoCodeApplyRetVO;

    @Nullable
    public Title subTitle;

    @Nullable
    public Title title;

    @Nullable
    public String type;

    public static class Content implements Serializable {

        @Nullable
        public String content;

        @Nullable
        public String data;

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
