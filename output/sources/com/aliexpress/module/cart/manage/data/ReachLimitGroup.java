package com.aliexpress.module.cart.manage.data;

import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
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
