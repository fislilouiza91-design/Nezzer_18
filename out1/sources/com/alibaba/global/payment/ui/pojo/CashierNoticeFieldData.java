package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CashierNoticeFieldData implements Serializable {
    private static final long serialVersionUID = 8683048649000775442L;

    @JSONField(name = "bgColor")
    public String bgColor;

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "iconUrl")
    public String iconUrl;

    @JSONField(name = "textColor")
    public String textColor;
}
