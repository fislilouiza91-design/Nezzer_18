package com.taobao.tao.log.interceptor;

import android.content.Context;
import android.util.Base64;
import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.message.MessageInfo;
import com.taobao.tao.log.message.MessageSender;
import com.taobao.tao.log.utils.TLogThreadPool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RealTimeLogMessageManager {
    private static final int CLIENT_REAL_TIME_LOG_RES = 5;
    private static final int CLIENT_STATUS = 8;
    private static final int SERVER_QUERY_STATUS = 7;
    private static final int SERVER_REAL_TIME_LOG = 4;
    private static final String TAG = "RealTimeMessageManager";
    private static MessageSender messageSender;

    @Keep
    public static class ServerMessage {
        public int command;
        public String data;
    }

    private static void handleServerMessage(ServerMessage serverMessage) {
        int i = serverMessage.command;
        if (i == 4) {
            sendConfigAck(RealTimeLogManager.handleConfig(TLogInitializer.getInstance().getContext(), serverMessage.data));
        } else {
            if (i != 7) {
                return;
            }
            sendStatus();
        }
    }

    public static boolean init(Context context) {
        try {
            if (messageSender == null) {
                return false;
            }
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = context;
            messageInfo.accsServiceId = TLogInitializer.getInstance().realtimeAccsServiceId;
            messageSender.init(messageInfo);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onReceiveMessage$0(byte[] bArr) {
        try {
            byte[] bArrDecode = Base64.decode(bArr, 0);
            if (bArrDecode == null || bArrDecode.length == 0) {
                return;
            }
            ServerMessage serverMessage = (ServerMessage) JSON.parseObject(bArrDecode, ServerMessage.class, new Feature[0]);
            if (serverMessage == null) {
                new String(bArrDecode);
            } else {
                handleServerMessage(serverMessage);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendCommand$1(int i, String str) {
        try {
            ServerMessage serverMessage = new ServerMessage();
            serverMessage.command = i;
            serverMessage.data = str;
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.context = TLogInitializer.getInstance().getContext();
            messageInfo.accsServiceId = TLogInitializer.getInstance().realtimeAccsServiceId;
            messageInfo.content = JSON.toJSONString(serverMessage);
            messageSender.sendMsg(messageInfo);
        } catch (Exception unused) {
        }
    }

    public static void onReceiveMessage(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        TLogThreadPool.getInstance().execute(new au0.b(bArr, 2));
    }

    private static void sendCommand(final int i, final String str) {
        if (messageSender != null) {
            String.format("Send {command: %d, data: %S} to server", Integer.valueOf(i), str);
            TLogThreadPool.getInstance().execute(new Runnable() { // from class: com.taobao.tao.log.interceptor.a
                @Override // java.lang.Runnable
                public final void run() {
                    RealTimeLogMessageManager.lambda$sendCommand$1(i, str);
                }
            });
        }
    }

    public static void sendConfigAck(int i) {
        sendCommand(5, String.valueOf(i));
    }

    public static void sendRealTimeStop(int i) {
        sendCommand(8, String.valueOf(i));
    }

    public static void sendStatus() {
        sendCommand(8, String.valueOf(RealTimeLogManager.lastStatus));
    }

    public static void setMessageSender(MessageSender messageSender2) {
        if (messageSender == null) {
            messageSender = messageSender2;
        }
    }
}
