package com.aliexpress.module.new_leave_feedback.data;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FeedbackOrderItem implements Serializable {
    public String orderId;
    public String parentOrderId;
    public String sellerAliId;
    public List<ViewData> subOrderList;
}
