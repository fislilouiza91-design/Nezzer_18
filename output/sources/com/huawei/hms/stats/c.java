package com.huawei.hms.stats;

import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f47570a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f47571b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f47572c = false;

    public static boolean a() {
        synchronized (f47570a) {
            if (!f47571b) {
                try {
                    Class.forName("com.huawei.hianalytics.process.HiAnalyticsInstance");
                } catch (ClassNotFoundException unused) {
                    HMSLog.i("HianalyticsExist", "In isHianalyticsExist, Failed to find class HiAnalyticsConfig.");
                }
                f47571b = true;
                HMSLog.i("HianalyticsExist", "hianalytics exist: " + f47572c);
            }
        }
        return f47572c;
    }
}
