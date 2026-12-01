package com.taobao.tao.log.task;

import android.text.TextUtils;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.LogFileUploadManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class UploadFileTask {
    public static synchronized void taskExecute(CommandInfo commandInfo, String str, String str2, UploadTokenInfo[] uploadTokenInfoArr, TLogEventHelper.UploadEventInfo uploadEventInfo) {
        try {
            try {
                HashMap map = new HashMap();
                map.put(TLogEventConst.PARAM_UPLOAD_FILE_TYPE, uploadEventInfo.fileType.getValue());
                map.put(TLogEventConst.PARAM_UPLOAD_REASON, uploadEventInfo.reason.getValue());
                map.put("bizCode", uploadEventInfo.bizCode);
                map.put(TLogEventConst.PARAM_UPLOAD_BIZ_TYPE, uploadEventInfo.bizType);
                map.put(TLogEventConst.PARAM_IS_RETRY, String.valueOf(uploadEventInfo.isRetry));
                map.put(TLogEventConst.PARAM_UPLOAD_ID, commandInfo.sessionId);
                map.put(TLogEventConst.PARAM_TASK_ID, commandInfo.sessionId);
                if (uploadTokenInfoArr != null) {
                    map.put(TLogEventConst.PARAM_UPLOAD_FILE_COUNT, String.valueOf(uploadTokenInfoArr.length));
                }
                TLogEventHelper.event(TLogEventConst.UT_TLOG_FILE_UPLOAD_EXECUTE, map);
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, commandInfo.sessionId, "[UploadFile] Prepare for file upload...");
                LogFileUploadManager logFileUploadManager = new LogFileUploadManager(TLogInitializer.getInstance().getContext());
                logFileUploadManager.uploadId = str;
                logFileUploadManager.tokenType = str2;
                logFileUploadManager.tokenInfos = uploadTokenInfoArr;
                logFileUploadManager.mParmas = commandInfo;
                logFileUploadManager.eventInfo = uploadEventInfo;
                for (UploadTokenInfo uploadTokenInfo : uploadTokenInfoArr) {
                    String str3 = uploadTokenInfo.fileInfo.absolutePath;
                    if (!TextUtils.isEmpty(str3)) {
                        logFileUploadManager.addFile(str3);
                    }
                }
                logFileUploadManager.startUpload();
            } catch (Exception e) {
                String value = ErrorCode.CODE_EXC.getValue();
                String str4 = "[UploadFile] Exception:" + e.getMessage();
                TLogEventHelper.uploadFailEvent(uploadEventInfo, UploadStage.STAGE_UPLOAD, value, str4, commandInfo.sessionId);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, commandInfo.sessionId, e);
                if (commandInfo.opCode.equals("RDWP_APPLY_UPLOAD_TOKEN_REPLY")) {
                    LogUploadReplyTask.executeFailure(commandInfo, str, null, value, str4, null);
                } else {
                    ApplyUploadCompleteRequestTask.executeFailure(commandInfo, str, null, value, str4, null);
                }
                FileUploadListener fileUploadListener = uploadEventInfo.listener;
                if (fileUploadListener != null) {
                    fileUploadListener.onError("", value, str4);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
