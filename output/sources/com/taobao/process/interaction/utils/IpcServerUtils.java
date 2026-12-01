package com.taobao.process.interaction.utils;

import android.os.Bundle;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.taobao.process.interaction.IpcChannelManager;
import com.taobao.process.interaction.api.MonitorService;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.data.IpcMessage;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.taobao.process.interaction.ipc.uniform.IIpcChannel;
import com.taobao.process.interaction.utils.log.PLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IpcServerUtils {
    public static final String LOG_TAG = ":IpcServer";
    private static final Map<Long, List<WrapMsg>> pendingAppMsgs = new HashMap();

    public static class WrapMsg {
        private IMessageCallback mCallback;
        private Message mMessage;

        public WrapMsg(Message message, IMessageCallback iMessageCallback) {
            this.mMessage = message;
            this.mCallback = iMessageCallback;
        }

        public IMessageCallback getCallback() {
            return this.mCallback;
        }

        public Message getMsg() {
            return this.mMessage;
        }
    }

    private static void addPendingAppMsgs(long j12, Message message, IMessageCallback iMessageCallback) {
        Map<Long, List<WrapMsg>> map = pendingAppMsgs;
        synchronized (map) {
            try {
                List<WrapMsg> arrayList = map.get(Long.valueOf(j12));
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(Long.valueOf(j12), arrayList);
                }
                arrayList.add(new WrapMsg(message, iMessageCallback));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void flushMessages(long j12) {
        IIpcChannel clientChannel = IpcChannelManager.getInstance().getClientChannel(j12);
        Map<Long, List<WrapMsg>> map = pendingAppMsgs;
        synchronized (map) {
            try {
                List<WrapMsg> list = map.get(Long.valueOf(j12));
                PLogger.d(LOG_TAG, "flushMessages: " + j12 + " msgSize: " + (list == null ? 0 : list.size()));
                if (list != null) {
                    for (WrapMsg wrapMsg : list) {
                        sendMsg(clientChannel, IpcMessageConstants.BIZ_APP, wrapMsg.getMsg(), wrapMsg.getCallback());
                    }
                }
                pendingAppMsgs.remove(Long.valueOf(j12));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void removeToken(long j12) {
        pendingAppMsgs.remove(Long.valueOf(j12));
    }

    private static void sendMsg(IIpcChannel iIpcChannel, String str, Message message) {
        sendMsg(iIpcChannel, str, message, null);
    }

    public static void sendMsgToAllClient(String str, int i12, Bundle bundle) {
        sendMsgToAllClient(str, i12, bundle, null);
    }

    public static void sendMsgToClient(int i12, String str, int i13, Bundle bundle) {
        sendMsgToClient(i12, str, i13, bundle, null);
    }

    private static void sendMsg(IIpcChannel iIpcChannel, String str, Message message, IMessageCallback iMessageCallback) {
        if (iIpcChannel == null) {
            return;
        }
        IpcMessage ipcMessage = new IpcMessage();
        ipcMessage.biz = str;
        ipcMessage.bizMsg = message;
        int parcelSizeInBytes = ProcessUtils.getParcelSizeInBytes(ipcMessage);
        PLogger.e(LOG_TAG, "sendMsgToClient start ipc call. message=[" + ipcMessage.biz + "], size:" + parcelSizeInBytes);
        ((MonitorService) PRProxy.get(MonitorService.class)).monitorMessageStartCount(parcelSizeInBytes);
        try {
            iIpcChannel.sendMessage(ipcMessage);
            if (iMessageCallback != null) {
                iMessageCallback.onSuccess();
            }
        } catch (RemoteException e12) {
            PLogger.e(LOG_TAG, "IpcMsgServer send error " + Log.getStackTraceString(e12));
            if (iMessageCallback != null) {
                iMessageCallback.onFail(e12.getMessage());
            }
        }
    }

    public static void sendMsgToAllClient(String str, int i12, Bundle bundle, IMessageCallback iMessageCallback) {
        if (i12 == 4) {
            PLogger.w(LOG_TAG, "send SERVER_MSG_FORCE_FINISH with stack: " + Log.getStackTraceString(new Throwable("Just Print")));
        }
        Message message = new Message();
        message.what = i12;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("startTime", SystemClock.elapsedRealtime());
        bundle.setClassLoader(IpcServerUtils.class.getClassLoader());
        message.setData(bundle);
        for (int i13 = 1; i13 <= 5; i13++) {
            long j12 = i13;
            IIpcChannel clientChannel = IpcChannelManager.getInstance().getClientChannel(j12);
            if (clientChannel == null) {
                PLogger.d(LOG_TAG, "sendMsgToClient (pending) " + i12 + " token: " + i13);
                addPendingAppMsgs(j12, message, iMessageCallback);
            } else {
                PLogger.d(LOG_TAG, "sendMsgToClient (direct) " + i12 + " token: " + i13);
                sendMsg(clientChannel, str, message, iMessageCallback);
            }
        }
    }

    public static void sendMsgToClient(int i12, String str, int i13, Bundle bundle, IMessageCallback iMessageCallback) {
        if (i13 == 4) {
            PLogger.w(LOG_TAG, "send SERVER_MSG_FORCE_FINISH with stack: " + Log.getStackTraceString(new Throwable("Just Print")));
        }
        Message message = new Message();
        message.what = i13;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("startTime", SystemClock.elapsedRealtime());
        bundle.setClassLoader(IpcServerUtils.class.getClassLoader());
        message.setData(bundle);
        long j12 = i12;
        IIpcChannel clientChannel = IpcChannelManager.getInstance().getClientChannel(j12);
        if (clientChannel == null) {
            PLogger.d(LOG_TAG, "sendMsgToClient (pending) " + i13 + " token: " + i12);
            addPendingAppMsgs(j12, message, iMessageCallback);
            return;
        }
        PLogger.d(LOG_TAG, "sendMsgToClient (direct) " + i13 + " token: " + i12);
        sendMsg(clientChannel, str, message, iMessageCallback);
    }
}
