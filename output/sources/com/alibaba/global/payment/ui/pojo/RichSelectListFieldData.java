package com.alibaba.global.payment.ui.pojo;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RichSelectListFieldData implements Serializable {

    @Nullable
    @JSONField(name = "agreement")
    public String agreement;

    @Nullable
    @JSONField(name = "commitKey")
    public String commitKey;

    @Nullable
    @JSONField(name = "description")
    public String description;

    @Nullable
    @JSONField(name = "selectItemList")
    public List<Item> selectItemList;

    @Nullable
    @JSONField(name = "selectedId")
    public String selectedId;

    @Nullable
    @JSONField(name = "title")
    public String title;

    public static class Detail implements Serializable {

        @Nullable
        @JSONField(name = "title")
        public String title;
    }

    public static class Item implements Serializable {

        @Nullable
        @JSONField(name = "description")
        public String description;

        @Nullable
        @JSONField(name = "details")
        public List<Detail> details;

        @Nullable
        @JSONField(name = "disable")
        public boolean disable;

        @Nullable
        @JSONField(name = "disableTip")
        public String disableTip;

        @Nullable
        @JSONField(name = "icon")
        public String icon;

        @Nullable
        @JSONField(name = "id")
        public String id;

        @Nullable
        @JSONField(name = "tags")
        public List<Tag> tags;

        @Nullable
        @JSONField(name = "title")
        public String title;
    }

    public static class Tag implements Serializable {

        @Nullable
        @JSONField(name = "bgColor")
        public String bgColor;

        @Nullable
        @JSONField(name = "text")
        public String text;

        @Nullable
        @JSONField(name = "textColor")
        public String textColor;
    }
}
