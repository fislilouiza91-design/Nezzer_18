package com.alibaba.global.format.model;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FormatDTO implements Serializable {
    public String ABBREVIATED;
    public String L;
    public String NARROW;
    public String WIDE;

    public FormatDTO() {
    }

    public FormatDTO(String str) {
        this.NARROW = str;
        this.ABBREVIATED = str;
        this.WIDE = str;
        this.L = str;
    }
}
