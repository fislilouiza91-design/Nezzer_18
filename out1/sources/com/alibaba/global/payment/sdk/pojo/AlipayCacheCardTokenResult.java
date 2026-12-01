package com.alibaba.global.payment.sdk.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.payment.ui.pojo.ExchangeTokenInfoV2;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AlipayCacheCardTokenResult implements Serializable {

    @JSONField(name = "response")
    public ResponsePart response;

    public static class BodyPart implements Serializable {

        @JSONField(name = "expiryTime")
        public String expiryTime;

        @JSONField(name = "resultInfo")
        public AliPayResultInfo resultInfo;

        @JSONField(name = "temporaryCardToken")
        public String temporaryCardToken;
    }

    public static class HeadPart implements Serializable {

        @JSONField(name = ExchangeTokenInfoV2.REQUIRED_KEY_CLIENT_ID)
        public String clientId;

        @JSONField(name = "function")
        public String function;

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
