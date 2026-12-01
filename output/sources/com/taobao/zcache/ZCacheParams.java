package com.taobao.zcache;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class ZCacheParams {
    public String appKey;
    public String appVersion;
    public String configPrefix;
    public Context context;
    public int env;
    public String locale;
    public double updateInterval = 0.0d;
    public boolean useOldPlatform = false;
    public String zipPrefix;

    public static Environment getEnvironment(int i12) {
        if (i12 != 1) {
            return i12 != 2 ? Environment.Release : Environment.Daily;
        }
        return Environment.Debug;
    }
}
