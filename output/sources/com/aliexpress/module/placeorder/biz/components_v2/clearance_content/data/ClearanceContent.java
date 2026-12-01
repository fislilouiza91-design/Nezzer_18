package com.aliexpress.module.placeorder.biz.components_v2.clearance_content.data;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.placeorder.biz.pojo.CssStyle;
import com.aliexpress.module.placeorder.engine.data.WithUtParams;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ClearanceContent extends WithUtParams {

    @Nullable
    public AsyncTrigger asyncTrigger;

    @Nullable
    public Content content;

    @Nullable
    public JSONObject features;

    @Nullable
    public String retentionHint;

    @Nullable
    public Tip tip;

    @Nullable
    public Title title;

    public static class AsyncTrigger implements Serializable {

        @Nullable
        public String actionType;

        @Nullable
        public String asyncTiming;

        @Nullable
        public Boolean enable;
    }

    public static class Content implements Serializable {

        @Nullable
        public String content;

        @Nullable
        public String schema;

        @Nullable
        public CssStyle style;
    }

    public static class Tip implements Serializable {

        @Nullable
        public CssStyle style;

        @Nullable
        public String text;
    }

    public static class Title implements Serializable {

        @Nullable
        public String title;
    }
}
