package com.aliexpress.android.placeorder.types.payment;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PaymentFloorData implements Serializable {

    @Nullable
    public String hasDefaultPaymentMethod;

    @Nullable
    public String paymentInfo;

    @Nullable
    public PaymentUtParams utParams;
}
