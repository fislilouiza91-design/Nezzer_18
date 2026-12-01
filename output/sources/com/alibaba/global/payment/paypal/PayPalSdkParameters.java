package com.alibaba.global.payment.paypal;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PayPalSdkParameters implements Serializable {

    @Nullable
    @JSONField(name = "authorizationToken")
    public String authorizationToken;

    @Nullable
    @JSONField(name = "description")
    public String description;

    @Nullable
    @JSONField(name = "transactionInfo")
    public TransactionInfo transactionInfo;

    public static class TransactionInfo implements Serializable {

        @Nullable
        @JSONField(name = CommonConstant.KEY_COUNTRY_CODE)
        public String countryCode;

        @Nullable
        @JSONField(name = "currencyCode")
        public String currencyCode;

        @Nullable
        @JSONField(name = "totalPrice")
        public String totalPrice;
    }
}
