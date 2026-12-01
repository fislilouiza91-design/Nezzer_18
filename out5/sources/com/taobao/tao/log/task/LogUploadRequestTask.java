package com.taobao.tao.log.task;

import ah1.d;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.request.LogUploadRequest;
import com.taobao.android.tlog.protocol.model.request.base.LogFeature;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogNative;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import com.taobao.tao.log.statistics.UploadFileType;
import com.taobao.tao.log.statistics.UploadReason;
import com.taobao.tao.log.statistics.UploadStage;
import com.taobao.tao.log.utils.TLogFileManager;
import com.taobao.tao.log.utils.TLogMultiProcessTool;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LogUploadRequestTask implements ICommandTask {
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [com.taobao.tao.log.monitor.TLogMonitor] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.taobao.tao.log.monitor.TLogMonitor] */
    /* JADX WARN: Type inference failed for: r12v7, types: [com.taobao.tao.log.monitor.TLogMonitor] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.taobao.tao.log.monitor.TLogMonitor] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.taobao.tao.log.statistics.UploadReason] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    @Override // com.taobao.tao.log.task.ICommandTask
    public ICommandTask execute(CommandInfo commandInfo) {
        CommandInfo commandInfo2;
        Exception exc;
        ?? r6;
        ?? r8;
        List<String> logsByConfig;
        TLogMultiProcessTool.notifyProcessFlushLog();
        TLogNative.appenderFlushData(false);
        try {
            LogUploadRequest logUploadRequest = new LogUploadRequest();
            logUploadRequest.parse(commandInfo.data, commandInfo);
            ?? r4 = logUploadRequest.uploadId;
            try {
                LogFeature[] logFeatureArr = logUploadRequest.logFeatures;
                Boolean bool = logUploadRequest.allowNotWifi;
                commandInfo2 = UploadFileType.LOG;
                ?? r9 = r4;
                try {
                    r4 = UploadReason.SERVER_PULL;
                    TLogEventHelper.uploadEvent(TLogEventConst.UT_TLOG_FILE_UPLOAD_REQ, commandInfo2, r4, r9);
                    TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_HANDLE, r9, "[LOG_PULL] Receive Server Request");
                    try {
                        if (bool == null) {
                            commandInfo2 = commandInfo;
                            logsByConfig = TLogFileManager.getLogsByConfig(logFeatureArr);
                            if (logsByConfig != null) {
                                if (logsByConfig.size() != 0) {
                                    ApplyTokenRequestTask.execute(commandInfo2, r9, logsByConfig, commandInfo2, null, false);
                                    return null;
                                }
                            }
                            commandInfo = commandInfo2;
                            String value = ErrorCode.UPLOAD_NO_FILE.getValue();
                            TLogEventHelper.uploadFailEvent(commandInfo2, r4, UploadStage.STAGE_REQ, value, "[LOG_PULL] Can't find the log file.", r9);
                            r4 = r9;
                            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, r4, "[LOG_PULL] Can't find the log file.");
                            LogUploadReplyTask.executeFailure(commandInfo, r4, null, value, "[LOG_PULL] Can't find the log file.", null);
                            return null;
                        }
                        try {
                            if (!bool.booleanValue() && !TLogUtils.checkNetworkIsWifi(TLogInitializer.getInstance().getContext())) {
                                String value2 = ErrorCode.UPLOAD_NOT_WIFI.getValue();
                                TLogEventHelper.uploadFailEvent(commandInfo2, r4, UploadStage.STAGE_REQ, value2, "[LOG_PULL] Need WIFI!", r9);
                                LogUploadReplyTask.executeFailure(commandInfo, r9, null, value2, "[LOG_PULL] Need WIFI!", null);
                                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, r9, "[LOG_PULL] Need WIFI!");
                                return this;
                            }
                            commandInfo2 = commandInfo;
                            try {
                                logsByConfig = TLogFileManager.getLogsByConfig(logFeatureArr);
                                if (logsByConfig != null) {
                                    try {
                                        if (logsByConfig.size() != 0) {
                                            try {
                                                ApplyTokenRequestTask.execute(commandInfo2, r9, logsByConfig, commandInfo2, null, false);
                                                return null;
                                            } catch (Exception e) {
                                                e = e;
                                                r8 = r9;
                                                exc = e;
                                                r6 = r8;
                                                String value3 = ErrorCode.CODE_EXC.getValue();
                                                String strA = d.a(exc, new StringBuilder("[LOG_PULL] Exception: "));
                                                ?? r10 = r6;
                                                TLogEventHelper.uploadFailEvent(UploadFileType.LOG, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ, value3, strA, r10);
                                                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, r10, exc);
                                                LogUploadReplyTask.executeFailure(commandInfo2, r10, null, value3, strA, null);
                                                return null;
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        r8 = r9;
                                    }
                                }
                                commandInfo = commandInfo2;
                                String value4 = ErrorCode.UPLOAD_NO_FILE.getValue();
                                TLogEventHelper.uploadFailEvent(commandInfo2, r4, UploadStage.STAGE_REQ, value4, "[LOG_PULL] Can't find the log file.", r9);
                                r4 = r9;
                                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, r4, "[LOG_PULL] Can't find the log file.");
                                LogUploadReplyTask.executeFailure(commandInfo, r4, null, value4, "[LOG_PULL] Can't find the log file.", null);
                                return null;
                            } catch (Exception e3) {
                                e = e3;
                                r4 = r9;
                                exc = e;
                                r6 = r4;
                                String value5 = ErrorCode.CODE_EXC.getValue();
                                String strA2 = d.a(exc, new StringBuilder("[LOG_PULL] Exception: "));
                                ?? r11 = r6;
                                TLogEventHelper.uploadFailEvent(UploadFileType.LOG, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ, value5, strA2, r11);
                                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, r11, exc);
                                LogUploadReplyTask.executeFailure(commandInfo2, r11, null, value5, strA2, null);
                                return null;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            commandInfo2 = commandInfo;
                            r8 = r9;
                            exc = e;
                            r6 = r8;
                            String value6 = ErrorCode.CODE_EXC.getValue();
                            String strA3 = d.a(exc, new StringBuilder("[LOG_PULL] Exception: "));
                            ?? r12 = r6;
                            TLogEventHelper.uploadFailEvent(UploadFileType.LOG, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ, value6, strA3, r12);
                            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, r12, exc);
                            LogUploadReplyTask.executeFailure(commandInfo2, r12, null, value6, strA3, null);
                            return null;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        exc = e;
                        r6 = r4;
                    }
                } catch (Exception e6) {
                    e = e6;
                    commandInfo2 = commandInfo;
                }
            } catch (Exception e7) {
                e = e7;
                commandInfo2 = commandInfo;
            }
        } catch (Exception e8) {
            commandInfo2 = commandInfo;
            exc = e8;
            r6 = "";
        }
        String value7 = ErrorCode.CODE_EXC.getValue();
        String strA4 = d.a(exc, new StringBuilder("[LOG_PULL] Exception: "));
        ?? r13 = r6;
        TLogEventHelper.uploadFailEvent(UploadFileType.LOG, UploadReason.SERVER_PULL, UploadStage.STAGE_REQ, value7, strA4, r13);
        TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, r13, exc);
        LogUploadReplyTask.executeFailure(commandInfo2, r13, null, value7, strA4, null);
        return null;
    }
}
