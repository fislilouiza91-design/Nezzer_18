package com.aliexpress.module.myorder.pojo;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AwaitingAdditionalFeedbackOrder implements Serializable {
    public String buyerAccountId;
    public String childOrderId;
    public List<AwaitingFeedbackOSubOrder> evaluationsInParentOrder;
    public String parentOrderId;
    public String productName;
    public String productSmallPhotoUrl;
    public String sellerAccountId;
}
