package com.alibaba.global.payment.sdk.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AghBodyOutputModel implements Serializable {
    private static final long serialVersionUID = -5827801310587539606L;
    public String expiryTime;
    public AghPaymentMethodDetail paymentMethodDetail;
    public Result result;

    public static class Result implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final String SUCCESS = "SUCCESS";
        private static final long serialVersionUID = 7426708475777591280L;
        public String resultCode;

        @JSONField(name = "resultMsg")
        public String resultMsg;
        public String resultStatus;

        @JSONField(deserialize = false, serialize = false)
        public boolean isSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-169911572") ? ((Boolean) iSurgeon.surgeon$dispatch("-169911572", new Object[]{this})).booleanValue() : TextUtils.equals(SUCCESS, this.resultCode);
        }
    }
}
