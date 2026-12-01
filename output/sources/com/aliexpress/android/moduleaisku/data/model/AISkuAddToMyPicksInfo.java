package com.aliexpress.android.moduleaisku.data.model;

import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuAddToMyPicksInfo implements Serializable {

    @Nullable
    public String bannerColor;

    @Nullable
    public String bannerText;
    public long countDown = -1;

    @Nullable
    public String countdownLabel;

    @Nullable
    public String endColor;

    @Nullable
    public String noticeText;

    @Nullable
    public List<AISkuAddToMyPickPoint> points;
    public float progress;

    @Nullable
    public String startColor;

    @Nullable
    public String type;

    public AISkuAddToMyPicksInfo() {
    }

    public AISkuAddToMyPicksInfo(@Nullable String str, float f12, @Nullable String str2, @Nullable String str3) {
        this.type = str;
        this.progress = f12;
        this.startColor = str2;
        this.endColor = str3;
    }
}
