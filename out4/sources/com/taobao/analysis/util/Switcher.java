package com.taobao.analysis.util;

import android.taobao.windvane.extra.uc.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Switcher {
    private static final String FULL_TRACE_LOG_SWITCH = "/data/local/tmp/.com_taobao_taobao_fulltrace_switcher";
    private static final String FULL_TRACE_V3_ENABLE = "/data/local/tmp/.com_taobao_taobao_full_trace_v3_enable";
    private static Boolean analysisEnable;
    private static Boolean fullTraceV3Enable;

    public static boolean isAnalysisEnable() {
        Boolean bool = analysisEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zC = u.c(FULL_TRACE_LOG_SWITCH);
        analysisEnable = new Boolean(zC);
        return zC;
    }

    public static boolean isLocalFullTraceV3Enable() {
        Boolean bool = fullTraceV3Enable;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zC = u.c(FULL_TRACE_V3_ENABLE);
        fullTraceV3Enable = new Boolean(zC);
        return zC;
    }
}
