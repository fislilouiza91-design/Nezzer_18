package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PromotionItem implements Serializable {
    private static final long serialVersionUID = -2423905309732789710L;

    @JSONField(name = "action")
    public String action;

    @JSONField(name = "backgroundPictureUrl")
    public String backgroundPictureUrl;

    @JSONField(name = "denomination")
    public String denomination;

    @JSONField(name = "promotionType")
    public String promotionType;

    @JSONField(name = "termOfValidity")
    public String termOfValidity;

    @JSONField(name = "threshold")
    public String threshold;
}
