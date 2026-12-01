package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class OrderSummaryItem implements Serializable {
    private static final long serialVersionUID = -361279551379558565L;

    @JSONField(name = "itemType")
    public String itemType;

    @JSONField(name = "title")
    public String title;

    @JSONField(name = "titleIcon")
    public String titleIcon;

    @JSONField(name = "value")
    public String value;
}
