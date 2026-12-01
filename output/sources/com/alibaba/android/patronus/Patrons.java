package com.alibaba.android.patronus;

import aa0.z0;
import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class Patrons {
    private static volatile boolean hasInit = false;

    public static class PatronsConfig {
        public boolean debuggable = false;
        public boolean auto = true;
        public float periodOfShrink = 0.76f;
        public int shrinkStep = 125;
        public int periodOfCheck = 30;
        public int lowerLimit = 384;
        public boolean fixHuaweiBinderAbort = false;
        public boolean recordInitResult = false;

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{ debuggable=");
            sb2.append(this.debuggable);
            sb2.append(", auto=");
            sb2.append(this.auto);
            sb2.append(", periodOfShrink=");
            sb2.append(this.periodOfShrink);
            sb2.append(", shrinkStep=");
            sb2.append(this.shrinkStep);
            sb2.append(", periodOfCheck=");
            sb2.append(this.periodOfCheck);
            sb2.append(", lowerLimit=");
            sb2.append(this.lowerLimit);
            sb2.append(", recordInitResult=");
            return z0.c(sb2, " }", this.recordInitResult);
        }
    }

    private Patrons() {
    }

    public static String dumpNativeLogs() {
        return _Patrons.dumpNativeLogs(true);
    }

    public static long getRegionSpaceSize() {
        if (hasInit) {
            return _Patrons.getCurrentRegionSpaceSize();
        }
        return -1L;
    }

    public static void inBackground() {
        if (hasInit) {
            _Patrons.inBackground();
        }
    }

    public static int init(Context context, PatronsConfig patronsConfig) {
        if (hasInit) {
            return 0;
        }
        int iInit = _Patrons.init(context, patronsConfig);
        hasInit = iInit == 0;
        return iInit;
    }

    public static long readVssSize() {
        return _Patrons.readVssSize();
    }

    public static boolean shrinkRegionSpace(int i12) {
        if (hasInit) {
            return _Patrons.shrinkRegionSpace(i12);
        }
        return false;
    }

    public static void toForeground() {
        if (hasInit) {
            _Patrons.toForeground();
        }
    }
}
