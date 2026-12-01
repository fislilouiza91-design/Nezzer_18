package com.taobao.tao.log.task;

import ag0.i;
import android.text.TextUtils;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.request.UserDefineUploadRequest;
import com.taobao.android.tlog.protocol.utils.RandomIdUtils;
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
import com.taobao.tao.log.upload.LogFileUploadManager;
import com.taobao.tao.log.uploader.service.TLogFileUploader;
import com.taobao.tao.log.uploader.service.TLogFileUploaderCallBack;
import com.taobao.tao.log.uploader.service.TLogUploadFileModel;
import com.taobao.tao.log.uploader.service.TLogUploadMsg;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UDFUploadRequestTask implements ICommandTask {
    private static final String UDF_BIZ_TYPE = "USER_UPLOAD";

    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(final CommandInfo commandInfo) {
        final String randomId = RandomIdUtils.getRandomId();
        commandInfo.sessionId = randomId;
        UploadFileType uploadFileType = UploadFileType.UDF;
        UploadReason uploadReason = UploadReason.SERVER_PULL;
        TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_REQ, uploadFileType, uploadReason, randomId);
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, randomId, "[UDF] Receive Server Request......");
        try {
            UserDefineUploadRequest userDefineUploadRequest = new UserDefineUploadRequest();
            userDefineUploadRequest.parse(commandInfo.data, commandInfo);
            String str = userDefineUploadRequest.bizType;
            String str2 = userDefineUploadRequest.bizCode;
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && UDF_BIZ_TYPE.equals(str)) {
                final TLogFileUploader tLogFileUploader = TLogInitializer.getInstance().fileUploaderMap.get(str2);
                if (tLogFileUploader != null && str2.equals(tLogFileUploader.getBizCode())) {
                    TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, randomId, "[UDF] Execute upload task for: ".concat(str2));
                    TLogUploadMsg tLogUploadMsg = new TLogUploadMsg();
                    tLogUploadMsg.extInfo = userDefineUploadRequest.extraInfo;
                    tLogFileUploader.executeUploadTask(TLogInitializer.getInstance().getContext(), tLogUploadMsg, new TLogFileUploaderCallBack() { // from class: com.taobao.tao.log.task.UDFUploadRequestTask.1
                        private Boolean fileUpload(final TLogUploadFileModel tLogUploadFileModel) {
                            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_LOG_UPLOAD, randomId, "[UDF] Perpare to upload file!");
                            FileUploadManager.uploadFileByPath(randomId, UploadReason.SERVER_PULL, tLogUploadFileModel.fileList, UploadFileType.UDF, UDFUploadRequestTask.UDF_BIZ_TYPE, tLogUploadFileModel.bizCode, tLogUploadFileModel.extraInfos, new FileUploadListener() { // from class: com.taobao.tao.log.task.UDFUploadRequestTask.1.1
                                public void deleteFile() {
                                    TLogUploadFileModel tLogUploadFileModel2 = tLogUploadFileModel;
                                    if (tLogUploadFileModel2.deleteFile) {
                                        Iterator<String> it = tLogUploadFileModel2.fileList.iterator();
                                        while (it.hasNext()) {
                                            File file = new File(it.next());
                                            if (file.exists()) {
                                                file.delete();
                                            }
                                        }
                                    }
                                }

                                @Override // com.taobao.tao.log.upload.FileUploadListener
                                public void onError(String str3, String str4, String str5) {
                                    StringBuilder sbC = i.c("[UDF] File upload filed! errCode：", str4, ", errMsg: ", str5, ", file:");
                                    sbC.append(str3);
                                    String string = sbC.toString();
                                    UDFUploadReplyTask.executeFailure(commandInfo, str4, str5);
                                    TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_ERROR, UploadFileType.UDF, UploadReason.SERVER_PULL, randomId);
                                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, string);
                                    tLogFileUploader.onUploadDone(false, str3);
                                    if (ErrorCode.TOKEN_REFUSE_ERROR.getValue().equals(str4) || ErrorCode.TOKEN_REPLY_ERROR.getValue().equals(str4)) {
                                        deleteFile();
                                    }
                                }

                                @Override // com.taobao.tao.log.upload.FileUploadListener
                                public void onSucessed(String str3, String str4) {
                                    if (LogFileUploadManager.ALL_DONE.equals(str3)) {
                                        deleteFile();
                                        return;
                                    }
                                    UDFUploadReplyTask.executeSuccess(commandInfo);
                                    TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_ONE_SUCCESS, UploadFileType.UDF, UploadReason.SERVER_PULL, randomId);
                                    TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, randomId, "[UDF]File upload successfully: " + str3);
                                    tLogFileUploader.onUploadDone(true, str3);
                                }
                            });
                            return Boolean.TRUE;
                        }

                        @Override // com.taobao.tao.log.uploader.service.TLogFileUploaderCallBack
                        public Boolean onFileUpload(TLogUploadFileModel tLogUploadFileModel) {
                            String str3;
                            List<String> list;
                            if (tLogUploadFileModel != null && !TextUtils.isEmpty(tLogUploadFileModel.bizCode) && (list = tLogUploadFileModel.fileList) != null && !list.isEmpty()) {
                                return fileUpload(tLogUploadFileModel);
                            }
                            String value = ErrorCode.DATA_EMPTY.getValue();
                            if (tLogUploadFileModel != null) {
                                value = tLogUploadFileModel.errCode;
                                str3 = tLogUploadFileModel.errInfo;
                            } else {
                                str3 = "[UDF] Upload file list is empty";
                            }
                            String str4 = str3;
                            String str5 = value;
                            UDFUploadReplyTask.executeFailure(commandInfo, str5, str4);
                            TLogEventHelper.uploadFailEvent(UploadFileType.UDF, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ, str5, str4, randomId);
                            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, str4);
                            return Boolean.FALSE;
                        }
                    });
                    return null;
                }
                String value = ErrorCode.NOT_IMPLEMENTED.getValue();
                String str3 = "[UDF] No Uploader for: " + str2;
                UDFUploadReplyTask.executeFailure(commandInfo, value, str3);
                TLogEventHelper.uploadFailEvent(uploadFileType, uploadReason, UploadStage.STAGE_REQ, value, str3, randomId);
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, str3);
                return null;
            }
            String value2 = ErrorCode.BIZ_ERROR.getValue();
            String str4 = "[UDF] The bizType:" + str + ", bizCode:" + str2 + " is invalid";
            UDFUploadReplyTask.executeFailure(commandInfo, value2, str4);
            TLogEventHelper.uploadFailEvent(uploadFileType, uploadReason, UploadStage.STAGE_REQ, value2, str4, randomId);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, str4);
            return null;
        } catch (Exception e) {
            String value3 = ErrorCode.CODE_EXC.getValue();
            String str5 = "[UDF] Exception: " + e.getMessage();
            UDFUploadReplyTask.executeFailure(commandInfo, value3, str5);
            TLogEventHelper.uploadFailEvent(UploadFileType.UDF, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ, value3, str5, randomId);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, randomId, e);
        }
    }
}
