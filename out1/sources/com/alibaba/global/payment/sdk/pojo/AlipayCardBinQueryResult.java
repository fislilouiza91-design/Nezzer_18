package com.alibaba.global.payment.sdk.pojo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.payment.ui.pojo.ExchangeTokenInfoV2;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AlipayCardBinQueryResult implements Serializable {

    @JSONField(name = "response")
    public ResponsePart response;

    public static class BodyPart implements Serializable {

        @JSONField(name = "binBlockStatus")
        public boolean binBlockStatus;

        @JSONField(name = "cardBin")
        public String cardBin;

        @JSONField(name = "cardBrand")
        public String cardBrand;

        @JSONField(name = "cardClass")
        public String cardClass;

        @JSONField(name = "cardIssuer")
        public String cardIssuer;

        @JSONField(name = "cardIssuerCode")
        public String cardIssuerCode;

        @JSONField(name = "continent")
        public String continent;

        @JSONField(name = "country")
        public String country;

        @JSONField(name = "countryCode")
        public String countryCode;
        public String enc;

        @JSONField(name = "localCardBrand")
        public String localCardBrand;

        @JSONField(name = "recommendCardBrand")
        public String recommendCardBrand;

        @JSONField(name = "resultInfo")
        public AliPayResultInfo resultInfo;
        public JSONArray supportCardFundings;
    }

    public static class HeadPart implements Serializable {

        @JSONField(name = ExchangeTokenInfoV2.REQUIRED_KEY_CLIENT_ID)
        public String clientId;

        @JSONField(name = "function")
        public String function;

        @JSONField(name = "reqMsgId")
        public String reqMsgId;

        @JSONField(name = "respTime")
        public String respTime;

        @JSONField(name = "version")
        public String version;
    }

    public static class ResponsePart implements Serializable {

        @JSONField(name = "body")
        public BodyPart body;

        @JSONField(name = "head")
        public HeadPart head;
    }
}
