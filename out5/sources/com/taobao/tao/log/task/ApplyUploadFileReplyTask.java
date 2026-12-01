package com.taobao.tao.log.task;

import ah1.d;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.ApplyUploadReply;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.FileUploadManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class ApplyUploadFileReplyTask implements ICommandTask {
    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(CommandInfo commandInfo) {
        CommandInfo commandInfo2;
        String str;
        TLogEventHelper.UploadEventInfo uploadInfo = FileUploadManager.getUploadInfo(commandInfo.sessionId);
        String str2 = uploadInfo.sessionID;
        FileUploadListener fileUploadListener = uploadInfo.listener;
        try {
            TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_TOKEN_RES, uploadInfo, commandInfo.sessionId);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, str2, "[PUSH_TOKEN_RES] Reply token: " + commandInfo.replyCode);
            if ("200".equals(commandInfo.replyCode)) {
                ApplyUploadReply applyUploadReply = new ApplyUploadReply();
                applyUploadReply.parse(commandInfo.data, commandInfo);
                String str3 = applyUploadReply.uploadId;
                try {
                    uploadInfo.uploadID = str3;
                    UploadTokenInfo[] uploadTokenInfoArr = applyUploadReply.tokenInfos;
                    if (uploadTokenInfoArr != null && uploadTokenInfoArr.length > 0) {
                        UploadFileTask.taskExecute(commandInfo, str3, applyUploadReply.tokenType, uploadTokenInfoArr, uploadInfo);
                        return this;
                    }
                    String value = ErrorCode.TOKEN_NO_NEED_UPLOAD.getValue();
                    TLogEventHelper.uploadFailEvent(uploadInfo, UploadStage.STAGE_RES_TOKEN, value, "[PUSH_TOKEN_RES] No file need to upload!", commandInfo.sessionId);
                    TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, str2, "[PUSH_TOKEN_RES] No file need to upload!");
                    commandInfo2 = commandInfo;
                    try {
                        ApplyUploadCompleteRequestTask.executeFailure(commandInfo2, str3, null, value, "[PUSH_TOKEN_RES] No file need to upload!", null);
                        if (fileUploadListener != null) {
                            fileUploadListener.onError("", value, "[PUSH_TOKEN_RES] No file need to upload!");
                            return this;
                        }
                    } catch (Exception e) {
                        e = e;
                        str = str3;
                        ErrorCode errorCode = ErrorCode.CODE_EXC;
                        String value2 = errorCode.getValue();
                        String strA = d.a(e, new StringBuilder("[PUSH_TOKEN_RES] Exception: "));
                        TLogEventHelper.uploadFailEvent(uploadInfo, UploadStage.STAGE_RES_TOKEN, value2, strA, commandInfo2.sessionId);
                        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str2, e);
                        ApplyUploadCompleteRequestTask.executeFailure(commandInfo2, str, null, value2, strA, null);
                        if (fileUploadListener != null) {
                            fileUploadListener.onError("", errorCode.getValue(), strA);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    commandInfo2 = commandInfo;
                }
            } else {
                String str4 = "[PUSH_TOKEN_RES] Token reply error: " + commandInfo.replyCode;
                String value3 = "403".equals(commandInfo.replyCode) ? ErrorCode.TOKEN_REFUSE_ERROR.getValue() : ErrorCode.TOKEN_REPLY_ERROR.getValue();
                FileUploadManager.removeUploadInfo(str2);
                TLogEventHelper.uploadFailEvent(uploadInfo, UploadStage.STAGE_RES_TOKEN, value3, commandInfo.replyCode, commandInfo.sessionId);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, "", str4);
                if (fileUploadListener != null) {
                    fileUploadListener.onError("", value3, str4);
                    return this;
                }
            }
        } catch (Exception e3) {
            e = e3;
            commandInfo2 = commandInfo;
            str = "";
        }
        return this;
    }
}
