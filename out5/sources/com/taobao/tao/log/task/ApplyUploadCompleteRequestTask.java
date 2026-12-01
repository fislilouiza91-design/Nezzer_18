package com.taobao.tao.log.task;

import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.reply.base.RemoteFileInfo;
import com.taobao.android.tlog.protocol.model.reply.base.StorageInfo;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.ApplyUploadCompleteRequest;
import com.taobao.android.tlog.protocol.model.request.base.FileInfo;
import com.taobao.android.tlog.protocol.model.request.base.LogRequestBase;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.upload.UploaderInfo;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ApplyUploadCompleteRequestTask {
    public static void executeFailure(CommandInfo commandInfo, String str, String str2, String str3, String str4, String str5) {
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, commandInfo.sessionId, "发送文件主动上传失败消息");
        sendReply(commandInfo, str, str2, str5, str3, str4, "", "");
        TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_REPLY_ERROR, TLogEventHelper.getPullFileType(str5), UploadReason.LOCAL_PUSH, commandInfo.sessionId);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    public static void executeSuccess(CommandInfo commandInfo, String str, String str2, String str3, String str4, String str5, String str6) {
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, commandInfo.sessionId, "发送文件主动上传成功消息");
        UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
        if (uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_OSS)) {
            if (str6 != null) {
                StringBuilder sb = new StringBuilder("http://");
                i.b(sb, TLogInitializer.getInstance().ossBucketName, "/", str6, "/");
                sb.append(str3);
                str3 = sb.toString();
            } else {
                str3 = "";
            }
        } else if (!uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP)) {
            str3 = "";
        }
        sendReply(commandInfo, str, str2, str4, "200", "", str5, str3);
        TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_REPLY_SUCCESS, TLogEventHelper.getPullFileType(str4), UploadReason.LOCAL_PUSH, commandInfo.sessionId);
    }

    private static void sendReply(CommandInfo commandInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        try {
            ApplyUploadCompleteRequest applyUploadCompleteRequest = new ApplyUploadCompleteRequest();
            ((LogRequestBase) applyUploadCompleteRequest).appKey = TLogInitializer.getInstance().getAppkey();
            ((LogRequestBase) applyUploadCompleteRequest).appId = TLogInitializer.getInstance().getAppId();
            ((LogRequestBase) applyUploadCompleteRequest).utdid = TLogInitializer.getUTDID();
            ((LogRequestBase) applyUploadCompleteRequest).user = TLogInitializer.getInstance().getUserNick();
            ((LogRequestBase) applyUploadCompleteRequest).opCode = "RDWP_APPLY_UPLOAD_COMPLETE";
            applyUploadCompleteRequest.uploadId = str;
            UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
            StorageInfo storageInfo = new StorageInfo();
            UploadTokenInfo uploadTokenInfo = new UploadTokenInfo();
            String str8 = uploadInfo.type;
            ((LogRequestBase) applyUploadCompleteRequest).tokenType = str8;
            if (str8.equals(TLogConstant.TOKEN_TYPE_OSS) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
                uploadTokenInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
                storageInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
                storageInfo.put("ossObjectKey", str6);
                storageInfo.put("ossPath", str7);
            }
            ((LogRequestBase) applyUploadCompleteRequest).tokenInfo = uploadTokenInfo;
            RemoteFileInfo remoteFileInfo = new RemoteFileInfo();
            remoteFileInfo.storageType = uploadInfo.type;
            remoteFileInfo.storageInfo = storageInfo;
            File file = new File(str2);
            if (file.exists()) {
                ((FileInfo) remoteFileInfo).absolutePath = file.getAbsolutePath();
                ((FileInfo) remoteFileInfo).contentLength = Long.valueOf(file.length());
                ((FileInfo) remoteFileInfo).fileName = file.getName();
                ((FileInfo) remoteFileInfo).contentEncoding = "gzip";
                ((FileInfo) remoteFileInfo).contentType = str3;
                ((FileInfo) remoteFileInfo).lastModified = Long.valueOf(file.lastModified());
                if (((FileInfo) remoteFileInfo).contentType == null) {
                    ((FileInfo) remoteFileInfo).contentType = "application/x-tlog";
                }
            }
            applyUploadCompleteRequest.remoteFileInfos = new RemoteFileInfo[]{remoteFileInfo};
            SendMessage.send(TLogInitializer.getInstance().getContext(), applyUploadCompleteRequest.build(str4, str5));
        } catch (Exception e) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, commandInfo.sessionId, e);
        }
    }
}
