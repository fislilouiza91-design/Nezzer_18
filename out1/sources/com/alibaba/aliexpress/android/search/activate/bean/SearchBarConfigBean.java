package com.alibaba.aliexpress.android.search.activate.bean;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class SearchBarConfigBean {
    public ShadingConfigBean shadingConfig;
    public StyleConfigBean styleConfig;

    @Keep
    public static class ShadingConfigBean {
        public String color;
        public String defaultText;
        public String shadingEnable;
    }

    @Keep
    public static class StyleConfigBean {
        public String borderColor;
        public String innerBackgroudColor;
        public String searchIcon;
        public String type;
    }
}
