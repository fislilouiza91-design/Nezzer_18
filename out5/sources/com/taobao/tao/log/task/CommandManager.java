package com.taobao.tao.log.task;

import android.text.TextUtils;
import com.taobao.android.tlog.protocol.TLogReply;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CommandManager {
    private String TAG;
    private ConcurrentHashMap<String, ICommandTask> commandTasks;

    public static class SingletonHolder {
        private static final CommandManager INSTANCE = new CommandManager();

        private SingletonHolder() {
        }
    }

    public static final CommandManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void addCommandTaskListener(String str, ICommandTask iCommandTask) {
        this.commandTasks.put(str, iCommandTask);
    }

    public void dealCommandData(byte[] bArr, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            TLogEventHelper.errorEvent(TLogEventConst.UT_TLOG_CMD_PARSE_ERR, ErrorCode.DATA_EMPTY, "dealCommandData content is null");
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "MESSAGE IS NULL");
            return;
        }
        try {
            StringBuilder sb = new StringBuilder("dealCommandData serverID = ");
            sb.append(str3);
            sb.append(", content = ");
            sb.append(str);
            CommandInfo commandInfo = TLogReply.getInstance().parseCommandInfo(bArr, str, str2, str3);
            if (commandInfo == null) {
                TLogEventHelper.errorEvent(TLogEventConst.UT_TLOG_CMD_PARSE_ERR, ErrorCode.DATA_EMPTY, "commandInfo is null");
                TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, "CommandInfo is null");
                return;
            }
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_REVEIVE, "RECEIVE MESSAGE", "接收消息后，基础信息解析完成");
            if (commandInfo.msgType.equals("NOTIFY")) {
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_REVEIVE, "RECEIVE MESSAGE", "接收到notify消息，开始拉任务");
                PullTask.getInstance().pull();
            }
            ICommandTask iCommandTask = this.commandTasks.get(commandInfo.opCode);
            if (iCommandTask == null) {
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_REVEIVE, "RECEIVE MESSAGE", "没有对应的任务存在，opcode=" + commandInfo.opCode);
                return;
            }
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_REVEIVE, "RECEIVE MESSAGE", "开始处理任务，opcode=" + commandInfo.opCode);
            TLogEventHelper.event(TLogEventConst.UT_TLOG_CMD_EXECUTE, TLogEventConst.PARAM_OP_CODE, commandInfo.opCode);
            iCommandTask.execute(commandInfo);
        } catch (Exception e) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, this.TAG, e);
            TLogEventHelper.errorEvent(TLogEventConst.UT_TLOG_CMD_EXECUTE_ERR, ErrorCode.CODE_EXC, e.getMessage());
        }
    }

    public void init() {
        addCommandTaskListener("RDWP_APPLY_UPLOAD_TOKEN_REPLY", new ApplyTokenReplyTask());
        addCommandTaskListener("RDWP_APPLY_UPLOAD_REPLY", new ApplyUploadFileReplyTask());
        addCommandTaskListener("RDWP_LOG_UPLOAD", new LogUploadRequestTask());
        addCommandTaskListener("RDWP_LOG_CONFIGURE", new LogConfigRequestTask());
        addCommandTaskListener("RDWP_USER_DEFINED_UPLOAD", new UDFUploadRequestTask());
    }

    private CommandManager() {
        this.TAG = "TLOG.CommandManager";
        this.commandTasks = new ConcurrentHashMap<>();
    }
}
