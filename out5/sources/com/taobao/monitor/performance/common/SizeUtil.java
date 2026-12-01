package com.taobao.monitor.performance.common;

import android.annotation.SuppressLint;
import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SizeUtil {
    @SuppressLint({"DefaultLocale"})
    public static String sizeValueToString(long j, StringBuilder sb) {
        String str;
        String str2;
        if (sb == null) {
            sb = new StringBuilder(32);
        }
        float f = j;
        if (f > 1000.0f) {
            f /= 1024.0f;
            str = "KB";
        } else {
            str = "";
        }
        if (f > 1000.0f) {
            f /= 1024.0f;
            str = "MB";
        }
        if (f > 1000.0f) {
            f /= 1024.0f;
            str = "GB";
        }
        if (f > 1000.0f) {
            f /= 1024.0f;
            str = "TB";
        }
        if (f > 1000.0f) {
            f /= 1024.0f;
            str = "PB";
        }
        if (f < 1.0f) {
            str2 = String.format("%.2f", Float.valueOf(f));
        } else if (f < 10.0f) {
            str2 = String.format("%.1f", Float.valueOf(f));
        } else {
            str2 = f < 100.0f ? String.format("%.0f", Float.valueOf(f)) : String.format("%.0f", Float.valueOf(f));
        }
        return a0.b(sb, str2, str);
    }
}
