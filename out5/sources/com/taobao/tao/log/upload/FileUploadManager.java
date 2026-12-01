package com.taobao.tao.log.upload;

import ag0.i;
import android.os.SystemClock;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.alibaba.fastjson.JSON;
import com.taobao.android.tlog.protocol.utils.RandomIdUtils;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogConfig;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.monitor.TLogMonitor;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadFileType;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.task.ApplyTokenRequestTask;
import com.taobao.tao.log.task.ApplyUploadFileRequestTask;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.log.utils.TLogMultiProcessTool;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FileUploadManager {
    public static final int FLAG_NEED_WIFI = 2;
    public static final int FLAG_NO_RETRY = 1;
    public static final int FLAG_ORIGIN_FILE = 4;
    public static final int FLAG_ORIGIN_WITH_WIFI = 6;
    public static final int FLAG_ORIGIN_WITH_WIFI_NO_RETRY = 7;
    private static final String MODULE = "TLOG";
    private static final String TAG = "FileUploadManager";
    private static final Map<String, TLogEventHelper.UploadEventInfo> maps = new ConcurrentHashMap();

    public static void checkFailedUpload() {
        TLog.logd("TLOG", TAG, "checkFailedUpload");
        File[] fileArrListFiles = TLogFileManager.getConfigDir().listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.isDirectory()) {
                try {
                    TLog.logd("TLOG", TAG, "Handle retry file: " + file.getName());
                    if (maps.containsKey(file.getName())) {
                        TLog.loge("TLOG", TAG, "Ignore the new upload task: " + file.getName());
                    } else {
                        String str = TLogUtils.read(file.getAbsolutePath());
                        if (!TextUtils.isEmpty(str)) {
                            TLogEventHelper.UploadEventInfo uploadEventInfo = (TLogEventHelper.UploadEventInfo) JSON.parseObject(str, TLogEventHelper.UploadEventInfo.class);
                            if (uploadEventInfo == null || System.currentTimeMillis() - uploadEventInfo.requestTime >= 172800000) {
                                TLog.logd("TLOG", TAG, "Delete retry file: " + file.getName());
                                file.delete();
                            } else {
                                TLogEventHelper.uploadRetryEvent(uploadEventInfo);
                                if (uploadEventInfo.reason == UploadReason.LOCAL_PUSH || uploadEventInfo.fileType == UploadFileType.UDF) {
                                    TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, uploadEventInfo.sessionID, "[PUSH Failed Retry] Retry to upload : " + uploadEventInfo.bizCode);
                                    ApplyUploadFileRequestTask.execute(uploadEventInfo.sessionID, uploadEventInfo.reason, uploadEventInfo.fileList, uploadEventInfo.fileType, uploadEventInfo.bizType, uploadEventInfo.bizCode, uploadEventInfo.extraInfo, null, true, uploadEventInfo.flag);
                                } else {
                                    TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, uploadEventInfo.uploadID, "[PULL Failed Retry] Retry to upload");
                                    ApplyTokenRequestTask.execute(null, uploadEventInfo.uploadID, uploadEventInfo.fileList, uploadEventInfo.fileType, null, true);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    file.delete();
                }
            }
        }
    }

    public static synchronized TLogEventHelper.UploadEventInfo getUploadInfo(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Map<String, TLogEventHelper.UploadEventInfo> map = maps;
                if (map.containsKey(str)) {
                    return map.get(str);
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new TLogEventHelper.UploadEventInfo();
    }

    public static synchronized void removeUploadInfo(String str) {
        try {
            maps.remove(str);
            File file = new File(TLogFileManager.getConfigDir(), str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    private static void saveToFile(TLogEventHelper.UploadEventInfo uploadEventInfo) {
        try {
            File file = new File(TLogFileManager.getConfigDir(), uploadEventInfo.sessionID);
            if (file.exists()) {
                return;
            }
            TLogUtils.write(file.getAbsolutePath(), JSON.toJSONString(uploadEventInfo));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized void saveUploadInfo(String str, TLogEventHelper.UploadEventInfo uploadEventInfo) {
        try {
            if (!TextUtils.isEmpty(str)) {
                maps.put(str, uploadEventInfo);
                if ((uploadEventInfo.flag & 1) == 0) {
                    saveToFile(uploadEventInfo);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void uploadCurrentLog(String str, String str2, Map<String, String> map, FileUploadListener fileUploadListener) {
        if (!TLogConfig.isUseSlice() || TLogConfig.getUploadSliceScope() <= 0) {
            uploadTodayTLogFile(str, str2, map, fileUploadListener);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            uploadTLogFileByTime(jCurrentTimeMillis - ((long) TLogConfig.getUploadSliceScope()), jCurrentTimeMillis, str, str2, map, fileUploadListener);
        }
    }

    public static boolean uploadFileByPath(String str, UploadReason uploadReason, List<String> list, UploadFileType uploadFileType, String str2, String str3, Map<String, String> map, FileUploadListener fileUploadListener) {
        return uploadFileByPath(str, uploadReason, list, uploadFileType, str2, str3, map, fileUploadListener, 0);
    }

    @WorkerThread
    public static void uploadMiniTLogFile(@NonNull String str, @NonNull String str2, @NonNull Map<String, String> map, @NonNull FileUploadListener fileUploadListener) {
        if (TLogConfig.getMiniTlogBlocks() == 0) {
            TLog.loge("TLOG", TAG, "Failed to uploadMiniTLogFile, miniTlogBlocks == 0");
            fileUploadListener.onError("", ErrorCode.MINI_TLOG_BLOCK_ERROR.getValue(), "miniTlogBlocks == 0");
            return;
        }
        String randomId = RandomIdUtils.getRandomId();
        TLogNative.appenderFlushData(true);
        File miniLogDir = TLogFileManager.getMiniLogDir();
        StringBuilder sbB = v.b(str2, "_minitlog_");
        sbB.append(SystemClock.elapsedRealtime());
        sbB.append(".mtlog");
        String absolutePath = new File(miniLogDir, sbB.toString()).getAbsolutePath();
        TLogUtils.realCleanDir(miniLogDir);
        int iWriteMiniTLogToFile = TLogNative.writeMiniTLogToFile(absolutePath);
        if (iWriteMiniTLogToFile == 0) {
            uploadFileByPath(randomId, UploadReason.LOCAL_PUSH, Collections.singletonList(absolutePath), UploadFileType.LOG, str, str2, map, fileUploadListener);
            return;
        }
        TLog.loge("TLOG", TAG, "Failed to uploadMiniTLogFile, TLogNative.writeMiniTLogToFile ret=" + iWriteMiniTLogToFile);
        fileUploadListener.onError(absolutePath, ErrorCode.MINI_TLOG_WRITE_FAILED.getValue(), "writeMiniTLogToFile ret = " + iWriteMiniTLogToFile);
    }

    public static void uploadTLogFile(String str, String[] strArr, long j, long j2, String str2, String str3, Map<String, String> map, FileUploadListener fileUploadListener) {
        List<String> logsByTime;
        if (TextUtils.isEmpty(str)) {
            str = RandomIdUtils.getRandomId();
        }
        TLogMultiProcessTool.notifyProcessFlushLog();
        TLogNative.appenderFlushData(false);
        if (strArr != null) {
            logsByTime = TLogFileManager.getLogsByDate(strArr);
        } else {
            logsByTime = (j <= 0 || j2 <= 0) ? null : TLogFileManager.getLogsByTime(j, j2);
        }
        if (logsByTime == null || logsByTime.isEmpty()) {
            TLogNative.appenderFlushData(true);
            if (strArr != null) {
                logsByTime = TLogFileManager.getLogsByDate(strArr);
            } else if (j > 0 && j2 > 0) {
                logsByTime = TLogFileManager.getLogsByTime(j, j2);
            }
        }
        uploadFileByPath(str, UploadReason.LOCAL_PUSH, logsByTime, UploadFileType.LOG, str2, str3, map, fileUploadListener);
    }

    public static void uploadTLogFileByDays(String[] strArr, String str, String str2, Map<String, String> map, FileUploadListener fileUploadListener) {
        uploadTLogFile(null, strArr, -1L, -1L, str, str2, map, fileUploadListener);
    }

    public static void uploadTLogFileByTime(long j, long j2, String str, String str2, Map<String, String> map, FileUploadListener fileUploadListener) {
        uploadTLogFile(null, null, j, j2, str, str2, map, fileUploadListener);
    }

    public static void uploadTodayTLogFile(String str, String str2, Map<String, String> map, FileUploadListener fileUploadListener) {
        uploadTLogFileByDays(TLogUtils.getDays(1), str, str2, map, fileUploadListener);
    }

    public static boolean uploadUDFFile(File file, String str, String str2, Map<String, String> map, FileUploadListener fileUploadListener) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(file.getAbsolutePath());
        return uploadUDFFile(arrayList, str, str2, map, fileUploadListener, 7);
    }

    public static boolean uploadFileByPath(String str, UploadReason uploadReason, List<String> list, UploadFileType uploadFileType, String str2, String str3, Map<String, String> map, FileUploadListener fileUploadListener, int i) {
        String value;
        String str4;
        UploadStage uploadStage = UploadStage.STAGE_REQ;
        TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_REQ, uploadFileType, uploadReason, str2, str3, str);
        TLogMonitor tLogMonitor = TLogInitializer.getInstance().gettLogMonitor();
        String str5 = TLogStage.MSG_LOG_UPLOAD;
        String value2 = uploadReason.getValue();
        String name = uploadFileType.getName();
        String string = map == null ? "null" : map.toString();
        StringBuilder sbC = i.c("[FILE_UPLOAD]: Upload reason:", value2, ", fileType:", name, ", bizType:");
        com.lazada.msg.ui.component.translationpanel.i.b(sbC, str2, ", bizCode:", str3, ", extra:");
        sbC.append(string);
        tLogMonitor.stageInfo(str5, str, sbC.toString());
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || "exception".equalsIgnoreCase(str2)) {
            String value3 = ErrorCode.BIZ_ERROR.getValue();
            TLogEventHelper.uploadFailEvent(uploadFileType, uploadReason, str2, str3, uploadStage, value3, "[FILE_UPLOAD] Invalid biz info.", str);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, str, "[FILE_UPLOAD] Invalid biz info.");
            if (fileUploadListener != null) {
                fileUploadListener.onError("", value3, "[FILE_UPLOAD] Invalid biz info.");
            }
            return false;
        }
        if (list != null && !list.isEmpty()) {
            ApplyUploadFileRequestTask.execute(str, uploadReason, list, uploadFileType, str2, str3, map, fileUploadListener, false, i);
            return true;
        }
        if (TLogNative.isSoOpen()) {
            value = ErrorCode.UPLOAD_NO_FILE.getValue();
            str4 = "[FILE_UPLOAD] The file list is empty.";
        } else {
            value = ErrorCode.TLOG_INIT_ERROR.getValue();
            str4 = "[FILE_UPLOAD] TLog Init failed.";
        }
        String str6 = value;
        String str7 = str4;
        TLogEventHelper.uploadFailEvent(uploadFileType, uploadReason, str2, str3, uploadStage, str6, str7, str);
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, str, str7);
        if (fileUploadListener != null) {
            fileUploadListener.onError("", str6, str7);
        }
        return false;
    }

    public static boolean uploadUDFFile(List<String> list, String str, String str2, Map<String, String> map, FileUploadListener fileUploadListener, int i) {
        return uploadUDFFile(RandomIdUtils.getRandomId(), list, str, str2, map, fileUploadListener, i, UploadFileType.UDF);
    }

    public static boolean uploadUDFFile(List<String> list, String str, String str2, Map<String, String> map, FileUploadListener fileUploadListener, int i, UploadFileType uploadFileType) {
        return uploadUDFFile(RandomIdUtils.getRandomId(), list, str, str2, map, fileUploadListener, i, uploadFileType);
    }

    public static boolean uploadUDFFile(String str, List<String> list, String str2, String str3, Map<String, String> map, FileUploadListener fileUploadListener, int i, UploadFileType uploadFileType) {
        return uploadFileByPath(str, UploadReason.LOCAL_PUSH, list, uploadFileType, str2, str3, map, fileUploadListener, i);
    }
}
