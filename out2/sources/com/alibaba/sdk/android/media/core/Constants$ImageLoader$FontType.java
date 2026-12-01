package com.alibaba.sdk.android.media.core;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public enum Constants$ImageLoader$FontType {
    ZHENHEI("wqy-zenhei"),
    MICROHEI("wqy-microhei"),
    SHUSONG("fangzhengshusong"),
    KAITI("fangzhengkaiti"),
    HEITI("fangzhengheiti"),
    FANGSONG("fangzhengfangsong"),
    DROIDSANSFALLBACK("droidsansfallback");

    private String format;

    Constants$ImageLoader$FontType(String str) {
        this.format = str;
    }

    public String getFormat() {
        return this.format;
    }
}
