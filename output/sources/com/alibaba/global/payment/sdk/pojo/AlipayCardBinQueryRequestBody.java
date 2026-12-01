package com.alibaba.global.payment.sdk.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AlipayCardBinQueryRequestBody implements Serializable {

    @JSONField(name = ProtocolConst.KEY_REQUEST)
    public RequestPart request;

    @JSONField(name = ProtocolConst.KEY_SIGNATURE)
    public String signature = "testing_signature";

    public static class HeadPart implements Serializable {

        @JSONField(name = "clientId")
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
