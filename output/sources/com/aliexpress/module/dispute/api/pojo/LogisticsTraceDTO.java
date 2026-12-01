package com.aliexpress.module.dispute.api.pojo;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class LogisticsTraceDTO {
    public String city;
    public String country;
    public String description;
    public String facilityName;
    public String timeString;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        if (!TextUtils.isEmpty(this.facilityName)) {
            sb2.append(this.facilityName);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(this.city)) {
            sb2.append(this.city);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(this.country)) {
            sb2.append(this.country);
        }
        sb2.append("] ");
        if (!TextUtils.isEmpty(this.description)) {
            sb2.append(this.description);
        }
        return sb2.toString();
    }
}
