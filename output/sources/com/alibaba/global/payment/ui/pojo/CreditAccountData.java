package com.alibaba.global.payment.ui.pojo;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.module.product.service.pojo.FreightLayout;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CreditAccountData implements Serializable {

    @Nullable
    @JSONField(name = "icon")
    public String icon;

    @Nullable
    @JSONField(name = FreightLayout.LayoutType.SUBTITLE)
    public String subtitle;

    @Nullable
    @JSONField(name = "title")
    public String title;
}
