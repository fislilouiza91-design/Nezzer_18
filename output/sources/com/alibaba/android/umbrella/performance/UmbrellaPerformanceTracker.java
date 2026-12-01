package com.alibaba.android.umbrella.performance;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class UmbrellaPerformanceTracker {
    public static void add(String str, String str2, String str3, long j12, Map<String, String> map) {
    }

    public static void addArgs(String str, String str2, Map<String, String> map) {
    }

    public static void commit(String str, String str2) {
    }

    public static void commitPerformancePoint(String str, String str2, String str3, long j12) {
        commitPerformancePoint(str, str2, str3, j12, null);
    }

    public static void end(String str, String str2, String str3) {
    }

    @Deprecated
    public static void register(String str, String str2, List<String> list) {
    }

    public static void start(String str, String str2, String str3) {
    }

    @SuppressLint({"UseValueOf"})
    public static void commitPerformancePoint(String str, String str2, String str3, long j12, Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put(str3, new Long(j12));
        commitPerformancePoint(str, str2, map2, map);
    }

    public static void end(String str, String str2, String str3, long j12) {
    }

    public static void start(String str, String str2, String str3, long j12) {
    }

    public static void end(String str, String str2, String str3, long j12, Map<String, String> map) {
    }

    public static void start(String str, String str2, String str3, long j12, Map<String, String> map) {
    }

    public static void commitPerformancePoint(String str, String str2, Map<String, Long> map, Map<String, String> map2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || map == null || map.size() < 1 || di.c.f51368f) {
            return;
        }
        HashMap<String, Double> map3 = di.c.f51363a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (di.c.b("Performance_" + str + BaseParamBuilder.DIVIDER + str2) > Math.random()) {
            PerformanceEntity performanceEntity = null;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                PerformanceEntity performanceEntity2 = new PerformanceEntity(str, str2, null);
                for (Map.Entry<String, Long> entry : map.entrySet()) {
                    performanceEntity2.addRecordPoint(entry.getKey(), entry.getValue().longValue());
                }
                performanceEntity2.addArgs(map2);
                performanceEntity = performanceEntity2;
            }
            PerformanceEngine.commitPerformancePoint(performanceEntity);
        }
    }
}
