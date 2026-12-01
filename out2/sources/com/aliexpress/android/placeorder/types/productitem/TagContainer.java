package com.aliexpress.android.placeorder.types.productitem;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TagContainer implements Serializable {

    @Nullable
    @JSONField(alternateNames = {"children"}, name = "tags")
    public List<Tag> tags;

    public static class Tag implements Serializable {

        @Nullable
        @JSONField(name = "css")
        public CssStyle cssStyle;

        @Nullable
        public String icon;

        @Nullable
        public Integer maxLines;

        @Nullable
        public String richText;

        @Nullable
        public String style;

        @Nullable
        public String text;
    }
}
