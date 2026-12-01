package com.taobao.monitor.performance.trace;

import android.os.Trace;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PerfTrace {
    private static final boolean API_OVER_18 = true;

    public static void beginSection(String str) {
        if (API_OVER_18) {
            Trace.beginSection(str);
        }
    }

    public static void endSection() {
        if (API_OVER_18) {
            Trace.endSection();
        }
    }
}
