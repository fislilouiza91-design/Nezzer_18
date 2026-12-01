package com.taobao.downloader.util;

import aq0.a0;
import com.taobao.analysis.v3.Constants;
import com.taobao.downloader.Configuration;
import com.taobao.downloader.adpater.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Dlog {
    private static String preTag = "DLoader.";

    private static String buildLogMsg(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        if (objArr != null) {
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i13 >= objArr.length) {
                    break;
                }
                sb2.append(" ");
                sb2.append(formatKv(objArr[i12], objArr[i13]));
                i12 += 2;
            }
            if (i12 == objArr.length - 1) {
                sb2.append(" ");
                sb2.append(objArr[i12]);
            }
        }
        return sb2.toString();
    }

    private static String buildLogTag(String str) {
        return a0.b(new StringBuilder(), preTag, str);
    }

    public static void d(String str, String str2, Object... objArr) {
        if (Configuration.logDebugEnabled) {
            Logger logger = Configuration.logger;
            if (logger != null) {
                logger.debug(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        Logger logger = Configuration.logger;
        if (logger != null) {
            logger.error(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            buildLogTag(str);
            buildLogMsg(str2, objArr);
        }
    }

    private static String formatKv(Object obj, Object obj2) {
        StringBuilder sb2 = new StringBuilder();
        if (obj == null) {
            obj = "";
        }
        sb2.append(obj);
        sb2.append(Constants.Symbol.COLON);
        if (obj2 == null) {
            obj2 = "";
        }
        sb2.append(obj2);
        return sb2.toString();
    }

    public static void i(String str, String str2, Object... objArr) {
        if (Configuration.logDebugEnabled) {
            Logger logger = Configuration.logger;
            if (logger != null) {
                logger.info(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        Logger logger = Configuration.logger;
        if (logger != null) {
            logger.warn(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            buildLogTag(str);
            buildLogMsg(str2, objArr);
        }
    }

    public static void e(String str, String str2, Throwable th2, Object... objArr) {
        Logger logger = Configuration.logger;
        if (logger != null) {
            logger.error(buildLogTag(str), buildLogMsg(str2, objArr), th2);
        } else {
            buildLogTag(str);
        }
    }
}
