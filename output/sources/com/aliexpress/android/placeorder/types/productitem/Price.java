package com.aliexpress.android.placeorder.types.productitem;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Price implements Serializable {

    @Nullable
    public String code;

    @Nullable
    public Long coinNumber;

    @Nullable
    @JSONField(name = "css")
    public CssStyle cssStyle;

    @Nullable
    public String currency;

    @Nullable
    public String formattedAmount;

    @Nullable
    public String formattedOriginalAmount;

    @Nullable
    public String icon;

    @Nullable
    public String value;
}
