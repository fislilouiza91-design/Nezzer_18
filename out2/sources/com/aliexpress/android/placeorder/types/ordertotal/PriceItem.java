package com.aliexpress.android.placeorder.types.ordertotal;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PriceItem implements Serializable {

    @Nullable
    public Long coinNumber;

    @Nullable
    public ContentData content;

    @Nullable
    public CssStyle cssStyle;

    @Nullable
    public String data;

    @Nullable
    public String icon;

    @Nullable
    public String schema;

    @Nullable
    public String text;

    @Nullable
    public TitleData title;
    public boolean titlePrevious = true;
}
