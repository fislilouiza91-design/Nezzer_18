package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DescriptionItem implements Serializable {
    private static final long serialVersionUID = 5566861864625410647L;

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "title")
    public String title;
}
