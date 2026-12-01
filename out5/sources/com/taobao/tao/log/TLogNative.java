package com.taobao.tao.log;

import ag0.i;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.tlog.protocol.TLogSecret;
import com.taobao.tao.log.interceptor.TLogInterceptorManager;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.utils.Log;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogNative {
    private static final String TAG = "TLOG.TLogNative";
    private static final ConcurrentLinkedCache<XLoggerInfo> sInitCache = new ConcurrentLinkedCache<>();
    private static int pid = -1;
    private static volatile boolean sOpenSoSuccess = false;
    private static int initRet = 0;

    public static class XLoggerInfo {
        public LogCategory category;
        public LogLevel level;
        public String log;
        public String module;
        public long pid;
        public String tag;
        public long tid;
        public long ts;
    }

    @Deprecated
    public static native void addModuleFilter(String str, int i);

    public static native void appenderClose();

    public static native void appenderFlush(boolean z);

    public static void appenderFlushData(boolean z) {
        try {
            if (pid == Process.myPid()) {
                appenderFlush(z);
            }
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    public static void appenderOpen(int i, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z, int i2, int i3, boolean z2, long j3, long j4) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(str2);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            System.loadLibrary("c++_shared");
            System.loadLibrary("AliHALogEngine");
            int iInitNative = initNative(i, str, str2, str3, str4, str5, j * 1048576, TLogConfig.tlogFileVersion, j2 * 1024, z, i2, i3, z2, j3 * 1048576, j4 * 1048576, TLogConfig.pthreadStackSize, TLogConfig.zstdLibPath, TLogConfig.getMiniTlogBlocks());
            initRet = iInitNative;
            sOpenSoSuccess = iInitNative == 1;
            int iMyPid = Process.myPid();
            pid = iMyPid;
            String.format("Init TLOG at process %d result %d", Integer.valueOf(iMyPid), Integer.valueOf(initRet));
            if (sOpenSoSuccess) {
                return;
            }
            HashMap map = new HashMap();
            map.put(TLogEventConst.PARAM_ERR_MSG, String.valueOf(initRet));
            TLogEventHelper.event(TLogEventConst.UT_TLOG_INIT_ERR, map);
        } catch (Throwable th) {
            HashMap map2 = new HashMap();
            map2.put(TLogEventConst.PARAM_ERR_MSG, th.getMessage());
            TLogEventHelper.event(TLogEventConst.UT_TLOG_INIT_ERR, map2);
        }
    }

    @Deprecated
    public static native void cleanModuleFilter();

    public static native int clearLogFiles(int i);

    public static void eventForNative(String str, HashMap<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            TLogEventHelper.event(str, map);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static native int getLogLevel();

    public static String getRc4EncryptSecretyKeyValue() {
        try {
            return TLogSecret.getInstance().getRc4EncryptSecretValue(TLogConfig.mRandomSecret);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getRsaPublicKeyMd5Value() {
        return TLogSecret.getInstance().getRsaMd5Value();
    }

    public static String getSecurityKey() {
        String str = TLogConfig.mRandomSecret;
        return TextUtils.isEmpty(str) ? "t_remote_debugger" : str;
    }

    private static native int initNative(int i, String str, String str2, String str3, String str4, String str5, long j, int i2, long j2, boolean z, int i3, int i4, boolean z2, long j3, long j4, int i5, String str6, int i6);

    private static boolean isModuleEnabledForLevel(int i, String str) {
        if (TLogController.getInstance().getLogLevel("").getIndex() <= i) {
            return true;
        }
        LogLevel logLevel = TLogController.getInstance().getLogLevel(str);
        return logLevel != null && logLevel.getIndex() <= i;
    }

    public static boolean isSoOpen() {
        return sOpenSoSuccess;
    }

    @Deprecated
    public static native void setAppenderMode(int i);

    @Deprecated
    public static native void setConsoleLogOpen(boolean z);

    public static native void setLogLevel(int i);

    private static void writeCacheTLog() {
        if (sOpenSoSuccess) {
            ConcurrentLinkedCache<XLoggerInfo> concurrentLinkedCache = sInitCache;
            if (concurrentLinkedCache.size() > 0) {
                Iterator<XLoggerInfo> iteratorAndClear = concurrentLinkedCache.getIteratorAndClear();
                while (iteratorAndClear.hasNext()) {
                    XLoggerInfo next = iteratorAndClear.next();
                    TLogInterceptorManager.onWriteRawLog(next.tid, next.ts, next.level, next.category, next.module, next.tag, next.log);
                    if (!TLogConfig.isAppDebug && TLogConfig.isDebug) {
                        Log.toLogcat(next.level, next.module, next.tag, next.log);
                    }
                    if (next.category != LogCategory.CodeLog || isModuleEnabledForLevel(next.level.getIndex(), next.module)) {
                        if (next.pid != pid) {
                            String.format("在fork的进程%d, 写tlog (%d). Module=%s", Integer.valueOf(Process.myPid()), Integer.valueOf(pid), next.module);
                        } else if (TextUtils.isEmpty(next.log)) {
                            return;
                        } else {
                            try {
                                writeTLogNative(next.pid, next.tid, next.ts, next.category.getIndex(), next.level.getIndex(), next.module, next.tag, next.log);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
        }
    }

    public static void writeCodeLog(LogLevel logLevel, String str, String str2, String str3, boolean z, long j) {
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        if (TLogInitializer.getInstance().getInitState() != 2) {
            XLoggerInfo xLoggerInfo = new XLoggerInfo();
            xLoggerInfo.level = logLevel;
            xLoggerInfo.ts = z ? j : System.currentTimeMillis();
            xLoggerInfo.category = LogCategory.CodeLog;
            long jMyTid = TLogConfig.processID;
            xLoggerInfo.pid = jMyTid;
            if (!z) {
                jMyTid = Process.myTid();
            }
            xLoggerInfo.tid = jMyTid;
            xLoggerInfo.module = str;
            xLoggerInfo.tag = str2;
            xLoggerInfo.log = str3;
            sInitCache.add(xLoggerInfo);
            return;
        }
        writeCacheTLog();
        if (pid != Process.myPid()) {
            String.format("在fork的进程%d, 写CodeLog (%d). Module=%s", Integer.valueOf(Process.myPid()), Integer.valueOf(pid), str);
            return;
        }
        if (!sOpenSoSuccess) {
            String.format("[ERR:%d] [%s][%s] log.length=%s", Integer.valueOf(initRet), str, str2, Integer.valueOf(str3.length()));
            return;
        }
        if (z) {
            TLogInterceptorManager.onWriteRawLog(pid, j, logLevel, LogCategory.CodeLog, str, str2, str3);
        } else {
            TLogInterceptorManager.onWriteRawLog(logLevel, LogCategory.CodeLog, str, str2, str3);
        }
        try {
            if (isModuleEnabledForLevel(logLevel.getIndex(), str)) {
                writeTLogNative(pid, z ? pid : 0L, j, LogCategory.CodeLog.getIndex(), logLevel.getIndex(), str, str2, str3);
            }
        } catch (Throwable unused) {
        }
    }

    public static void writeLog(LogCategory logCategory, LogLevel logLevel, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        if (TLogInitializer.getInstance().getInitState() == 2) {
            writeCacheTLog();
            if (pid != Process.myPid()) {
                str4 = str;
                str5 = str2;
                str6 = str3;
                String.format("在fork的进程%d, 写tlog (%d). Module=%s", Integer.valueOf(Process.myPid()), Integer.valueOf(pid), str4);
            } else {
                if (!sOpenSoSuccess) {
                    String.format("[OTHER-ERR:%d] [%s][%s] %s", Integer.valueOf(initRet), str, str2, str3);
                    return;
                }
                try {
                    str4 = str;
                    str5 = str2;
                    str6 = str3;
                    try {
                        writeTLogNative(0L, 0L, 0L, logCategory.getIndex(), logLevel.getIndex(), str4, str5, str6);
                        TLogInterceptorManager.onWriteRawLog(logLevel, logCategory, str4, str5, str6);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    str4 = str;
                    str5 = str2;
                    str6 = str3;
                }
            }
        } else {
            str4 = str;
            str5 = str2;
            str6 = str3;
            XLoggerInfo xLoggerInfo = new XLoggerInfo();
            xLoggerInfo.level = LogLevel.E;
            xLoggerInfo.ts = System.currentTimeMillis();
            xLoggerInfo.category = logCategory;
            xLoggerInfo.module = str4;
            xLoggerInfo.tag = str5;
            xLoggerInfo.pid = TLogConfig.processID;
            xLoggerInfo.tid = Process.myTid();
            xLoggerInfo.log = str6;
            sInitCache.add(xLoggerInfo);
        }
        if (TLogInitializer.getInstance().isDebugable()) {
            Log.toLogcat(logLevel, str4, str5, str6);
        }
    }

    public static native int writeMiniTLogToFile(@NonNull String str);

    private static native void writeTLogNative(long j, long j2, long j3, int i, int i2, String str, String str2, String str3);

    public static void writeTraceLog(LogLevel logLevel, String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, String str8, int i, String str9, String str10) {
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        int i2;
        String str19;
        String str20;
        if (TextUtils.isEmpty(str6)) {
            return;
        }
        if (TLogInitializer.getInstance().getInitState() == 2) {
            writeCacheTLog();
            if (pid != Process.myPid()) {
                str11 = str;
                str12 = str2;
                str13 = str3;
                str14 = str4;
                str15 = str5;
                str16 = str6;
                str17 = str7;
                str18 = str8;
                i2 = i;
                str19 = str9;
                str20 = str10;
                String.format("在fork的进程%d, 写tlog (%d). Module=%s", Integer.valueOf(Process.myPid()), Integer.valueOf(pid), str11);
            } else {
                if (!sOpenSoSuccess) {
                    String.format("[TRACE-ERR:%d] [%s][%s] %s", Integer.valueOf(initRet), str, str2, str6);
                    return;
                }
                try {
                    try {
                        writeTraceLogNative(logLevel.getIndex(), str, str2, str3, str4, str5, j, str6, str7, str8, i, str9, str10);
                        str13 = str3;
                        str14 = str4;
                        str20 = str10;
                        str11 = str;
                        str19 = str9;
                        i2 = i;
                        str18 = str8;
                        str17 = str7;
                        str16 = str6;
                        str15 = str5;
                        str12 = str2;
                        try {
                            TLogInterceptorManager.onWriteTraceLog(logLevel, str, str2, str3, str4, str5, j, str6, str7, str8, i, str9, str10);
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        str13 = str3;
                        str14 = str4;
                        str20 = str10;
                        str11 = str;
                        str19 = str9;
                        i2 = i;
                        str18 = str8;
                        str17 = str7;
                        str16 = str6;
                        str15 = str5;
                        str12 = str2;
                    }
                } catch (Throwable unused3) {
                    str11 = str;
                    str12 = str2;
                    str13 = str3;
                    str14 = str4;
                    str15 = str5;
                    str16 = str6;
                    str17 = str7;
                    str18 = str8;
                    i2 = i;
                    str19 = str9;
                    str20 = str10;
                }
            }
        } else {
            str11 = str;
            str12 = str2;
            str13 = str3;
            str14 = str4;
            str15 = str5;
            str16 = str6;
            str17 = str7;
            str18 = str8;
            i2 = i;
            str19 = str9;
            str20 = str10;
            String str21 = str16 + TLogConstant.CONTENT_FIELD_SEPARATOR + i2 + TLogConstant.CONTENT_FIELD_SEPARATOR + str20 + TLogConstant.CONTENT_FIELD_SEPARATOR + str17 + TLogConstant.CONTENT_FIELD_SEPARATOR + str18 + TLogConstant.CONTENT_FIELD_SEPARATOR + j + TLogConstant.CONTENT_FIELD_SEPARATOR + str19 + TLogConstant.CONTENT_FIELD_SEPARATOR + str13 + TLogConstant.CONTENT_FIELD_SEPARATOR + str14 + TLogConstant.CONTENT_FIELD_SEPARATOR + str15;
            XLoggerInfo xLoggerInfo = new XLoggerInfo();
            xLoggerInfo.level = logLevel;
            xLoggerInfo.ts = System.currentTimeMillis();
            xLoggerInfo.category = LogCategory.TraceEventLog;
            xLoggerInfo.module = str11;
            xLoggerInfo.tag = str12;
            xLoggerInfo.log = str21;
            xLoggerInfo.pid = TLogConfig.processID;
            xLoggerInfo.tid = Process.myTid();
            sInitCache.add(xLoggerInfo);
        }
        if (!TLogInitializer.getInstance().isDebugable() || "empty".equals(str14)) {
            return;
        }
        StringBuilder sbC = i.c("event=", str16, ", ext=", str20, ", eventType=");
        sbC.append(i2);
        sbC.append(", eventCode=");
        sbC.append(str17);
        sbC.append(", codeMsg=");
        com.lazada.msg.ui.component.translationpanel.i.b(sbC, str18, ", sceneID=", str15, ", cntID=");
        com.lazada.msg.ui.component.translationpanel.i.b(sbC, str13, ", refID=", str14, ", bizCode=");
        sbC.append(str19);
        Log.toLogcat(logLevel, str11, str12, sbC.toString());
    }

    private static native void writeTraceLogNative(int i, String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, String str8, int i2, String str9, String str10);
}
