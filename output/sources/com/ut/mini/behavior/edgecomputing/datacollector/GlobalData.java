package com.ut.mini.behavior.edgecomputing.datacollector;

import com.alibaba.analytics.AnalyticsMgr;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class GlobalData {
    public static String cold_start_id;
    public static String session_id;

    public static String getUserid() {
        return AnalyticsMgr.f10973p;
    }
}
