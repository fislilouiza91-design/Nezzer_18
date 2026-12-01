package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class OrderSummaryTotal implements Serializable {
    private static final long serialVersionUID = 118133776667568985L;

    @JSONField(name = "title")
    public String title;

    @JSONField(name = "value")
    public String value;
}
