package com.taobao.tao.log;

import androidx.annotation.Keep;
import com.taobao.tao.log.utils.TLogThreadPool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class TTraceLog {
    public static final int CLICK_EVENT = 1;
    public static final int COMMON_EVENT = 0;
    public static final String EVENT_CODE_OK = "0";
    public static final int NET_EVENT = 2;
    private static final String TAG = "TTraceLog";

    public static void debugEvent(String str, String str2, String str3, String str4, long j12, String str5, String str6, String str7, int i12, String str8, String str9) {
        eventInternal(LogLevel.D, str, str2, str3, str4, "", j12, str5, str6, str7, i12, str8, str9);
    }

    public static void event(String str, String str2, String str3, String str4, long j12, String str5, String str6, String str7, int i12, String str8, String str9) {
        eventInternal(LogLevel.I, str, str2, str3, str4, "", j12, str5, str6, str7, i12, str8, str9);
    }

    private static void eventInternal(final LogLevel logLevel, final String str, final String str2, final String str3, final String str4, final String str5, final long j12, final String str6, final String str7, final String str8, final int i12, final String str9, final String str10) {
        try {
            if (TLogConfig.isMainOptimize()) {
                TLogThreadPool.getInstance().logExecute(new Runnable() { // from class: com.taobao.tao.log.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLogNative.writeTraceLog(logLevel, str3, str4, str, str2, str5, j12, str6, str7, str8, i12, str9, str10);
                    }
                });
            } else {
                TLogNative.writeTraceLog(logLevel, str3, str4, str, str2, str5, j12, str6, str7, str8, i12, str9, str10);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static void debugEvent(String str, String str2, String str3, String str4, long j12, String str5, String str6, String str7, int i12, String str8) {
        debugEvent(str, str2, str3, str4, j12, str5, str6, str7, i12, "", str8);
    }

    public static void event(String str, String str2, String str3, String str4, long j12, String str5, String str6, String str7, int i12, String str8) {
        event(str, str2, str3, str4, j12, str5, str6, str7, i12, "", str8);
    }

    public static void debugEvent(String str, String str2, String str3, long j12, String str4, String str5, String str6, String str7) {
        debugEvent(str, str2, str3, "", j12, str4, str5, str6, 0, str7);
    }

    public static void event(String str, String str2, String str3, long j12, String str4, String str5, String str6, String str7) {
        event(str, str2, str3, "", j12, str4, str5, str6, 0, str7);
    }

    public static void event(LogLevel logLevel, String str, String str2, String str3, String str4, long j12, String str5, String str6, String str7, int i12, String str8, String str9) {
        eventInternal(logLevel, str, str2, str3, str4, "", j12, str5, str6, str7, i12, str8, str9);
    }
}
