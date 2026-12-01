package com.taobao.process.interaction.utils.log;

import com.taobao.process.interaction.api.ILogger;
import com.taobao.process.interaction.common.PRProxy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PLogger {
    public static void d(String str, String str2) {
        ((ILogger) PRProxy.get(ILogger.class)).d(str, str2);
    }

    public static void e(String str, String str2, Throwable th2) {
        ((ILogger) PRProxy.get(ILogger.class)).e(str, str2, th2);
    }

    public static void w(String str, String str2) {
        ((ILogger) PRProxy.get(ILogger.class)).w(str, str2);
    }

    public static void e(String str, String str2) {
        ((ILogger) PRProxy.get(ILogger.class)).e(str, str2);
    }
}
