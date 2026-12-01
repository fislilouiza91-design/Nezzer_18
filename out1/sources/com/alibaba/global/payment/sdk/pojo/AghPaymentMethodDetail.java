package com.alibaba.global.payment.sdk.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AghPaymentMethodDetail implements Serializable {
    private static final long serialVersionUID = 907959026912354849L;
    public Card card;
    public String paymentMethodDetailType;

    public static class Card implements Serializable {
        private static final long serialVersionUID = 1178272369675855119L;
        public String brand;
        public String cardToken;
        public String extenalToken;
        public String extenalTokenIssuer;
    }
}
