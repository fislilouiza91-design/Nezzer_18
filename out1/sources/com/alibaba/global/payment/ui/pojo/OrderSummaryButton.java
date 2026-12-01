package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class OrderSummaryButton implements Serializable {
    private static final long serialVersionUID = 7726154938450600682L;
    public String bgColor;

    @JSONField(name = "customizedImg")
    public String customizedImg;

    @JSONField(name = "disable")
    public boolean disable;

    @JSONField(name = "style")
    public String style;

    @JSONField(name = "submit")
    public boolean submit;

    @JSONField(name = "text")
    public String text;
}
