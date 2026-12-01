package com.taobao.android.ultron.datamodel.util;

import android.os.Process;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TimeTrace {
    private static final boolean DBG = true;
    public static final String STAGE_BEFORE_NETWORK = "beforeRequestTime";
    public static final String STAGE_NETWORK = "requestTime";
    public static final String STAGE_PROCESS_DATA = "dataParseTime";
    public static final String STAGE_PROCESS_DATA_ULTRON = "processData_ultron";
    public static final String STAGE_RENDER = "renderTime";
    public static final String STAGE_TOTAL = "containerTotalTime";
    private static final int pid = Process.myPid();
    private static final Map<String, Long> map = new HashMap();
    private static final Map<String, Double> apmTimeMap = new HashMap();
    public static boolean perfApm = true;

    public static void beginSection(String str) {
        if (perfApm) {
            map.put(str, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public static void endSection(String str) {
        if (perfApm) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map<String, Long> map2 = map;
            if (map2.containsKey(str)) {
                long jLongValue = map2.get(str).longValue();
                map2.remove(str);
                long j12 = jCurrentTimeMillis - jLongValue;
                apmTimeMap.put(str, Double.valueOf(j12));
                String.valueOf(j12);
            }
        }
    }

    public static Map<String, Double> getApmTimeMap() {
        return apmTimeMap;
    }
}
