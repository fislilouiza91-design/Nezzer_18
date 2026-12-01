package com.alibaba.global.payment.sdk.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.payment.ui.pojo.ExchangeTokenInfoV2;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AlipayCardBinQueryRequestBody implements Serializable {

    @JSONField(name = "request")
    public RequestPart request;

    @JSONField(name = "signature")
    public String signature = "testing_signature";

    public static class HeadPart implements Serializable {

        @JSONField(name = ExchangeTokenInfoV2.REQUIRED_KEY_CLIENT_ID)
        public String clientId;

        @JSONField(name = "function")
        public String function;

        @JSONField(name = "reqMsgId")
        public String reqMsgId;

        @JSONField(name = "reqTime")
        public String reqTime;

        @JSONField(name = "reverse")
        public String reverse;

        @JSONField(name = "version")
        public String version;
    }

    public static class RequestPart implements Serializable {

        @JSONField(name = "body")
        public CreditCardUserInputData body;

        @JSONField(name = "head")
        public HeadPart head;
    }
}
