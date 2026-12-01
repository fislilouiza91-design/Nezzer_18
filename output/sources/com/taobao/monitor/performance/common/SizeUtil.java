package com.taobao.monitor.performance.common;

import android.annotation.SuppressLint;
import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SizeUtil {
    @SuppressLint({"DefaultLocale"})
    public static String sizeValueToString(long j12, StringBuilder sb2) {
        String str;
        String str2;
        if (sb2 == null) {
            sb2 = new StringBuilder(32);
        }
        float f12 = j12;
        if (f12 > 1000.0f) {
            f12 /= 1024.0f;
            str = "KB";
        } else {
            str = "";
        }
        if (f12 > 1000.0f) {
            f12 /= 1024.0f;
            str = "MB";
        }
        if (f12 > 1000.0f) {
            f12 /= 1024.0f;
            str = "GB";
        }
        if (f12 > 1000.0f) {
            f12 /= 1024.0f;
            str = "TB";
        }
        if (f12 > 1000.0f) {
            f12 /= 1024.0f;
            str = "PB";
        }
        if (f12 < 1.0f) {
            str2 = String.format("%.2f", Float.valueOf(f12));
        } else if (f12 < 10.0f) {
            str2 = String.format("%.1f", Float.valueOf(f12));
        } else {
            str2 = f12 < 100.0f ? String.format("%.0f", Float.valueOf(f12)) : String.format("%.0f", Float.valueOf(f12));
        }
        return a0.b(sb2, str2, str);
    }
}
