package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.module.product.service.pojo.FreightLayout;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Description implements Serializable {
    private static final long serialVersionUID = -3177503315653263832L;

    @JSONField(name = "content")
    public String content;

    @JSONField(deserialize = false, name = "content", serialize = false)
    public List<DescriptionItem> mItemList;

    @JSONField(name = FreightLayout.LayoutType.SUBTITLE)
    public String subtitle;

    @JSONField(name = "title")
    public String title;
}
