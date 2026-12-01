package com.aliexpress.module.placeorder.biz.ui.anim;

import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ChoiceAnimInfo implements Serializable {

    @Nullable
    public String endPrice;

    @Nullable
    public FinishInfo finishInfo;

    @Nullable
    public String startPrice;

    @Nullable
    public String text;

    public static class FinishInfo implements Serializable {

        @Nullable
        public String icon;

        @Nullable
        public String text;
    }
}
