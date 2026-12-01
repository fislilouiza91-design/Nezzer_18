package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PayResultDescriptionFieldData implements Serializable {
    private static final long serialVersionUID = 7980010676909459636L;

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "title")
    public String title;
}
