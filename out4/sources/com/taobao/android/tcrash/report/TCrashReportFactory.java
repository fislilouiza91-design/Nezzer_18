package com.taobao.android.tcrash.report;

import com.taobao.android.tcrash.annotation.FileType;
import com.taobao.android.tcrash.log.Logger;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TCrashReportFactory {
    public static TCrashReport create(File file, String str) {
        return new TCrashReport(file, str);
    }

    public static TCrashReport create(File file) {
        String name = file.getName();
        if (name.endsWith("java.log")) {
            return new TCrashReport(file, FileType.CRASH_JAVA);
        }
        if (name.endsWith("anr.log")) {
            return new TCrashReport(file, FileType.ANR);
        }
        if (name.endsWith("native.log")) {
            return new TCrashReport(file, "native");
        }
        if (name.endsWith("jni.log")) {
            return new TCrashReport(file, "native");
        }
        Logger.e("TCrashReportFactory", "not support file", file.getAbsolutePath());
        return null;
    }
}
