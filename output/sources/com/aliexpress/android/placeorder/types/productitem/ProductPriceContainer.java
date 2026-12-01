package com.aliexpress.android.placeorder.types.productitem;

import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ProductPriceContainer implements Serializable {

    @Nullable
    public Map<String, Price> children;

    @Nullable
    public List<String> displayPriceKeys;
}
