package com.taobao.metrickit.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StackUtil {
    public static String callerClass() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        return stackTrace.length >= 5 ? stackTrace[4].getClassName() : "";
    }

    public static String inferCaller() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuilder sb2 = new StringBuilder(100);
        if (stackTrace.length >= 5) {
            sb2.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            sb2.append(" | ");
            sb2.append(Thread.currentThread().getName());
            sb2.append(" | ");
            sb2.append(stackTrace[4].getClassName());
            sb2.append('(');
            sb2.append(stackTrace[4].getMethodName());
            sb2.append(':');
            sb2.append(stackTrace[4].getLineNumber());
            sb2.append(')');
        }
        return sb2.toString();
    }
}
