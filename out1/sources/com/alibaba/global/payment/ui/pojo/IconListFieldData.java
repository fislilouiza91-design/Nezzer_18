package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class IconListFieldData implements Serializable {
    private static final long serialVersionUID = -5484627512392709458L;

    @JSONField(name = "iconUrlList")
    public List<String> iconUrlList;

    @JSONField(name = "rowSize")
    public int rowSize;

    @JSONField(name = "title")
    public String title;
}
