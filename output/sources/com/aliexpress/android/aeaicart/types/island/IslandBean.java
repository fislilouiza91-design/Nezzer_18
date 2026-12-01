package com.aliexpress.android.aeaicart.types.island;

import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class IslandBean implements Serializable {

    @Nullable
    public AddItemNoticeBean addItemNotice;
    public boolean isFromCache;

    @Nullable
    public ArrayList<IslandAtmos> islandAtmos;

    @Nullable
    public IslandControl islandControl;
}
