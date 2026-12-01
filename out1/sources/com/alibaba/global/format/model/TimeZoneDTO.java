package com.alibaba.global.format.model;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TimeZoneDTO implements Serializable {
    public ZoneNameReplacement ZoneNameReplacement;
    public String zoneId;

    public TimeZoneDTO() {
    }

    public TimeZoneDTO(String str, ZoneNameReplacement zoneNameReplacement) {
        this.zoneId = str;
        this.ZoneNameReplacement = zoneNameReplacement;
    }
}
