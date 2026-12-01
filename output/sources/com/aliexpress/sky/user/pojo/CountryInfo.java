package com.aliexpress.sky.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class CountryInfo implements Serializable {
    public String countryCode;
    public String countryName;
    public int countryResId;

    public CountryInfo(String str, String str2, int i12) {
        this.countryCode = str;
        this.countryName = str2;
        this.countryResId = i12;
    }
}
