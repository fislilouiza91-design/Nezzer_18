package com.ut.mini.internal;

import com.taobao.tlog.adapter.AdapterForTLog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LogAdapter {
    private boolean isNoClassDefFoundError = false;
    private HashMap<String, Integer> mTlogMap;

    public LogAdapter() {
        HashMap<String, Integer> map = new HashMap<>();
        this.mTlogMap = map;
        map.put("V", 5);
        this.mTlogMap.put("D", 4);
        this.mTlogMap.put("I", 3);
        this.mTlogMap.put("W", 2);
        this.mTlogMap.put("E", 1);
        this.mTlogMap.put("L", 0);
    }

    public int getLogLevel() {
        String logLevel = AdapterForTLog.getLogLevel("Analytics");
        if (this.mTlogMap.containsKey(logLevel)) {
            try {
                return this.mTlogMap.get(logLevel).intValue();
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public boolean isValid() {
        if (this.isNoClassDefFoundError) {
            return false;
        }
        try {
            return AdapterForTLog.isValid();
        } catch (Throwable unused) {
            this.isNoClassDefFoundError = true;
            return false;
        }
    }

    public void logd(String str, String str2) {
        AdapterForTLog.logd(str, str2);
    }

    public void loge(String str, String str2) {
        AdapterForTLog.loge(str, str2);
    }

    public void logi(String str, String str2) {
        AdapterForTLog.logi(str, str2);
    }

    public void logw(String str, String str2) {
        AdapterForTLog.logw(str, str2);
    }

    public void loge(String str, String str2, Throwable th2) {
        AdapterForTLog.loge(str, str2, th2);
    }

    public void logw(String str, String str2, Throwable th2) {
        AdapterForTLog.logw(str, str2, th2);
    }
}
