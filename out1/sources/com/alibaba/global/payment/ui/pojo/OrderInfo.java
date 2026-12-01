package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class OrderInfo implements Serializable {
    private static final long serialVersionUID = 7764332687768075184L;

    @JSONField(name = "approx")
    public OrderSummaryTotal approx;

    @JSONField(name = "summaries")
    public List<OrderSummaryItem> summaryList;

    @JSONField(name = "total")
    public OrderSummaryTotal total;
}
