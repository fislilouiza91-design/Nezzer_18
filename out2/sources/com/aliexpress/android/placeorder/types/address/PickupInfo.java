package com.aliexpress.android.placeorder.types.address;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PickupInfo implements Serializable {

    @Nullable
    public String description;

    @Nullable
    public String icon;

    @Nullable
    public Tag tag;

    public static class Tag implements Serializable {

        @Nullable
        public String bgColor;

        @Nullable
        public String text;

        @Nullable
        public String textColor;
    }
}
