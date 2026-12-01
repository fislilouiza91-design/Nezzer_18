package com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class SCLogCatUtil {
    public static final void debug(String str, String str2) {
        getSCLog().debug("WS_" + str, str2);
    }

    public static final void error(String str, String str2) {
        getSCLog().error("WS_" + str, str2);
    }

    private static SCLogCatInterface getSCLog() {
        return SCLogCatFactory.getSCLog();
    }

    public static final void info(String str, String str2) {
        getSCLog().info("WS_" + str, str2);
    }

    public static final void printError(String str, Throwable th2) {
        getSCLog().printError("WS_" + str, th2);
    }

    public static final void printInfo(String str, String str2) {
        getSCLog().printInfo("WS_" + str, str2);
    }

    public static final void verbose(String str, String str2) {
        getSCLog().verbose("WS_" + str, str2);
    }

    public static final void warn(String str, String str2) {
        getSCLog().warn("WS_" + str, str2);
    }

    public static final void error(String str, Throwable th2) {
        getSCLog().error("WS_" + str, th2);
    }

    public static final void warn(String str, Throwable th2) {
        getSCLog().warn("WS_" + str, th2);
    }

    public static final void error(String str, String str2, Throwable th2) {
        getSCLog().error("WS_" + str, str2, th2);
    }

    public static final void warn(String str, String str2, Throwable th2) {
        getSCLog().warn("WS_" + str, str2, th2);
    }
}
