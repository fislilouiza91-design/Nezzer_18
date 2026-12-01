package com.taobao.android.launcher.statistics.trace;

import android.os.Trace;
import com.taobao.android.launcher.common.api.switches.LocalSwitches;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DAGTraceX {
    private static final boolean sTraceOpen;

    static {
        boolean zIsSwitchOn = LocalSwitches.isSwitchOn(".dag_systrace_x_open");
        sTraceOpen = zIsSwitchOn;
        if (zIsSwitchOn) {
            enableSystrace();
        }
    }

    public static void beginSection(String str) {
        if (sTraceOpen) {
            Trace.beginSection(str);
        }
    }

    private static void enableSystrace() {
        try {
            Method declaredMethod = Class.forName("android.os.Trace").getDeclaredMethod("setAppTracingAllowed", Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, Boolean.TRUE);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void end() {
        if (sTraceOpen) {
            Trace.endSection();
        }
    }
}
