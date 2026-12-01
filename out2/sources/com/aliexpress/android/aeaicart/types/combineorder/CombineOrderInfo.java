package com.aliexpress.android.aeaicart.types.combineorder;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CombineOrderInfo implements Serializable {

    @Nullable
    public String actionText;

    @Nullable
    public String actionUrl;

    @Nullable
    public String activityId;

    @Nullable
    public CountDown countDown;

    @Nullable
    public ProgressInfo progressInfo;

    @Nullable
    public Object progressRing;

    @Nullable
    public String reqTrigger;

    @Nullable
    public String text;

    @Nullable
    public String toolCode;

    public static class CountDown implements Serializable {

        @Nullable
        public Long endTimeMix;

        @Nullable
        public String noticeText;

        @Nullable
        public String status;
    }

    public static class ProgressInfo implements Serializable {

        @Nullable
        public String endColor;

        @Nullable
        public String points;

        @Nullable
        public String progress;

        @Nullable
        public String startColor;
    }
}
