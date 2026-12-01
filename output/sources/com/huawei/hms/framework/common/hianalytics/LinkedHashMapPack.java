package com.huawei.hms.framework.common.hianalytics;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LinkedHashMapPack {
    private LinkedHashMap<String, String> map = new LinkedHashMap<>();

    public LinkedHashMap<String, String> getAll() {
        return this.map;
    }

    public LinkedHashMapPack put(String str, String str2) {
        if (str != null && str2 != null) {
            this.map.put(str, str2);
        }
        return this;
    }

    public LinkedHashMapPack putIfNotDefault(String str, long j12, long j13) {
        return j12 == j13 ? this : put(str, j12);
    }

    public LinkedHashMapPack put(String str, boolean z12) {
        if (str != null) {
            if (z12) {
                this.map.put(str, "1");
                return this;
            }
            this.map.put(str, "0");
        }
        return this;
    }

    public LinkedHashMapPack put(String str, long j12) {
        if (str != null) {
            this.map.put(str, "" + j12);
        }
        return this;
    }
}
