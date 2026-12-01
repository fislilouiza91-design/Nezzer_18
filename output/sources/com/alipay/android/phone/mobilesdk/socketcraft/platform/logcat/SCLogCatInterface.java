package com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface SCLogCatInterface {
    void debug(String str, String str2);

    void error(String str, String str2);

    void error(String str, String str2, Throwable th2);

    void error(String str, Throwable th2);

    void info(String str, String str2);

    void printError(String str, Throwable th2);

    void printInfo(String str, String str2);

    void verbose(String str, String str2);

    void warn(String str, String str2);

    void warn(String str, String str2, Throwable th2);

    void warn(String str, Throwable th2);
}
