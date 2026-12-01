package com.aliexpress.android.aeaicart.types.manage;

import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ReachLimitGroup implements Serializable {
    public static final String GROUP_TYPE_LONG_TIME_ADDED = "longTimeAdded";
    public static final String GROUP_TYPE_UNAVAILABLE = "unavailable";

    @Nullable
    public String groupName;

    @Nullable
    public String groupType;

    @Nullable
    public List<ReachLimitProduct> reachLimitProducts;
}
