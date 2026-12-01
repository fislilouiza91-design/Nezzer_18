package com.alibaba.global.locale.time;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TimeZone implements Serializable {
    public static final TimeZone SH = new TimeZone("Asia/ShangHai");
    private String code;

    public TimeZone(String str) {
        this.code = str;
    }

    public String getCode() {
        return this.code;
    }
}
