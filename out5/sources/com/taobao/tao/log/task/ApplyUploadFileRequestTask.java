package com.taobao.tao.log.task;

import ah1.d;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.ApplyUploadRequest;
import com.taobao.android.tlog.protocol.model.request.base.FileInfo;
import com.taobao.android.tlog.protocol.model.request.base.LogRequestBase;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadFileType;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.upload.FileUploadListener;
import com.taobao.tao.log.upload.FileUploadManager;
import com.taobao.tao.log.upload.UploaderInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ApplyUploadFileRequestTask {
    public static void execute(String str, UploadReason uploadReason, List<String> list, UploadFileType uploadFileType, String str2, String str3, Map<String, String> map, FileUploadListener fileUploadListener, boolean z, int i) {
        try {
            TLogEventHelper.UploadEventInfo uploadEventInfo = new TLogEventHelper.UploadEventInfo();
            uploadEventInfo.fileType = uploadFileType;
            uploadEventInfo.reason = uploadReason;
            uploadEventInfo.bizType = str2;
            uploadEventInfo.bizCode = str3;
            uploadEventInfo.sessionID = str;
            uploadEventInfo.extraInfo = map;
            uploadEventInfo.listener = fileUploadListener;
            uploadEventInfo.fileList = list;
            uploadEventInfo.isRetry = z;
            uploadEventInfo.flag = i;
            FileUploadManager.saveUploadInfo(str, uploadEventInfo);
            if ((i & 2) == 2 && !TLogUtils.checkNetworkIsWifi(TLogInitializer.getInstance().getContext())) {
                String value = ErrorCode.UPLOAD_NOT_WIFI.getValue();
                TLogEventHelper.uploadFailEvent(uploadFileType, uploadReason, str2, str3, UploadStage.STAGE_REQ_TOKEN, value, "[PUSH_TOKEN_REQ] Need WIFI! ", str);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, str, "[PUSH_TOKEN_REQ] Need WIFI! ");
                if (fileUploadListener != null) {
                    fileUploadListener.onError("", value, "[PUSH_TOKEN_REQ] Need WIFI! ");
                    return;
                }
                return;
            }
            TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_TOKEN_REQ, uploadEventInfo, str);
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, str, "[PUSH_TOKEN_REQ] Request upload token: " + str3);
            ApplyUploadRequest applyUploadRequest = new ApplyUploadRequest();
            ((LogRequestBase) applyUploadRequest).opCode = "RDWP_APPLY_UPLOAD";
            ((LogRequestBase) applyUploadRequest).appKey = TLogInitializer.getInstance().getAppkey();
            ((LogRequestBase) applyUploadRequest).appId = TLogInitializer.getInstance().getAppId();
            ((LogRequestBase) applyUploadRequest).utdid = TLogInitializer.getUTDID();
            ((LogRequestBase) applyUploadRequest).user = TLogInitializer.getInstance().getUserNick();
            ((LogRequestBase) applyUploadRequest).appVersion = TLogInitializer.getInstance().getAppVersion();
            applyUploadRequest.bizType = str2;
            applyUploadRequest.bizCode = str3;
            applyUploadRequest.debugType = uploadFileType.getName();
            if (map != null && map.size() > 0) {
                ((LogRequestBase) applyUploadRequest).extraInfo = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    ((LogRequestBase) applyUploadRequest).extraInfo.put(entry.getKey(), entry.getValue());
                }
            }
            UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
            UploadTokenInfo uploadTokenInfo = new UploadTokenInfo();
            if (uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_OSS) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
                uploadTokenInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
            }
            ((LogRequestBase) applyUploadRequest).tokenType = uploadInfo.type;
            ((LogRequestBase) applyUploadRequest).tokenInfo = uploadTokenInfo;
            ArrayList arrayList = new ArrayList();
            for (String str4 : list) {
                File file = new File(str4);
                if (file.exists()) {
                    FileInfo fileInfo = new FileInfo();
                    fileInfo.fileName = file.getName();
                    fileInfo.absolutePath = str4;
                    fileInfo.contentLength = Long.valueOf(file.length());
                    fileInfo.lastModified = Long.valueOf(file.lastModified());
                    fileInfo.contentType = uploadFileType.getContentType();
                    fileInfo.contentEncoding = "gzip";
                    arrayList.add(fileInfo);
                } else {
                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str, "File not exist: " + str4);
                }
            }
            if (!arrayList.isEmpty()) {
                applyUploadRequest.fileInfos = (FileInfo[]) arrayList.toArray(new FileInfo[0]);
                SendMessage.send(TLogInitializer.getInstance().getContext(), applyUploadRequest.build(str));
                return;
            }
            String value2 = ErrorCode.UPLOAD_NO_FILE.getValue();
            String str5 = "[PUSH_TOKEN_REQ] Upload file is not exist! isRetry: " + z;
            TLogEventHelper.uploadFailEvent(uploadFileType, uploadReason, str2, str3, UploadStage.STAGE_REQ_TOKEN, value2, str5, str);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, str, str5);
            if (fileUploadListener != null) {
                fileUploadListener.onError("", value2, str5);
            }
            FileUploadManager.removeUploadInfo(str);
        } catch (Exception e) {
            String value3 = ErrorCode.CODE_EXC.getValue();
            String strA = d.a(e, new StringBuilder("[PUSH_TOKEN_REQ] Exception: "));
            TLogEventHelper.uploadFailEvent(uploadFileType, uploadReason, str2, str3, UploadStage.STAGE_REQ_TOKEN, value3, strA, str);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_LOG_UPLOAD, str, e);
            if (fileUploadListener != null) {
                fileUploadListener.onError("", value3, strA);
            }
        }
    }
}
