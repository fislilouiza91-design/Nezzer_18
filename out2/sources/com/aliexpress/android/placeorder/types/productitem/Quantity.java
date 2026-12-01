package com.aliexpress.android.placeorder.types.productitem;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Quantity implements Serializable {

    @Nullable
    public String limitTip;

    @Nullable
    public Integer max;

    @Nullable
    public String maxLimitTip;

    @Nullable
    public String maxLimitToastTip;

    @Nullable
    public Integer min;
    public int current = 1;
    public int step = 1;
    public boolean editable = true;
    public boolean disableDelete = true;
}
