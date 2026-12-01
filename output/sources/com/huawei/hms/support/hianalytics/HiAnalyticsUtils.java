package com.huawei.hms.support.hianalytics;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hianalytics.util.HiAnalyticTools;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import com.huawei.hms.stats.c;
import com.huawei.hms.support.log.HMSLog;
import com.taobao.ju.track.impl.TrackImpl;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HiAnalyticsUtils {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f47633c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f47634d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HiAnalyticsUtils f47635e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47636a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f47637b = c.a();

    public static LinkedHashMap<String, String> a(Map<String, String> map) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static HiAnalyticsUtils getInstance() {
        HiAnalyticsUtils hiAnalyticsUtils;
        synchronized (f47633c) {
            try {
                if (f47635e == null) {
                    f47635e = new HiAnalyticsUtils();
                }
                hiAnalyticsUtils = f47635e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hiAnalyticsUtils;
    }

    public static String versionCodeToName(String str) {
        if (!TextUtils.isEmpty(str) && (str.length() == 8 || str.length() == 9)) {
            try {
                Integer.parseInt(str);
                return Integer.parseInt(str.substring(0, str.length() - 7)) + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + Integer.parseInt(str.substring(str.length() - 7, str.length() - 5)) + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + Integer.parseInt(str.substring(str.length() - 5, str.length() - 3)) + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + Integer.parseInt(str.substring(str.length() - 3));
            } catch (NumberFormatException unused) {
            }
        }
        return "";
    }

    public void enableLog(Context context) {
        HMSLog.i("HiAnalyticsUtils", "Enable Log");
        if (this.f47637b) {
            HiAnalyticTools.enableLog(context);
        } else {
            HmsHiAnalyticsUtils.enableLog();
        }
    }

    public boolean getInitFlag() {
        return !this.f47637b ? HmsHiAnalyticsUtils.getInitFlag() : HiAnalyticsManager.getInitFlag(HiAnalyticsConstant.HA_SERVICE_TAG);
    }

    public boolean hasError(Context context) {
        return com.huawei.hms.stats.a.c(context);
    }

    public void onBuoyEvent(Context context, String str, String str2) {
        if (hasError(context) || context == null) {
            return;
        }
        onEvent2(context, str, str2);
    }

    public void onEvent(Context context, String str, Map<String, String> map) {
        if (hasError(context) || map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (this.f47637b) {
            com.huawei.hms.stats.b.a(context, 0, str, a(map));
            com.huawei.hms.stats.b.a(context, 1, str, a(map));
        } else {
            HmsHiAnalyticsUtils.onEvent(0, str, a(map));
            HmsHiAnalyticsUtils.onEvent(1, str, a(map));
        }
        a(context);
    }

    public void onEvent2(Context context, String str, String str2) {
        if (hasError(context) || context == null || !getInitFlag()) {
            return;
        }
        if (this.f47637b) {
            com.huawei.hms.stats.b.a(context, str, str2);
        } else {
            HmsHiAnalyticsUtils.onEvent(context, str, str2);
        }
    }

    public void onNewEvent(Context context, String str, Map map) {
        if (hasError(context) || map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (this.f47637b) {
            com.huawei.hms.stats.b.a(context, 0, str, a((Map<String, String>) map));
            com.huawei.hms.stats.b.a(context, 1, str, a((Map<String, String>) map));
        } else {
            HmsHiAnalyticsUtils.onEvent(0, str, a((Map<String, String>) map));
            HmsHiAnalyticsUtils.onEvent(1, str, a((Map<String, String>) map));
        }
        a(context);
    }

    public void onReport(Context context, String str, Map map) {
        if (hasError(context) || map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (this.f47637b) {
            com.huawei.hms.stats.b.b(context, 0, str, a((Map<String, String>) map));
            com.huawei.hms.stats.b.b(context, 1, str, a((Map<String, String>) map));
        } else {
            HmsHiAnalyticsUtils.onStreamEvent(0, str, a((Map<String, String>) map));
            HmsHiAnalyticsUtils.onStreamEvent(1, str, a((Map<String, String>) map));
        }
    }

    public void enableLog() {
        HMSLog.i("HiAnalyticsUtils", "Enable Log");
        if (!this.f47637b) {
            HmsHiAnalyticsUtils.enableLog();
        } else {
            HMSLog.i("HiAnalyticsUtils", "cp needs to pass in the context, this method is not supported");
        }
    }

    public final void a(Context context) {
        synchronized (f47634d) {
            try {
                int i12 = this.f47636a;
                if (i12 < 60) {
                    this.f47636a = i12 + 1;
                } else {
                    this.f47636a = 0;
                    if (!this.f47637b) {
                        HmsHiAnalyticsUtils.onReport();
                    } else {
                        com.huawei.hms.stats.b.a(context, 0);
                        com.huawei.hms.stats.b.a(context, 1);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void onReport(Context context, String str, Map map, int i12) {
        if (hasError(context)) {
            return;
        }
        if (i12 != 0 && i12 != 1) {
            HMSLog.e("HiAnalyticsUtils", "Data reporting type is not supported");
            return;
        }
        if (map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (!this.f47637b) {
            HmsHiAnalyticsUtils.onStreamEvent(i12, str, a((Map<String, String>) map));
        } else {
            com.huawei.hms.stats.b.b(context, i12, str, a((Map<String, String>) map));
        }
    }

    public void onNewEvent(Context context, String str, Map map, int i12) {
        if (hasError(context)) {
            return;
        }
        if (i12 != 0 && i12 != 1) {
            HMSLog.e("HiAnalyticsUtils", "Data reporting type is not supported");
            return;
        }
        if (map == null || map.isEmpty() || context == null || !getInitFlag()) {
            return;
        }
        if (!this.f47637b) {
            HmsHiAnalyticsUtils.onEvent(i12, str, a((Map<String, String>) map));
        } else {
            com.huawei.hms.stats.b.a(context, i12, str, a((Map<String, String>) map));
        }
        a(context);
    }
}
