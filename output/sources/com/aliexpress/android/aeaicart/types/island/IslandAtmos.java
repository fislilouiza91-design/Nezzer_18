package com.aliexpress.android.aeaicart.types.island;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class IslandAtmos implements Serializable {

    @Nullable
    public String actionType;

    @Nullable
    @JSONField(alternateNames = {"actionUrl", "actionTarget"})
    public String actionUrl;

    @Nullable
    public String bgColor;

    @Nullable
    public IslandButton button;

    @Nullable
    public CountDownBean countDown;

    @Nullable
    public String couponInfo;

    @Nullable
    public String icon;

    @Nullable
    public ArrayList<ProgressRing> progressRingList;

    @Nullable
    public List<SelectItems> selectItems;

    @Nullable
    public String selectNum;
    public boolean showIsland;
    public boolean showLink;

    @Nullable
    public JSONArray splitOrderCartIdAndSkus;

    @Nullable
    public String text;

    @Nullable
    public String totalSummaryLine;

    public static class CountDownBean implements Serializable {

        @JSONField(alternateNames = {"endTime", "endTimeStamp"})
        public long endTime;

        @Nullable
        public String noticeText;
    }

    public static class SelectItems implements Serializable {

        @Nullable
        public String itemImg;

        @Nullable
        public String quantity;
    }
}
