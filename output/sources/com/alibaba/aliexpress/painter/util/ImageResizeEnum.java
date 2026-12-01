package com.alibaba.aliexpress.painter.util;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public enum ImageResizeEnum {
    _50_50("_50x50"),
    _80_80("_80x80"),
    _100_100("_100x100"),
    _120_120("_120x120"),
    _140_140("_140x140"),
    _200_200("_200x200"),
    _220_220("_220x220"),
    _250_250("_250x250"),
    _350_350("_350x350"),
    _640_640("_640x640"),
    _960_960("_960x960");

    private String value;

    ImageResizeEnum(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
