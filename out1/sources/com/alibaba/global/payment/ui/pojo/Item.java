package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Item implements Serializable {
    private static final long serialVersionUID = 8738604927301554988L;

    @JSONField(name = "action")
    public String action;

    @JSONField(name = "imageUrl")
    public String imageUrl;
}
