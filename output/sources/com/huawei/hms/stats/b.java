package com.huawei.hms.stats;

import android.content.Context;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hms.utils.HMSBIInitializer;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HiAnalyticsInstance f47569a;

    public static HiAnalyticsInstance a(Context context) {
        HiAnalyticsInstance analyticsInstance = HMSBIInitializer.getInstance(context).getAnalyticsInstance();
        f47569a = analyticsInstance;
        return analyticsInstance;
    }

    public static void b(Context context, int i12, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (a(context) != null) {
            f47569a.onStreamEvent(i12, str, linkedHashMap);
        }
    }

    public static void a(Context context, String str, String str2) {
        if (a(context) != null) {
            f47569a.onEvent(context, str, str2);
        }
    }

    public static void a(Context context, int i12, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (a(context) != null) {
            f47569a.onEvent(i12, str, linkedHashMap);
        }
    }

    public static void a(Context context, int i12) {
        if (a(context) != null) {
            f47569a.onReport(i12);
        }
    }
}
