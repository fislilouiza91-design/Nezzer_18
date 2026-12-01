package com.taobao.android.tlog.message;

import android.content.Context;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.message.MessageInfo;
import com.taobao.tao.log.message.MessageReponse;
import com.taobao.tao.log.message.MessageSender;
import com.taobao.tao.log.message.SenderInfo;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.statistics.ErrorCode;
import com.taobao.tao.log.statistics.TLogEventHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TLogMessage implements MessageSender {
    private static final String TAG = "tlogMessage";

    public SenderInfo getSenderInfo() {
        SenderInfo senderInfo = new SenderInfo();
        senderInfo.type = "accs";
        return senderInfo;
    }

    public void init(MessageInfo messageInfo) {
        try {
            String str = messageInfo.accsServiceId;
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_SEND, "MSG INIT", "初始化消息通道");
            GlobalClientInfo.getInstance(messageInfo.context).registerListener(str, (AccsAbstractDataListener) new TLogCommandDataCenter());
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_SEND, "MSG INIT", "初始化消息通道成功");
        } catch (Exception e) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_SEND, "MSG INIT", e);
            TLogEventHelper.errorEvent(UTConst.UT_TLOG_ACCS_INIT_ERR, ErrorCode.CODE_EXC, e.getMessage());
        }
    }

    public MessageReponse pullMsg(MessageInfo messageInfo) {
        return null;
    }

    public MessageReponse sendMsg(MessageInfo messageInfo) {
        AccsClientConfig config;
        Context context = messageInfo.context;
        String str = messageInfo.appKey;
        String str2 = messageInfo.content;
        String str3 = messageInfo.accsServiceId;
        String tag = messageInfo.accsTag;
        if ((tag == null || tag.length() <= 0) && (config = AccsClientConfig.getConfig(str)) != null) {
            tag = config.getTag();
        }
        try {
            ACCSClient.getAccsClient(tag).sendRequest(new ACCSManager.AccsRequest("userid", str3, str2.getBytes(), null));
            MessageReponse messageReponse = new MessageReponse();
            messageReponse.result = null;
            messageReponse.dataId = Constants.KEY_DATA_ID;
            messageReponse.serviceId = str3;
            messageReponse.userId = "userId";
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_SEND, "SEND MSG", "异步发送消息完成");
            return messageReponse;
        } catch (Exception e) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_SEND, "SEND MSG", e);
            TLogEventHelper.errorEvent(UTConst.UT_TLOG_ACCS_SEND_ERR, ErrorCode.CODE_EXC, e.getMessage());
            return null;
        }
    }

    public MessageReponse sendStartUp(MessageInfo messageInfo) {
        return sendMsg(messageInfo);
    }
}
