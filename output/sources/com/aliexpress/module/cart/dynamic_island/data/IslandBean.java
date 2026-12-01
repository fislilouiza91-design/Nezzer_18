package com.aliexpress.module.cart.dynamic_island.data;

import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IslandBean implements Serializable {

    @Nullable
    public AddItemNoticeBean addItemNotice;
    public boolean isFromCache;

    @Nullable
    public ArrayList<IslandAtmos> islandAtmos;

    @Nullable
    public IslandControl islandControl;
}
