package com.aliexpress.android.aeaicart.types.choicebar;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PointBean implements Serializable {

    @Nullable
    public PointAnimation animation;

    @Nullable
    public String location;

    @Nullable
    public IslandPopUp progressBarAnimation;
    public boolean reached;

    public static class PointAnimation implements Serializable {

        @Nullable
        public String animationGif;

        @Nullable
        public String endPrice;

        @Nullable
        public String startPrice;

        @Nullable
        public String text;

        @Nullable
        public String toolCode;
    }
}
