package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Promotion implements Serializable {
    private static final long serialVersionUID = -7595423589502815067L;

    @JSONField(name = "promotionBlocksList")
    public List<PromotionItem> itemList;

    @JSONField(name = "title")
    public String title;

    @JSONField(name = "titleIcon")
    public String titleIcon;
}
