package com.aliexpress.android.placeorder.types.productitem;

import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ProgressRing implements Serializable {

    @Nullable
    public String ringIcon;
    public boolean showRingProgress;

    @Nullable
    public List<Float> stageProgress;
}
