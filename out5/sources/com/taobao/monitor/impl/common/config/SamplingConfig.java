package com.taobao.monitor.impl.common.config;

import android.text.TextUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SamplingConfig {
    private static final List<String> LAUNCH_SAMPLING_PAGES = new ArrayList();
    private static final Map<String, Float> OPEN_SAMPLING_PAGES = new HashMap();
    private static final String TAG = "SamplingConfig";

    public static void clearSamplingWhenLaunch() {
        LAUNCH_SAMPLING_PAGES.clear();
    }

    public static void clearSamplingWhenOpen() {
        OPEN_SAMPLING_PAGES.clear();
    }

    public static boolean inPage(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return LAUNCH_SAMPLING_PAGES.contains(str) || isTarget(str);
    }

    private static boolean isTarget(String str) {
        Float f = OPEN_SAMPLING_PAGES.get(str);
        if (f == null) {
            return false;
        }
        boolean z = new Random(System.currentTimeMillis()).nextFloat() < f.floatValue();
        DataLoggerUtils.log(TAG, "pageName", str, "computeRandomResult", Boolean.valueOf(z));
        return z;
    }

    public static void putSamplingWhenOpen(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        OPEN_SAMPLING_PAGES.put(str, Float.valueOf(f));
    }

    public static void setSamplingWhenLaunch(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LAUNCH_SAMPLING_PAGES.add(str);
    }
}
