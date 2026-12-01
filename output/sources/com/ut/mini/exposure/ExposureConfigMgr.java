package com.ut.mini.exposure;

import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.IAnalytics;
import com.alibaba.fastjson.JSON;
import fh.a;
import java.util.Map;
import ph.l;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExposureConfigMgr {
    private static final String EXP_CONFIG_TAG = "autoExposure";
    public static double dimThreshold = 0.5d;
    private static String mConfig = null;
    public static int maxTimeThreshold = 3600000;
    public static boolean notClearTagAfterDisAppear = false;
    public static int timeThreshold = 500;
    public static boolean trackerExposureOpen = true;

    public static void init() {
        o oVarB = o.b();
        Runnable runnable = new Runnable() { // from class: com.ut.mini.exposure.ExposureConfigMgr.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ExposureConfigMgr.updateExposureConfig(l.a(a.a().f52801a, ExposureConfigMgr.EXP_CONFIG_TAG));
                    TrackerManager.getInstance().getThreadHandle().postDelayed(new Runnable() { // from class: com.ut.mini.exposure.ExposureConfigMgr.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ExposureConfigMgr.updateExposureConfig();
                        }
                    }, 15000L);
                } catch (Throwable unused) {
                }
            }
        };
        oVarB.getClass();
        o.d(runnable);
    }

    public static void updateExposureConfig() {
        String value;
        try {
            IAnalytics iAnalytics = AnalyticsMgr.f10959b;
            if (iAnalytics == null) {
                value = null;
            } else {
                try {
                    value = iAnalytics.getValue(EXP_CONFIG_TAG);
                } catch (Exception unused) {
                    value = null;
                }
            }
            updateExposureConfig(value);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x001a A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #1 {all -> 0x00c3, blocks: (B:4:0x000a, B:7:0x0014, B:10:0x001a, B:12:0x002d, B:14:0x0037, B:16:0x003d, B:18:0x0055, B:22:0x005c, B:23:0x006c, B:27:0x0074, B:28:0x0076, B:29:0x0088, B:34:0x0095, B:35:0x0097, B:37:0x00af, B:38:0x00b2, B:21:0x005a, B:41:0x00b9, B:40:0x00b5), top: B:47:0x000a, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0037 A[Catch: Exception -> 0x0058, all -> 0x00c3, TryCatch #2 {Exception -> 0x0058, blocks: (B:12:0x002d, B:14:0x0037, B:16:0x003d, B:18:0x0055, B:22:0x005c, B:27:0x0074, B:28:0x0076, B:34:0x0095, B:35:0x0097, B:37:0x00af, B:38:0x00b2, B:21:0x005a), top: B:48:0x002d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0055 A[Catch: Exception -> 0x0058, all -> 0x00c3, TryCatch #2 {Exception -> 0x0058, blocks: (B:12:0x002d, B:14:0x0037, B:16:0x003d, B:18:0x0055, B:22:0x005c, B:27:0x0074, B:28:0x0076, B:34:0x0095, B:35:0x0097, B:37:0x00af, B:38:0x00b2, B:21:0x005a), top: B:48:0x002d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[Catch: Exception -> 0x0058, all -> 0x00c3, TryCatch #2 {Exception -> 0x0058, blocks: (B:12:0x002d, B:14:0x0037, B:16:0x003d, B:18:0x0055, B:22:0x005c, B:27:0x0074, B:28:0x0076, B:34:0x0095, B:35:0x0097, B:37:0x00af, B:38:0x00b2, B:21:0x005a), top: B:48:0x002d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[Catch: Exception -> 0x0058, all -> 0x00c3, TRY_ENTER, TryCatch #2 {Exception -> 0x0058, blocks: (B:12:0x002d, B:14:0x0037, B:16:0x003d, B:18:0x0055, B:22:0x005c, B:27:0x0074, B:28:0x0076, B:34:0x0095, B:35:0x0097, B:37:0x00af, B:38:0x00b2, B:21:0x005a), top: B:48:0x002d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0095 A[Catch: Exception -> 0x0058, all -> 0x00c3, TRY_ENTER, TryCatch #2 {Exception -> 0x0058, blocks: (B:12:0x002d, B:14:0x0037, B:16:0x003d, B:18:0x0055, B:22:0x005c, B:27:0x0074, B:28:0x0076, B:34:0x0095, B:35:0x0097, B:37:0x00af, B:38:0x00b2, B:21:0x005a), top: B:48:0x002d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00af A[Catch: Exception -> 0x0058, all -> 0x00c3, TryCatch #2 {Exception -> 0x0058, blocks: (B:12:0x002d, B:14:0x0037, B:16:0x003d, B:18:0x0055, B:22:0x005c, B:27:0x0074, B:28:0x0076, B:34:0x0095, B:35:0x0097, B:37:0x00af, B:38:0x00b2, B:21:0x005a), top: B:48:0x002d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2 A[Catch: Exception -> 0x0058, all -> 0x00c3, TRY_LEAVE, TryCatch #2 {Exception -> 0x0058, blocks: (B:12:0x002d, B:14:0x0037, B:16:0x003d, B:18:0x0055, B:22:0x005c, B:27:0x0074, B:28:0x0076, B:34:0x0095, B:35:0x0097, B:37:0x00af, B:38:0x00b2, B:21:0x005a), top: B:48:0x002d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #1 {all -> 0x00c3, blocks: (B:4:0x000a, B:7:0x0014, B:10:0x001a, B:12:0x002d, B:14:0x0037, B:16:0x003d, B:18:0x0055, B:22:0x005c, B:23:0x006c, B:27:0x0074, B:28:0x0076, B:29:0x0088, B:34:0x0095, B:35:0x0097, B:37:0x00af, B:38:0x00b2, B:21:0x005a, B:41:0x00b9, B:40:0x00b5), top: B:47:0x000a, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x002d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    public static void updateExposureConfig(String str) {
        String str2;
        Map map;
        int i12;
        double d12;
        if (str != null) {
            try {
                if (!str.equalsIgnoreCase(mConfig)) {
                    if (str == null || mConfig != null) {
                        mConfig = str;
                        l.b(a.a().f52801a, EXP_CONFIG_TAG, mConfig);
                        str2 = mConfig;
                        if (str2 != null) {
                            try {
                                map = (Map) JSON.parseObject(str2, Map.class);
                                if (map != null && map.size() > 0) {
                                    if (("" + map.get("turnOn")).equals("1")) {
                                        trackerExposureOpen = true;
                                    } else {
                                        trackerExposureOpen = false;
                                    }
                                    try {
                                        i12 = Integer.parseInt("" + map.get("timeThreshold"));
                                    } catch (Exception unused) {
                                        i12 = -1;
                                    }
                                    if (i12 >= 0) {
                                        timeThreshold = i12;
                                    }
                                    try {
                                        d12 = Double.parseDouble("" + map.get("areaThreshold"));
                                    } catch (Exception unused2) {
                                        d12 = -1.0d;
                                    }
                                    if (d12 >= 0.0d) {
                                        dimThreshold = d12;
                                    }
                                    if (("" + map.get("notClearTag")).equals("1")) {
                                        notClearTagAfterDisAppear = true;
                                    } else {
                                        notClearTagAfterDisAppear = false;
                                    }
                                }
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        } else {
                            trackerExposureOpen = true;
                            timeThreshold = 500;
                            dimThreshold = 0.5d;
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        } else if (str == null) {
            mConfig = str;
            l.b(a.a().f52801a, EXP_CONFIG_TAG, mConfig);
            str2 = mConfig;
            if (str2 != null) {
                map = (Map) JSON.parseObject(str2, Map.class);
                if (map != null) {
                    if (("" + map.get("turnOn")).equals("1")) {
                        trackerExposureOpen = true;
                    } else {
                        trackerExposureOpen = false;
                    }
                    i12 = Integer.parseInt("" + map.get("timeThreshold"));
                    if (i12 >= 0) {
                        timeThreshold = i12;
                    }
                    d12 = Double.parseDouble("" + map.get("areaThreshold"));
                    if (d12 >= 0.0d) {
                        dimThreshold = d12;
                    }
                    if (("" + map.get("notClearTag")).equals("1")) {
                        notClearTagAfterDisAppear = true;
                    } else {
                        notClearTagAfterDisAppear = false;
                    }
                }
            } else {
                trackerExposureOpen = true;
                timeThreshold = 500;
                dimThreshold = 0.5d;
            }
        } else {
            mConfig = str;
            l.b(a.a().f52801a, EXP_CONFIG_TAG, mConfig);
            str2 = mConfig;
            if (str2 != null) {
                map = (Map) JSON.parseObject(str2, Map.class);
                if (map != null) {
                    if (("" + map.get("turnOn")).equals("1")) {
                        trackerExposureOpen = true;
                    } else {
                        trackerExposureOpen = false;
                    }
                    i12 = Integer.parseInt("" + map.get("timeThreshold"));
                    if (i12 >= 0) {
                        timeThreshold = i12;
                    }
                    d12 = Double.parseDouble("" + map.get("areaThreshold"));
                    if (d12 >= 0.0d) {
                        dimThreshold = d12;
                    }
                    if (("" + map.get("notClearTag")).equals("1")) {
                        notClearTagAfterDisAppear = true;
                    } else {
                        notClearTagAfterDisAppear = false;
                    }
                }
            } else {
                trackerExposureOpen = true;
                timeThreshold = 500;
                dimThreshold = 0.5d;
            }
        }
        ExpLogger.d("ExposureConfigMgr", "trackerExposureOpen", Boolean.valueOf(trackerExposureOpen), "timeThreshold", Integer.valueOf(timeThreshold), " dimThreshold", Double.valueOf(dimThreshold));
    }
}
