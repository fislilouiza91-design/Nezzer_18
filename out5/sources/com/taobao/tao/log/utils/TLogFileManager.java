package com.taobao.tao.log.utils;

import ag0.i;
import ah1.g;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.tlog.protocol.model.request.base.LogFeature;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.messagekit.core.Contants.Constant;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SuppressLint({"DefaultLocale"})
public class TLogFileManager {
    public static final String LOG_SUFFIX_DATA = ".data";
    public static final String LOG_SUFFIX_TLOG = ".tlog";
    private static final String TAG = "TLogFileManager";
    private static final String TLOG_DATA_DIR = "tdata_v";
    private static final String TLOG_DIR = "tlog_v";
    private static final String TLOG_MINI_LOG_FILE_DIR = "tmini_v";
    private static File cacheDir;
    private static File configDir;
    private static TLogFileObserver fileObserver;
    static AtomicBoolean isClearProcess = new AtomicBoolean(false);
    private static File logDir;
    private static String[] logSearchPath;
    static String logSuffix;
    private static File miniLogDir;
    private static File uploadDir;

    public static class LogFileInfo {
        long lastModify;
        String path;

        public LogFileInfo(String str, long j) {
            this.path = str;
            this.lastModify = j;
        }
    }

    public static int clearLogStorage(int i, int i2, Map<String, String> map) {
        String.format("Clear log storage. expected: %d, realSize:%d", Integer.valueOf(i), Integer.valueOf(i2));
        if (i < 0 || !isClearProcess.compareAndSet(false, true)) {
            return -1;
        }
        try {
            int iClearLogFiles = TLogNative.clearLogFiles(i);
            TLog.loge(TAG, "", String.format("Clear log storage. expected: %d, actual:%d", Integer.valueOf(i), Integer.valueOf(iClearLogFiles)));
            return iClearLogFiles;
        } catch (Exception unused) {
            return -1;
        } finally {
            isClearProcess.set(false);
        }
    }

    private static void deleteExpireFile(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.isDirectory() || !file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(LOG_SUFFIX_TLOG) && System.currentTimeMillis() - file2.lastModified() > ((long) TLogConfig.getMaxLogDays()) * 86400000) {
                file2.delete();
            }
        }
    }

    @NonNull
    public static List<String> getAllLogs(FilenameFilter filenameFilter) {
        ArrayList arrayList = new ArrayList();
        for (String str : logSearchPath) {
            List<String> logFileFromDir = getLogFileFromDir(str, filenameFilter);
            if (logFileFromDir != null) {
                arrayList.addAll(logFileFromDir);
            }
        }
        return arrayList;
    }

    public static File getConfigDir() {
        return configDir;
    }

    public static File getLogCacheDir() {
        return cacheDir;
    }

    public static File getLogFileDir() {
        return logDir;
    }

    @Nullable
    private static List<String> getLogFileFromDir(String str, @Nullable FilenameFilter filenameFilter) {
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        if (file.isDirectory() && file.exists()) {
            String[] list = file.list();
            if (list == null) {
                return null;
            }
            if (filenameFilter == null) {
                filenameFilter = new g(1);
            }
            for (String str2 : list) {
                if (filenameFilter.accept(file, str2)) {
                    arrayList.add(file.getAbsolutePath() + File.separator + str2);
                }
            }
        }
        return arrayList;
    }

    public static String getLogSuffix() {
        return logSuffix;
    }

    public static File getLogUploadDir() {
        return uploadDir;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    @Nullable
    public static List<String> getLogsByConfig(LogFeature[] logFeatureArr) {
        List<String> logsByDate;
        if (logFeatureArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (LogFeature logFeature : logFeatureArr) {
            long j = logFeature.startTime;
            if (j > 0) {
                long j2 = logFeature.endTime;
                if (j2 > j) {
                    logsByDate = getLogsByTime(j, j2);
                } else {
                    logsByDate = getLogsByDate(TLogUtils.getDays(logFeature.maxHistory.intValue()));
                }
            } else {
                logsByDate = getLogsByDate(TLogUtils.getDays(logFeature.maxHistory.intValue()));
            }
            if (logsByDate != null) {
                if (TextUtils.isEmpty(logFeature.appenderName)) {
                    arrayList.addAll(logsByDate);
                } else {
                    for (String str : logsByDate) {
                        if (str.startsWith(logFeature.appenderName + "_")) {
                            arrayList.add(str);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public static List<String> getLogsByDate(final String[] strArr) {
        if (strArr == null) {
            return null;
        }
        return getAllLogs(new FilenameFilter() { // from class: com.taobao.tao.log.utils.b
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return TLogFileManager.lambda$getLogsByDate$1(strArr, file, str);
            }
        });
    }

    @Nullable
    public static List<String> getLogsByTime(long j, long j2) {
        LogFileInfo logFileInfo;
        if (j < 0 || j2 < 0 || j > j2) {
            return null;
        }
        List<String> allLogs = getAllLogs();
        if (allLogs.isEmpty()) {
            return allLogs;
        }
        String day = TLogUtils.getDay(j);
        String day2 = TLogUtils.getDay(j2);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (String str : allLogs) {
            File file = new File(str);
            String name = file.getName();
            long jLastModified = file.lastModified();
            if (jLastModified < j || jLastModified > j2) {
                int iLastIndexOf = name.lastIndexOf("_");
                if (iLastIndexOf != -1) {
                    String strSubstring = name.substring(0, iLastIndexOf);
                    if (jLastModified < j && name.contains(day)) {
                        LogFileInfo logFileInfo2 = (LogFileInfo) map.get(strSubstring);
                        if (logFileInfo2 == null || logFileInfo2.lastModify < jLastModified) {
                            map.put(strSubstring, new LogFileInfo(str, jLastModified));
                        }
                    } else if (jLastModified > j2 && name.contains(day2) && ((logFileInfo = (LogFileInfo) map2.get(strSubstring)) == null || logFileInfo.lastModify > jLastModified)) {
                        map2.put(strSubstring, new LogFileInfo(str, jLastModified));
                    }
                }
            } else {
                arrayList.add(str);
            }
        }
        Iterator it = map2.values().iterator();
        while (it.hasNext()) {
            arrayList.add(((LogFileInfo) it.next()).path);
        }
        if (arrayList.isEmpty()) {
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                arrayList.add(((LogFileInfo) it2.next()).path);
            }
        }
        return arrayList;
    }

    public static File getMiniLogDir() {
        return miniLogDir;
    }

    @NonNull
    public static List<String> getTodayLogs() {
        return getLogsByDate(TLogUtils.getDay(System.currentTimeMillis()));
    }

    public static void init(@NonNull Context context) {
        String str;
        File file = new File(context.getFilesDir(), "tlog_config");
        configDir = file;
        if (!file.exists()) {
            configDir.mkdirs();
        }
        cacheDir = new File(context.getFilesDir(), TLOG_DIR + TLogConfig.getTlogFileVersion());
        if (TLogConfig.isUseSlice()) {
            str = TLOG_DATA_DIR + TLogConfig.getTlogFileVersion();
            logSuffix = LOG_SUFFIX_DATA;
        } else {
            str = TLOG_DIR + TLogConfig.getTlogFileVersion();
            logSuffix = LOG_SUFFIX_TLOG;
        }
        if (TLogConfig.isStoreLogOnInternal()) {
            logDir = context.getDir(str, 0);
        } else {
            try {
                logDir = context.getExternalFilesDir(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (logDir == null) {
                logDir = context.getDir(str, 0);
            }
        }
        miniLogDir = context.getDir(TLOG_MINI_LOG_FILE_DIR, 0);
        uploadDir = new File(logDir, Constant.Monitor.UPLOAD_RATE);
        TLogFileObserver tLogFileObserver = new TLogFileObserver(logDir.getAbsolutePath());
        fileObserver = tLogFileObserver;
        tLogFileObserver.startWatching();
        initTLogSearchPath(context);
        i.c("LogDir :", logDir.getAbsolutePath(), ", CacheDir: ", cacheDir.getAbsolutePath(), ", LogSuffix: ").append(logSuffix);
    }

    private static void initTLogSearchPath(@NonNull Context context) {
        final File externalFilesDir = context.getExternalFilesDir("tdata_v9");
        final File externalFilesDir2 = context.getExternalFilesDir("tlog_v9");
        final File dir = context.getDir("tdata_v9", 0);
        final File dir2 = context.getDir("tlog_v9", 0);
        TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tao.log.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                TLogFileManager.lambda$initTLogSearchPath$0(externalFilesDir2, dir2, externalFilesDir, dir);
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(dir.getAbsolutePath());
        arrayList.add(dir2.getAbsolutePath());
        if (externalFilesDir != null) {
            arrayList.add(externalFilesDir.getAbsolutePath());
        }
        if (externalFilesDir2 != null) {
            arrayList.add(externalFilesDir2.getAbsolutePath());
        }
        logSearchPath = (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getLogFileFromDir$2(File file, String str) {
        return str.contains(LOG_SUFFIX_TLOG) || str.contains(LOG_SUFFIX_DATA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getLogsByDate$1(String[] strArr, File file, String str) {
        for (String str2 : strArr) {
            if (str.contains("_" + str2 + LOG_SUFFIX_TLOG)) {
                return true;
            }
            if (str.contains("_" + str2 + LOG_SUFFIX_DATA)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initTLogSearchPath$0(File file, File file2, File file3, File file4) {
        if (TLogConfig.isUseSlice()) {
            deleteExpireFile(file);
            deleteExpireFile(file2);
        } else {
            deleteExpireFile(file3);
            deleteExpireFile(file4);
        }
        TLogUtils.deleteDir(uploadDir);
    }

    @NonNull
    public static List<String> getLogsByDate(@NonNull String str) {
        return getLogsByDate(new String[]{str});
    }

    @NonNull
    public static List<String> getAllLogs() {
        return getAllLogs(null);
    }
}
