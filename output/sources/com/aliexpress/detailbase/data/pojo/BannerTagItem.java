package com.aliexpress.detailbase.data.pojo;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BannerTagItem implements Serializable {
    public static final String TYPE_ICON = "icon";
    public static final String TYPE_TEXT = "text";

    @Nullable
    public String color;

    @Nullable
    public String type;

    @Nullable
    public String value;
}
