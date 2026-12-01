package com.aliexpress.android.placeorder.types.shipping;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AddressType implements Serializable {

    @Nullable
    public Long addressId;

    @Nullable
    public String addressTypeSign;

    @Nullable
    public Boolean disable;

    @Nullable
    public Note note;

    @Nullable
    public String pickUpPointIcon;

    @Nullable
    public String shippingMethod;

    @Nullable
    public TipData tip;

    @Nullable
    @JSONField(alternateNames = {"titleDesc"}, name = "titleDescription")
    public String titleDescription;

    @Nullable
    public String type;

    public static final class Note implements Serializable {

        @Nullable
        public String bgColor;

        @Nullable
        public List<String> itemImgs;

        @Nullable
        public String richText;
    }

    public static final class TipData implements Serializable {

        @Nullable
        public CssStyle css;

        @Nullable
        public String icon;

        @Nullable
        public String text;
    }
}
