package com.alibaba.global.payment.ui.pojo;

import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DescriptionFieldData implements Serializable {
    private static final long serialVersionUID = 3343043201082286869L;

    @JSONField(name = Constants.DefType.DEF_TYPE_COLOR)
    public String color;

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "type")
    public String state;
}
