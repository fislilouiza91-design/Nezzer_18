package com.aliexpress.android.placeorder.types.address;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AddressTipBarVO implements Serializable {

    @Nullable
    public String actionType;

    @Nullable
    public String actionValue;

    @Nullable
    public CssStyle cssStyle;

    @Nullable
    public String icon;

    @Nullable
    public String status;

    @Nullable
    public String text;

    public static class CssStyle implements Serializable {

        @Nullable
        public String bgColor;

        @Nullable
        public String color;

        @Nullable
        public String fontSize;
    }
}
