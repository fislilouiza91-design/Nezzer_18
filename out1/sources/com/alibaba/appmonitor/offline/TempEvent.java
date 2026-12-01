package com.alibaba.appmonitor.offline;

import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.Ingore;
import hh.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TempEvent extends b {

    @Ingore
    public static final String TAG_ACCESS = "access";

    @Ingore
    public static final String TAG_ACCESSSUBTYPE = "sub_access";

    @Ingore
    public static final String TAG_COMMITTIME = "commit_time";

    @Ingore
    public static final String TAG_MODULE = "module";

    @Ingore
    public static final String TAG_MONITOR_POINT = "monitor_point";

    @Column(TAG_ACCESS)
    public String access;

    @Column(TAG_ACCESSSUBTYPE)
    public String accessSubType;

    @Column(TAG_COMMITTIME)
    public long commitTime;

    @Column(TAG_MODULE)
    public String module;

    @Column(TAG_MONITOR_POINT)
    public String monitorPoint;

    public TempEvent() {
    }

    public String toString() {
        return "TempEvent{}";
    }

    public TempEvent(String str, String str2, String str3, String str4) {
        this.module = str;
        this.monitorPoint = str2;
        this.commitTime = System.currentTimeMillis() / 1000;
        this.access = str3;
        this.accessSubType = str4;
    }
}
