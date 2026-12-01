package com.taobao.tao.log.task;

import ah1.d;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.ApplyTokenReply;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadFileType;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.FileUploadManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class ApplyTokenReplyTask implements ICommandTask {
    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(CommandInfo commandInfo) {
        String str = commandInfo.sessionId;
        TLogEventHelper.UploadEventInfo uploadInfo = FileUploadManager.getUploadInfo(str);
        try {
            UploadFileType uploadFileType = uploadInfo.fileType;
            UploadReason uploadReason = UploadReason.SERVER_PULL;
            TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_TOKEN_RES, uploadFileType, uploadReason, str);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, str, "[PULL_TOKEN_RES] Reply token: " + commandInfo.replyCode);
            if ("200".equals(commandInfo.replyCode)) {
                ApplyTokenReply applyTokenReply = new ApplyTokenReply();
                applyTokenReply.parse(commandInfo.data, commandInfo);
                UploadTokenInfo[] uploadTokenInfoArr = applyTokenReply.tokenInfos;
                if (uploadTokenInfoArr != null && uploadTokenInfoArr.length > 0) {
                    UploadFileTask.taskExecute(commandInfo, str, applyTokenReply.tokenType, uploadTokenInfoArr, uploadInfo);
                    return this;
                }
                String value = ErrorCode.TOKEN_NO_NEED_UPLOAD.getValue();
                TLogEventHelper.uploadFailEvent(uploadInfo.fileType, uploadReason, UploadStage.STAGE_RES_TOKEN, value, "[PULL_TOKEN_RES] No file need to upload!", str);
                try {
                    LogUploadReplyTask.executeFailure(commandInfo, str, null, value, "[PULL_TOKEN_RES] No file need to upload!", null);
                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str, "[PULL_TOKEN_RES] No file need to upload!");
                    FileUploadListener fileUploadListener = uploadInfo.listener;
                    if (fileUploadListener != null) {
                        fileUploadListener.onError("", value, "[PULL_TOKEN_RES] No file need to upload!");
                        return this;
                    }
                } catch (Exception e) {
                    e = e;
                    commandInfo = commandInfo;
                    str = str;
                    String value2 = ErrorCode.CODE_EXC.getValue();
                    String strA = d.a(e, new StringBuilder("[PULL_TOKEN_RES] Exception: "));
                    TLogEventHelper.uploadFailEvent(uploadInfo.fileType, UploadReason.SERVER_PULL, UploadStage.STAGE_RES_TOKEN, value2, strA, str);
                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str, e);
                    LogUploadReplyTask.executeFailure(commandInfo, str, null, value2, strA, null);
                    FileUploadListener fileUploadListener2 = uploadInfo.listener;
                    if (fileUploadListener2 != null) {
                        fileUploadListener2.onError("", value2, strA);
                    }
                }
            } else {
                String str2 = "[PULL_TOKEN_RES] Token reply error: " + commandInfo.replyCode;
                String value3 = "403".equals(commandInfo.replyCode) ? ErrorCode.TOKEN_REFUSE_ERROR.getValue() : ErrorCode.TOKEN_REPLY_ERROR.getValue();
                FileUploadManager.removeUploadInfo(str);
                TLogEventHelper.uploadFailEvent(uploadInfo.fileType, uploadReason, UploadStage.STAGE_RES_TOKEN, value3, commandInfo.replyCode, str);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str, str2);
                FileUploadListener fileUploadListener3 = uploadInfo.listener;
                if (fileUploadListener3 != null) {
                    fileUploadListener3.onError("", value3, str2);
                    return this;
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return this;
    }
}
