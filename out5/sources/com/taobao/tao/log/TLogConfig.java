package com.taobao.tao.log;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.taobao.tao.log.utils.TLogFileManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogConfig {
    static final int DEFAULT_LOG_MAX_DAY = 7;
    private static final String TAG = "TLogConfig";
    static String appId = "";
    static String appVersion = "";
    static String appkey = "";
    static boolean isAppDebug = false;
    static boolean isDebug = false;
    static boolean isInnerUser = false;
    static boolean isUserSetBuffer = false;
    static String mRandomSecret = null;
    private static int miniTlogBlocks = 0;
    static String packageName = "";
    static String processName = "";
    static boolean threadPoolAnrOpt = false;
    static int tlogFileVersion = 9;
    static String ttid = "-";
    static String userNick = "";
    static String utdid = "bbbbbbbbbbbbbbbbb";
    static LogLevel logLevel = LogLevel.E;
    static boolean storeLogOnInternal = false;
    static String namePrefix = "TAOBAO";
    static long logCacheSize = 600;
    static int maxLogDays = 7;
    static boolean useSlice = true;
    static final long DEFAULT_SLICE_SIZE = 5;
    static long sliceSize = DEFAULT_SLICE_SIZE;
    static final long DEFAULT_SLICE_TOTAL_SIZE = 400;
    static long sliceTotalSize = DEFAULT_SLICE_TOTAL_SIZE;
    static final long DEFAULT_LOG_MAX_SIZE = 50;
    static long logMaxSize = DEFAULT_LOG_MAX_SIZE;
    static boolean useZstd = true;
    static int zstdLevel = 7;
    static String zstdLibPath = "";
    static int utConfigRate = TLogConstant.DEFAULT_STATISTICS_RATE;
    static int fileSizeRate = 2000;
    static boolean tlogScanUpload = true;
    static boolean isVersionUpdate = false;
    static int uploadSliceScope = 0;
    static boolean isInterceptEnable = false;
    static boolean isRealTimeLogEnable = false;
    static int pthreadStackSize = 0;
    static long mainThreadJavaID = 0;
    static long processID = Process.myPid();

    public static String dumpConfig() {
        return String.format("TLogVer: %s, Debuggable: %b, LogLevel: %s, CacheSize: %dK, LogMaxSize: %dM,UseSlice: %b, SliceSize: %dM, TotalSlice: %dM, SliceScope: %dH, MaxLogDay: %d, UseZstd: %b, ZstdLevel: %d, MainProcess: %b, CacheDir: %s, mainProcessOpt: %b, zstdPath: %s", Integer.valueOf(tlogFileVersion), Boolean.valueOf(isAppDebug || isDebug), logLevel.getName(), Long.valueOf(logCacheSize), Long.valueOf(logMaxSize), Boolean.valueOf(useSlice), Long.valueOf(sliceSize), Long.valueOf(sliceTotalSize), Integer.valueOf(uploadSliceScope), Integer.valueOf(maxLogDays), Boolean.valueOf(useZstd), Integer.valueOf(zstdLevel), Boolean.valueOf(isMainProcess()), TLogFileManager.getLogCacheDir().getAbsolutePath(), Boolean.valueOf(mainThreadJavaID != 0), zstdLibPath);
    }

    public static int getMaxLogDays() {
        return maxLogDays;
    }

    public static int getMiniTlogBlocks() {
        return miniTlogBlocks;
    }

    private static <T extends Comparable<T>> T getScopeValue(T t, T t2, T t3) {
        if (t3.compareTo(t) < 0) {
            return t;
        }
        return t3.compareTo(t2) > 0 ? t2 : t3;
    }

    public static int getTlogFileVersion() {
        return tlogFileVersion;
    }

    public static int getUploadSliceScope() {
        return uploadSliceScope * 3600000;
    }

    public static boolean isAppDebug() {
        return isAppDebug;
    }

    public static boolean isInnerUser() {
        return isInnerUser;
    }

    public static boolean isInterceptEnable() {
        return isInterceptEnable;
    }

    public static boolean isMainOptimize() {
        return Thread.currentThread().getId() == mainThreadJavaID;
    }

    public static boolean isMainProcess() {
        return TextUtils.equals(processName, packageName);
    }

    public static boolean isRealTimeLogEnable() {
        return isRealTimeLogEnable;
    }

    public static boolean isStoreLogOnInternal() {
        return storeLogOnInternal;
    }

    public static boolean isThreadPoolAnrOpt() {
        return threadPoolAnrOpt;
    }

    public static boolean isUseSlice() {
        return useSlice;
    }

    public static void load(Context context) {
        try {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            if (defaultSharedPreferences.contains(TLogConstant.REMOTE_DEBUGER_LOG_VERSION)) {
                String string = defaultSharedPreferences.getString(TLogConstant.REMOTE_DEBUGER_LOG_VERSION, null);
                isVersionUpdate = string == null || !string.equals(appVersion);
            } else {
                isVersionUpdate = true;
            }
            if (defaultSharedPreferences.contains(TLogConstant.REMOTE_DEBUGER_LOG_LEVEL) && !isVersionUpdate) {
                logLevel = TLogUtils.convertLogLevel(defaultSharedPreferences.getString(TLogConstant.REMOTE_DEBUGER_LOG_LEVEL, "ERROR"));
                TLogController.getInstance().updateLogLevel(logLevel);
            }
            if (defaultSharedPreferences.contains(TLogConstant.REMOTE_DEBUGER_LOG_MODULE) && !isVersionUpdate) {
                TLogController.getInstance().addModuleFilter(TLogUtils.makeModule(defaultSharedPreferences.getString(TLogConstant.REMOTE_DEBUGER_LOG_MODULE, null)));
            }
            if (defaultSharedPreferences.contains(TLogConstant.TLOG_IS_DEBUG)) {
                isDebug = defaultSharedPreferences.getBoolean(TLogConstant.TLOG_IS_DEBUG, false);
            }
            if (defaultSharedPreferences.contains(TLogConstant.TLOG_CONFIG_LOG_FILE_SIZE)) {
                logMaxSize = defaultSharedPreferences.getLong(TLogConstant.TLOG_CONFIG_LOG_FILE_SIZE, DEFAULT_LOG_MAX_SIZE);
            }
            if (defaultSharedPreferences.contains(TLogConstant.TLOG_STATISTICS_SAMPLE)) {
                utConfigRate = defaultSharedPreferences.getInt(TLogConstant.TLOG_STATISTICS_SAMPLE, TLogConstant.DEFAULT_STATISTICS_RATE);
            }
            if (defaultSharedPreferences.contains(TLogConstant.TLOG_FILE_STATISTICS_SAMPLE)) {
                fileSizeRate = defaultSharedPreferences.getInt(TLogConstant.TLOG_FILE_STATISTICS_SAMPLE, 2000);
            }
            if (!isUserSetBuffer && defaultSharedPreferences.contains(TLogConstant.TLOG_BUFFER_SIZE)) {
                logCacheSize = defaultSharedPreferences.getLong(TLogConstant.TLOG_BUFFER_SIZE, 600L);
            }
            if (defaultSharedPreferences.contains(TLogConstant.TLOG_SCAN_UPLOAD)) {
                tlogScanUpload = defaultSharedPreferences.getBoolean(TLogConstant.TLOG_SCAN_UPLOAD, true);
            }
            if (defaultSharedPreferences.contains(TLogConstant.TLOG_USE_ZSTD)) {
                useZstd = defaultSharedPreferences.getBoolean(TLogConstant.TLOG_USE_ZSTD, true);
            }
            if (defaultSharedPreferences.contains(TLogConstant.TLOG_SLICE_CONFIG)) {
                String string2 = defaultSharedPreferences.getString(TLogConstant.TLOG_SLICE_CONFIG, "");
                if (!TextUtils.isEmpty(string2)) {
                    String[] strArrSplit = string2.split(":");
                    if (strArrSplit.length == 5) {
                        try {
                            useSlice = Boolean.parseBoolean(strArrSplit[0]);
                            sliceSize = Integer.parseInt(strArrSplit[1]);
                            sliceTotalSize = Integer.parseInt(strArrSplit[2]);
                            maxLogDays = Integer.parseInt(strArrSplit[3]);
                            uploadSliceScope = Integer.parseInt(strArrSplit[4]);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (defaultSharedPreferences.getBoolean(TLogConstant.TLOG_MAIN_OPT, true)) {
                mainThreadJavaID = Looper.getMainLooper().getThread().getId();
                TLog.loge(TAG, "", "main opt is enable. mainThreadJavaID=" + mainThreadJavaID);
            }
            threadPoolAnrOpt = defaultSharedPreferences.getBoolean(TLogConstant.TLOG_THREADPOOL_ANR_OPT, false);
            miniTlogBlocks = defaultSharedPreferences.getInt(TLogConstant.TLOG_MINI_BLOCKS, 0);
            logMaxSize = ((Long) getScopeValue(Long.valueOf(DEFAULT_SLICE_SIZE), 100L, Long.valueOf(logMaxSize))).longValue();
            logCacheSize = ((Long) getScopeValue(100L, 3000L, Long.valueOf(logCacheSize))).longValue();
            sliceSize = ((Long) getScopeValue(2L, Long.valueOf(logMaxSize), Long.valueOf(sliceSize))).longValue();
            sliceTotalSize = ((Long) getScopeValue(10L, 1000L, Long.valueOf(sliceTotalSize))).longValue();
            maxLogDays = ((Integer) getScopeValue(1, 30, Integer.valueOf(maxLogDays))).intValue();
            uploadSliceScope = ((Integer) getScopeValue(1, 24, Integer.valueOf(uploadSliceScope))).intValue();
            isInnerUser = TLogUtils.isInnerUser(context);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
