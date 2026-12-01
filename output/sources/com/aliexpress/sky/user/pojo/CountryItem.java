package com.aliexpress.sky.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class CountryItem implements Serializable {
    public String countryCode;
    public String countryNumber;
    public int countryResId;

    public CountryItem(String str, String str2, int i12) {
        this.countryCode = str;
        this.countryNumber = str2;
        this.countryResId = i12;
    }
}
