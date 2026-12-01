package com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.data;

import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PickupInfo implements Serializable {

    @Nullable
    public List<PickupItem> lines;

    public static class PickupItem implements Serializable {

        @Nullable
        public String descText;

        @Nullable
        public String icon;

        @Nullable
        public TipInfo tag;
    }

    public static class TipInfo implements Serializable {

        @Nullable
        public String bgColor;

        @Nullable
        public String text;

        @Nullable
        public String textColor;
    }
}
