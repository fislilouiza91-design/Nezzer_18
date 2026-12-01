package com.taobao.android.tcrash.report;

import com.google.android.play.core.splitinstall.internal.i0;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.tcrash.config.TCrashEnv;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TCrashReport {
    private final File mFile;
    private final String mReportType;

    public static class Helper {
        public static final String _BUILD = "";
        public static final String _JAVA_VERSION = "";
        public static final String _MAGIC = "CrashSDK";
        public static final String _NATIVE_VERSION = "160509105620";
        public static final String _TARGET = "beta";
        public static final String _VERSION = "3.3.0.0";

        public static String buildReportName(TCrashEnv tCrashEnv, String str, String str2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            return "CrashSDK_3.3.0.0__df_df_df_" + tCrashEnv.getString(Constants.APP_KEY, ConnectionServiceManager.TYPE_NONE) + "_" + replaceUnderscore(tCrashEnv.getString(Constants.APP_VERSION, "1.0.0")) + "_" + jCurrentTimeMillis + "_" + hl.a.d(jCurrentTimeMillis) + "_" + i0.c(replaceUnderscore(str2), "df") + "_" + str + ".log";
        }

        private static String replaceUnderscore(String str) {
            return str != null ? str.replace("_", "&#95;") : "";
        }
    }

    public TCrashReport(File file, String str) {
        this.mFile = file;
        this.mReportType = str;
    }

    public File getFile() {
        return this.mFile;
    }

    public String getReportType() {
        return this.mReportType;
    }
}
