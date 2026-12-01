package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Banner implements Serializable {
    private static final long serialVersionUID = 8277955651686253692L;

    @JSONField(name = "content")
    public List<Item> content;
}
