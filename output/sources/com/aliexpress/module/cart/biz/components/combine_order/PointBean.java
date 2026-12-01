package com.aliexpress.module.cart.biz.components.combine_order;

import com.aliexpress.module.cart.dynamic_island.data.IslandPopUp;
import com.aliexpress.module.cart.kr.beans.AnimationInfo;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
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
        public AnimationInfo animationInfo;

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
