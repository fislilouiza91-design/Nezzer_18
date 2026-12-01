package com.braintreepayments.api;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface PayPalPaymentIntent {
    public static final String AUTHORIZE = "authorize";
    public static final String ORDER = "order";
    public static final String SALE = "sale";
}
