package com.taobao.tao.log.upload;

import android.content.Context;
import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import androidx.core.app.a;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.base.FileInfo;
import com.taobao.android.tlog.protocol.utils.RandomIdUtils;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.task.ApplyUploadCompleteRequestTask;
import com.taobao.tao.log.task.LogUploadReplyTask;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.log.utils.TLogThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LogFileUploadManager {
    public static final String ALL_DONE = "ALL_DONE";
    private static final int MAX_RETRY_COUNT = 3;
    private static final String TAG = "LogFileUploadManager";
    public TLogEventHelper.UploadEventInfo eventInfo;
    private LogUploader logUploader;
    private final Context mContext;
    public CommandInfo mParmas;
    public UploadTokenInfo[] tokenInfos;
    public String tokenType;
    public String uploadId;
    private File uploadTempDir;
    private int retryCount = 0;
    private int uploadCount = 0;
    private int successCount = 0;
    private List<String> mFiles = new ArrayList();

    public class TLogUploadListener extends OSSUploadListener {
        public TLogUploadListener(String str, String str2, String str3, String str4) {
            super(str, str2, str3, str4);
        }

        @Override // com.taobao.tao.log.upload.FileUploadListener
        public void onError(String str, String str2, String str3) {
            LogFileUploadManager logFileUploadManager = LogFileUploadManager.this;
            TLogEventHelper.uploadOneFailEvent(logFileUploadManager.eventInfo, logFileUploadManager.mParmas.sessionId, str2, str3);
            if (LogFileUploadManager.access$004(LogFileUploadManager.this) <= 3) {
                LogFileUploadManager logFileUploadManager2 = LogFileUploadManager.this;
                TLogEventHelper.uploadOneRetryEvent(logFileUploadManager2.eventInfo, logFileUploadManager2.mParmas.sessionId);
                StringBuilder sb = new StringBuilder("[LogFileUploadManager] File Upload failed on retry: file=");
                String str4 = this.fileName;
                if (str4 == null) {
                    str4 = "-";
                }
                sb.append(str4);
                sb.append(" error info=");
                if (str3 == null) {
                    str3 = "-";
                }
                sb.append(str3);
                sb.append(" errCode=");
                if (str2 == null) {
                    str2 = "-";
                }
                sb.append(str2);
                sb.append(" retryCount = ");
                sb.append(LogFileUploadManager.this.retryCount);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, LogFileUploadManager.this.mParmas.sessionId, sb.toString());
            } else {
                LogFileUploadManager.this.mFiles.remove(0);
                LogFileUploadManager.this.retryCount = 0;
                LogFileUploadManager.this.uploadFailed(this.fileName, this.contentType, str2, str3);
            }
            LogFileUploadManager.this.uploadFile();
        }

        @Override // com.taobao.tao.log.upload.FileUploadListener
        public void onSucessed(String str, String str2) {
            LogFileUploadManager.this.mFiles.remove(0);
            LogFileUploadManager.this.retryCount = 0;
            LogFileUploadManager.access$408(LogFileUploadManager.this);
            LogFileUploadManager logFileUploadManager = LogFileUploadManager.this;
            TLogEventHelper.uploadOneSuccessEvent(logFileUploadManager.eventInfo, logFileUploadManager.mParmas.sessionId);
            LogFileUploadManager.this.uploadSuccess(this.fileName, this.contentType, str2, this.ossObjectKey, this.ossEndpoint);
            LogFileUploadManager.this.uploadFile();
        }
    }

    public LogFileUploadManager(Context context) {
        this.mContext = context.getApplicationContext();
        LogUploader logUploader = TLogInitializer.getInstance().getLogUploader();
        if (logUploader == null) {
            TLog.loge(TAG, "", "Tlog have not init or do not have uploader!");
            return;
        }
        try {
            this.logUploader = (LogUploader) logUploader.getClass().newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            this.logUploader = logUploader;
        }
    }

    public static /* synthetic */ int access$004(LogFileUploadManager logFileUploadManager) {
        int i = logFileUploadManager.retryCount + 1;
        logFileUploadManager.retryCount = i;
        return i;
    }

    public static /* synthetic */ int access$408(LogFileUploadManager logFileUploadManager) {
        int i = logFileUploadManager.successCount;
        logFileUploadManager.successCount = i + 1;
        return i;
    }

    private String getFileContentType(String str) {
        UploadTokenInfo[] uploadTokenInfoArr = this.tokenInfos;
        if (uploadTokenInfoArr == null) {
            return null;
        }
        for (UploadTokenInfo uploadTokenInfo : uploadTokenInfoArr) {
            FileInfo fileInfo = uploadTokenInfo.fileInfo;
            if (fileInfo != null && str.equals(fileInfo.absolutePath)) {
                return uploadTokenInfo.fileInfo.contentType;
            }
        }
        return null;
    }

    private Map<String, String> getTokenParam(String str) {
        UploadTokenInfo[] uploadTokenInfoArr = this.tokenInfos;
        if (uploadTokenInfoArr != null) {
            for (UploadTokenInfo uploadTokenInfo : uploadTokenInfoArr) {
                FileInfo fileInfo = uploadTokenInfo.fileInfo;
                if (fileInfo != null && str.equals(fileInfo.absolutePath)) {
                    HashMap map = new HashMap();
                    for (Map.Entry entry : uploadTokenInfo.entrySet()) {
                        map.put((String) entry.getKey(), (String) entry.getValue());
                    }
                    return map;
                }
            }
        }
        uploadFailed(str, null, ErrorCode.TOKEN_EMPTY.getValue(), "tokenNotFound");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFailed(String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        StringBuilder sb = new StringBuilder("[LogFileUploadManager] File upload failed: file=");
        sb.append(str == null ? "-" : str);
        sb.append(" error info=");
        sb.append(str4 == null ? "-" : str4);
        sb.append(" errCode=");
        sb.append(str3 != null ? str3 : "-");
        sb.append(" retryCount = ");
        sb.append(this.retryCount);
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, sb.toString());
        if (this.mParmas.opCode.equals("RDWP_APPLY_UPLOAD_TOKEN_REPLY")) {
            str5 = str;
            str6 = str3;
            str7 = str4;
            LogUploadReplyTask.executeFailure(this.mParmas, this.uploadId, str5, str6, str7, str2);
        } else {
            ApplyUploadCompleteRequestTask.executeFailure(this.mParmas, this.uploadId, str, str3, str4, str2);
            str5 = str;
            str6 = str3;
            str7 = str4;
        }
        FileUploadListener fileUploadListener = this.eventInfo.listener;
        if (fileUploadListener != null) {
            fileUploadListener.onError(str5, str6, str7);
        }
        TLogUtils.deleteDir(this.uploadTempDir);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFile() {
        TLogThreadPool.getInstance().execute(new a(this, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFinishHandler() {
        String str;
        String str2;
        Map<String, String> map;
        String str3;
        if (this.mFiles.size() == 0) {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, this.mParmas.sessionId, String.format("[LogFileUploadManager] All files upload done! Total: %d, Success: %d", Integer.valueOf(this.uploadCount), Integer.valueOf(this.successCount)));
            TLogEventHelper.uploadDoneEvent(this.eventInfo, this.uploadCount, this.successCount);
            FileUploadListener fileUploadListener = this.eventInfo.listener;
            int i = this.uploadCount;
            if (i != this.successCount) {
                if (fileUploadListener != null) {
                    fileUploadListener.onError(ALL_DONE, String.valueOf(i), String.valueOf(this.successCount));
                    return;
                }
                return;
            } else {
                FileUploadManager.removeUploadInfo(this.mParmas.sessionId);
                if (fileUploadListener != null) {
                    fileUploadListener.onSucessed(ALL_DONE, String.valueOf(this.uploadCount));
                    return;
                }
                return;
            }
        }
        TLogEventHelper.uploadOneEvent(this.eventInfo, this.mParmas.sessionId);
        String str4 = this.mFiles.get(0);
        if (!u.c(str4)) {
            this.uploadCount--;
            this.mFiles.remove(0);
            return;
        }
        if (this.logUploader == null) {
            String value = ErrorCode.NOT_IMPLEMENTED.getValue();
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[LogFileUploadManager] Need file uploader");
            TLogEventHelper.uploadOneFailEvent(this.eventInfo, this.mParmas.sessionId, value, "[LogFileUploadManager] Need file uploader");
            FileUploadListener fileUploadListener2 = this.eventInfo.listener;
            if (fileUploadListener2 != null) {
                fileUploadListener2.onError(str4, value, "[LogFileUploadManager] Need file uploader");
            }
            this.mFiles.remove(0);
            return;
        }
        UploaderParam uploaderParam = new UploaderParam();
        uploaderParam.build(this.mParmas);
        uploaderParam.context = this.mContext;
        uploaderParam.appVersion = TLogInitializer.getInstance().getAppVersion();
        String str5 = null;
        if ((this.eventInfo.flag & 4) == 4) {
            uploaderParam.logFilePathTmp = null;
        } else {
            uploaderParam.logFilePathTmp = this.uploadTempDir.getAbsolutePath();
        }
        uploaderParam.params = getTokenParam(str4);
        uploaderParam.fileContentType = getFileContentType(str4);
        if (this.logUploader.getUploadInfo().type.equals(TLogConstant.TOKEN_TYPE_OSS)) {
            Map<String, String> map2 = uploaderParam.params;
            if (map2 != null) {
                str5 = map2.get("ossObjectKey");
                str3 = uploaderParam.params.get("ossEndpoint");
            } else {
                str3 = null;
            }
            Map<String, String> map3 = uploaderParam.params;
            if (map3 != null && !map3.containsKey(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY)) {
                uploaderParam.params.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
            }
        } else {
            if (!this.logUploader.getUploadInfo().type.equals(TLogConstant.TOKEN_TYPE_ARUP)) {
                if (!this.logUploader.getUploadInfo().type.equals(TLogConstant.TOKEN_TYPE_CEPH) || (map = uploaderParam.params) == null) {
                    str = null;
                    str2 = null;
                } else {
                    str5 = map.get("objectKey");
                    str3 = uploaderParam.params.get("endpoint");
                }
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[LogFileUploadManager] Call uploader to update...");
                this.logUploader.startUpload(uploaderParam, str4, new TLogUploadListener(str4, uploaderParam.fileContentType, str, str2));
            }
            Map<String, String> map4 = uploaderParam.params;
            if (map4 != null) {
                str5 = map4.get("ossObjectKey");
                str3 = uploaderParam.params.get("ossEndpoint");
            } else {
                str3 = null;
            }
            Map<String, String> map5 = uploaderParam.params;
            if (map5 != null && !map5.containsKey(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY)) {
                uploaderParam.params.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
            }
        }
        str2 = str3;
        str = str5;
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[LogFileUploadManager] Call uploader to update...");
        this.logUploader.startUpload(uploaderParam, str4, new TLogUploadListener(str4, uploaderParam.fileContentType, str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadSuccess(String str, String str2, String str3, String str4, String str5) {
        String str6;
        String str7;
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[LogFileUploadManager] File upload successfully: " + str);
        if (this.mParmas.opCode.equals("RDWP_APPLY_UPLOAD_TOKEN_REPLY")) {
            str6 = str;
            str7 = str3;
            LogUploadReplyTask.executeSuccess(this.mParmas, this.uploadId, str6, str7, str2, str4, str5);
        } else {
            ApplyUploadCompleteRequestTask.executeSuccess(this.mParmas, this.uploadId, str, str3, str2, str4, str5);
            str6 = str;
            str7 = str3;
        }
        FileUploadListener fileUploadListener = this.eventInfo.listener;
        if (fileUploadListener != null) {
            fileUploadListener.onSucessed(str6, str7);
        }
        TLogUtils.deleteDir(this.uploadTempDir);
    }

    public void addFile(String str) {
        if (this.mFiles == null) {
            this.mFiles = new ArrayList();
        }
        if (TextUtils.isEmpty(str) || this.mFiles.contains(str)) {
            return;
        }
        this.mFiles.add(str);
    }

    public void startUpload() {
        if (this.mFiles.size() <= 0) {
            String value = ErrorCode.UPLOAD_NO_FILE.getValue();
            TLogEventHelper.uploadFailEvent(this.eventInfo, UploadStage.STAGE_UPLOAD, value, "errInfo", this.mParmas.sessionId);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.mParmas.sessionId, "[LogFileUploadManager] Upload file list is null.");
            if (this.mParmas.opCode.equals("RDWP_APPLY_UPLOAD_TOKEN_REPLY")) {
                LogUploadReplyTask.executeFailure(this.mParmas, this.uploadId, null, value, "[LogFileUploadManager] Upload file list is null.", null);
            } else {
                ApplyUploadCompleteRequestTask.executeFailure(this.mParmas, this.uploadId, null, value, "[LogFileUploadManager] Upload file list is null.", null);
            }
            FileUploadListener fileUploadListener = this.eventInfo.listener;
            if (fileUploadListener != null) {
                fileUploadListener.onError("", value, "[LogFileUploadManager] Upload file list is null.");
                return;
            }
            return;
        }
        this.uploadCount = this.mFiles.size();
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, this.mParmas.sessionId, "[UploadFile] Start to upload file. Count: " + this.uploadCount);
        if (TextUtils.isEmpty(this.mParmas.sessionId)) {
            this.uploadTempDir = new File(TLogFileManager.getLogUploadDir(), RandomIdUtils.getRandomId());
        } else {
            this.uploadTempDir = new File(TLogFileManager.getLogUploadDir(), this.mParmas.sessionId);
        }
        TLogNative.appenderFlushData(true);
        this.retryCount = 0;
        Collections.sort(this.mFiles, new Comparator<String>() { // from class: com.taobao.tao.log.upload.LogFileUploadManager.1
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                String str3 = TLogInitializer.getInstance().getNameprefix() + "_";
                boolean zContains = str.contains(str3);
                boolean zContains2 = str2.contains(str3);
                if (zContains && !zContains2) {
                    return -1;
                }
                if (!zContains && zContains2) {
                    return 1;
                }
                return (int) (new File(str2).lastModified() - new File(str).lastModified());
            }
        });
        uploadFile();
    }
}
