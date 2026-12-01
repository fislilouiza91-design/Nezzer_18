package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CreditInfo implements Serializable {
    private static final long serialVersionUID = -7734411282686330935L;

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "downloadIcon")
    public String downloadIcon;

    @JSONField(name = "iconUrl")
    public String iconUrl;
}
