package com.taobao.tao.log.message;

import android.content.Context;
import com.taobao.android.tlog.protocol.TLogSecret;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.tao.log.CommandDataCenter;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.task.PullTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SendMessage {
    private static String TAG = "SendMessage";

    public static void pull(Context context) {
        MessageSender messageSender = TLogInitializer.getInstance().getMessageSender();
        if (messageSender != null) {
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = context;
            messageInfo.appKey = TLogInitializer.getInstance().getAppkey();
            messageInfo.ttid = TLogInitializer.getInstance().getTtid();
            messageInfo.deviceId = TLogInitializer.getUTDID();
            MessageReponse messageReponsePullMsg = messageSender.pullMsg(messageInfo);
            if (messageReponsePullMsg == null || messageReponsePullMsg.result == null) {
                return;
            }
            PullTask.getInstance().handle(messageReponsePullMsg);
        }
    }

    public static void send(Context context, RequestResult requestResult) {
        send(context, requestResult, Boolean.FALSE);
    }

    public static void send(Context context, RequestResult requestResult, Boolean bool) {
        String str;
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_SEND_COUNT, requestResult.sessionId, "[SendMessage] 开始发送消息");
        MessageInfo messageInfo = new MessageInfo();
        messageInfo.context = context;
        messageInfo.content = requestResult.content;
        messageInfo.appKey = TLogInitializer.getInstance().getAppkey();
        messageInfo.ttid = TLogInitializer.getInstance().getTtid();
        messageInfo.deviceId = TLogInitializer.getUTDID();
        messageInfo.publicKeyDigest = TLogSecret.getInstance().getRsaMd5Value();
        MessageSender messageSender = TLogInitializer.getInstance().getMessageSender();
        if (messageSender == null) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_SEND, "SEND MESSAGE", "发送消息失败，因为没有实现消息服务");
            return;
        }
        MessageReponse messageReponseSendStartUp = bool.booleanValue() ? messageSender.sendStartUp(messageInfo) : messageSender.sendMsg(messageInfo);
        if (messageReponseSendStartUp == null || (str = messageReponseSendStartUp.result) == null) {
            return;
        }
        CommandDataCenter.getInstance().onData(messageReponseSendStartUp.serviceId, messageReponseSendStartUp.userId, messageReponseSendStartUp.dataId, str.getBytes());
    }
}
