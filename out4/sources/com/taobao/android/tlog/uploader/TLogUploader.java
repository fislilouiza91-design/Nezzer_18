package com.taobao.android.tlog.uploader;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.taobao.android.tlog.protocol.Constants;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.LogUploader;
import com.taobao.tao.log.upload.UploaderInfo;
import com.taobao.tao.log.upload.UploaderParam;
import hu1.b;
import hu1.e;
import hu1.g;
import hu1.h;
import hu1.i;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import su1.a;
import su1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TLogUploader implements LogUploader {
    private static final String TAG = "TLogUploader.arup";
    private static final String UT_TLOG_ARUP_CANCEL = "ut_tlog_arup_cancel";
    private static final String UT_TLOG_ARUP_ERR = "ut_tlog_arup_err";
    private static final String UT_TLOG_ARUP_REQUEST = "ut_tlog_arup_request";
    private static final String UT_TLOG_ARUP_START = "ut_tlog_arup_start";
    private static final String UT_TLOG_ARUP_SUCCESS = "ut_tlog_arup_success";
    private g mTask;
    private e mUploadManager;
    private Map<String, Object> metaInfo;

    public static class UploadTask implements g {
        public String bizType;
        public String filePath;
        public String fileType;
        public Map<String, String> metaInfo;
        public String originPath;
        public long startTime;
        public String fileSize = "";
        public String sessionID = "";

        public String getBizType() {
            return this.bizType;
        }

        public String getFilePath() {
            return this.filePath;
        }

        public String getFileType() {
            return this.fileType;
        }

        public Map<String, String> getMetaInfo() {
            return this.metaInfo;
        }
    }

    public void cancel() {
        e eVar;
        g gVar = this.mTask;
        if (gVar == null || (eVar = this.mUploadManager) == null) {
            return;
        }
        eVar.c(gVar);
    }

    public UploaderInfo getUploadInfo() {
        UploaderInfo uploaderInfo = new UploaderInfo();
        uploaderInfo.type = "arup";
        return uploaderInfo;
    }

    public void setMetaInfo(Map<String, Object> map) {
        this.metaInfo = map;
    }

    public void startUpload(UploaderParam uploaderParam, String str, FileUploadListener fileUploadListener) {
        String str2;
        File fileCopyFile;
        File file = new File(str);
        HashMap map = new HashMap();
        map.put(Constants.KEY_FILE_NAME, file.getName());
        map.put("fileSize", String.valueOf(file.length()));
        map.put("uploadID", uploaderParam.sessionId);
        map.put("taskID", uploaderParam.sessionId);
        TLogEventHelper.event(UT_TLOG_ARUP_REQUEST, map);
        Map map2 = uploaderParam.params;
        if (map2 == null) {
            String value = ErrorCode.DATA_EMPTY.getValue();
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, "[ARUP Uploader] UploaderParam is null");
            TLogEventHelper.errorEvent(UT_TLOG_ARUP_ERR, value, "[ARUP Uploader] UploaderParam is null", map);
            if (fileUploadListener != null) {
                fileUploadListener.onError(str, value, "[ARUP Uploader] UploaderParam is null");
                return;
            }
            return;
        }
        Context context = uploaderParam.context;
        final String str3 = uploaderParam.appVersion;
        final String str4 = uploaderParam.appKey;
        String str5 = (String) map2.get("arupBizType");
        String str6 = (String) uploaderParam.params.get("ossObjectKey");
        if (str5 == null || str6 == null) {
            String value2 = ErrorCode.DATA_EMPTY.getValue();
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, "[ARUP Uploader] BizType os ObjectKey is null");
            TLogEventHelper.errorEvent(UT_TLOG_ARUP_ERR, value2, "[ARUP Uploader] BizType os ObjectKey is null", map);
            if (fileUploadListener != null) {
                fileUploadListener.onError(str, value2, "[ARUP Uploader] BizType os ObjectKey is null");
                return;
            }
            return;
        }
        e eVarA = i.a();
        this.mUploadManager = eVarA;
        if (!eVarA.isInitialized()) {
            this.mUploadManager.a(context, new a(context, new c(context) { // from class: com.taobao.android.tlog.uploader.TLogUploader.1
                public String getAppKey() {
                    return str4;
                }

                public String getAppVersion() {
                    return str3;
                }

                public int getEnvironment() {
                    return 0;
                }
            }));
        }
        UploadTask uploadTask = new UploadTask();
        uploadTask.sessionID = uploaderParam.sessionId;
        uploadTask.bizType = str5;
        uploadTask.fileType = ".log";
        if (uploadTask.metaInfo == null) {
            uploadTask.metaInfo = new HashMap();
        }
        if (this.metaInfo != null) {
            HashMap map3 = new HashMap();
            map3.put("action", JSON.toJSON(this.metaInfo).toString());
            uploadTask.metaInfo.putAll(map3);
        }
        uploadTask.metaInfo.put("arupBizType", str5);
        uploadTask.metaInfo.put("ossObjectKey", str6);
        try {
            if (TextUtils.isEmpty(uploaderParam.logFilePathTmp)) {
                fileCopyFile = null;
            } else {
                File file2 = new File(uploaderParam.logFilePathTmp);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                fileCopyFile = TLogFileUtils.copyFile(file, new File(file2, file.getName()));
            }
            if (fileCopyFile == null || !fileCopyFile.exists()) {
                uploadTask.filePath = str;
                uploadTask.fileSize = String.valueOf(file.length());
            } else {
                String.format("Copy to %s, length=%d", fileCopyFile.getAbsolutePath(), Long.valueOf(fileCopyFile.length()));
                uploadTask.filePath = fileCopyFile.getAbsolutePath();
                uploadTask.fileSize = String.valueOf(fileCopyFile.length());
            }
            uploadTask.originPath = str;
            uploadTask.startTime = System.currentTimeMillis();
            this.mTask = uploadTask;
            map.put("fileSize", uploadTask.fileSize);
            TLogEventHelper.event(UT_TLOG_ARUP_START, map);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, "[ARUP Uploader] Upload file：" + uploadTask.filePath + ", Size: " + uploadTask.fileSize);
            if (this.mUploadManager.d(this.mTask, new TaskListenerImp(fileUploadListener), (Handler) null)) {
                return;
            }
            String value3 = ErrorCode.NET_ERROR.getValue();
            str2 = UT_TLOG_ARUP_ERR;
            try {
                TLogEventHelper.errorEvent(str2, value3, "[ARUP Uploader] Invoke uploadAsync failed!", map);
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, "[ARUP Uploader] Invoke uploadAsync failed!");
                if (fileUploadListener != null) {
                    fileUploadListener.onError(str, value3, "[ARUP Uploader] Invoke uploadAsync failed!");
                    return;
                }
                return;
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            str2 = UT_TLOG_ARUP_ERR;
        }
        String value4 = ErrorCode.CODE_EXC.getValue();
        String str7 = "[ARUP Uploader] Exception: " + e.toString();
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploaderParam.sessionId, e);
        TLogEventHelper.errorEvent(str2, value4, str7, map);
        if (fileUploadListener != null) {
            fileUploadListener.onError(str, value4, str7);
        }
    }

    public static class TaskListenerImp implements b {
        FileUploadListener listener;

        public TaskListenerImp(FileUploadListener fileUploadListener) {
            this.listener = fileUploadListener;
        }

        public void onCancel(g gVar) {
            HashMap map = new HashMap();
            map.put(Constants.KEY_FILE_NAME, gVar.getFilePath());
            if (gVar instanceof UploadTask) {
                UploadTask uploadTask = (UploadTask) gVar;
                map.put("uploadID", uploadTask.sessionID);
                map.put("taskID", uploadTask.sessionID);
                map.put("fileSize", uploadTask.fileSize);
                TLogEventHelper.event(TLogUploader.UT_TLOG_ARUP_CANCEL, map);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploadTask.sessionID, "The upload task is canceled!");
                FileUploadListener fileUploadListener = this.listener;
                if (fileUploadListener != null) {
                    fileUploadListener.onError(uploadTask.originPath, "Cancel", "The upload task is canceled!");
                }
            }
        }

        public void onFailure(g gVar, h hVar) {
            File file = new File(gVar.getFilePath());
            HashMap map = new HashMap();
            map.put("errCode", hVar.a + com.taobao.analysis.v3.Constants.Symbol.COMMA + hVar.b);
            map.put("errMsg", hVar.c);
            map.put(Constants.KEY_FILE_NAME, file.getAbsolutePath());
            if (gVar instanceof UploadTask) {
                UploadTask uploadTask = (UploadTask) gVar;
                map.put("uploadID", uploadTask.sessionID);
                map.put("taskID", uploadTask.sessionID);
                if (file.exists()) {
                    map.put("fileSize", uploadTask.fileSize);
                } else {
                    map.put("fileSize", "-1");
                }
                TLogEventHelper.event(TLogUploader.UT_TLOG_ARUP_ERR, map);
                String str = hVar.a + com.taobao.analysis.v3.Constants.Symbol.COLON + hVar.b;
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, uploadTask.sessionID, str);
                FileUploadListener fileUploadListener = this.listener;
                if (fileUploadListener != null) {
                    fileUploadListener.onError(uploadTask.originPath, str, hVar.c);
                }
            }
        }

        public void onSuccess(g gVar, hu1.c cVar) {
            HashMap map = new HashMap();
            map.put(Constants.KEY_FILE_NAME, new File(gVar.getFilePath()).getName());
            if (gVar instanceof UploadTask) {
                UploadTask uploadTask = (UploadTask) gVar;
                map.put("uploadID", uploadTask.sessionID);
                map.put("taskID", uploadTask.sessionID);
                map.put("fileSize", uploadTask.fileSize);
                map.put(WiseOpenHianalyticsData.UNION_COSTTIME, String.valueOf(System.currentTimeMillis() - uploadTask.startTime));
                TLogEventHelper.event(TLogUploader.UT_TLOG_ARUP_SUCCESS, map);
                FileUploadListener fileUploadListener = this.listener;
                if (fileUploadListener != null) {
                    fileUploadListener.onSucessed(uploadTask.originPath, cVar.a());
                }
            }
        }

        public void onPause(g gVar) {
        }

        public void onResume(g gVar) {
        }

        public void onStart(g gVar) {
        }

        public void onWait(g gVar) {
        }

        public void onProgress(g gVar, int i) {
        }
    }
}
