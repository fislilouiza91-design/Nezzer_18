package com.aliexpress.module.placeorder.engine.data;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FlipperItem implements Serializable {

    @Nullable
    @JSONField(alternateNames = {"actionTarget"}, name = "actionUrl")
    public String actionUrl;

    @Nullable
    public String content;

    @Nullable
    public String contentColor;

    @Nullable
    public String dmContentColor;

    @Nullable
    public String dmIcon;

    @Nullable
    public String icon;
}
