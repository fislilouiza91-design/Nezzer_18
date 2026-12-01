package com.taobao.monitor.impl.common;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcessStart {
    private static int processLaunchType;

    @Keep
    public static void setProcessStartType(int i) {
        processLaunchType = i;
    }

    public static int type() {
        return processLaunchType;
    }
}
