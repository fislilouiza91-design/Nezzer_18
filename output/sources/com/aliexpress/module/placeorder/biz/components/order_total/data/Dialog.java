package com.aliexpress.module.placeorder.biz.components.order_total.data;

import androidx.annotation.Nullable;
import com.aliexpress.module.placeorder.biz.pojo.CssStyle;
import com.aliexpress.module.placeorder.engine.data.WithUtParams;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class Dialog extends WithUtParams {

    @Nullable
    public List<TitleContent> content;

    @Nullable
    public String tip;

    @Nullable
    public String title;

    public static class Content implements Serializable {

        @Nullable
        public String content;

        @Nullable
        public CssStyle style;
    }

    public static class Title implements Serializable {

        @Nullable
        public CssStyle style;

        @Nullable
        public String title;
    }

    public static class TitleContent implements Serializable {

        @Nullable
        public Content content;

        @Nullable
        public Title title;
    }
}
