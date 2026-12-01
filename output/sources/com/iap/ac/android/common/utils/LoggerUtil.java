package com.iap.ac.android.common.utils;

import android.taobao.windvane.extra.uc.v;
import android.util.Log;
import android.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LoggerUtil {
    public static Pair<String, String> backTrackInvoker() {
        return backTrackInvoker(2);
    }

    public static String stackTraceToString(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace == null) {
            return "";
        }
        StringBuilder sbB = v.b(str, "-StackTrace:");
        for (StackTraceElement stackTraceElement : stackTrace) {
            sbB.append("###\tat ");
            sbB.append(stackTraceElement);
        }
        sbB.append("###");
        return sbB.toString();
    }

    public static String throwableToString(Throwable th2) {
        return Log.getStackTraceString(th2);
    }

    public static Pair<String, String> backTrackInvoker(int i12) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace == null) {
            return Pair.create("", "");
        }
        if (i12 < 1) {
            i12 = 1;
        }
        int length = i12 + 3;
        if (length >= stackTrace.length) {
            length = stackTrace.length - 1;
        }
        StackTraceElement stackTraceElement = stackTrace[length];
        return stackTraceElement == null ? Pair.create("", "") : Pair.create(stackTraceElement.getClassName(), stackTraceElement.getMethodName());
    }
}
