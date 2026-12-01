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

    private static void addPendingAppMsgs(long j, Message message, IMessageCallback iMessageCallback) {
        Map<Long, List<WrapMsg>> map = pendingAppMsgs;
        synchronized (map) {
            try {
                List<WrapMsg> arrayList = map.get(Long.valueOf(j));
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(Long.valueOf(j), arrayList);
                }
                arrayList.add(new WrapMsg(message, iMessageCallback));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void flushMessages(long j) {
        IIpcChannel clientChannel = IpcChannelManager.getInstance().getClientChannel(j);
        Map<Long, List<WrapMsg>> map = pendingAppMsgs;
        synchronized (map) {
            try {
                List<WrapMsg> list = map.get(Long.valueOf(j));
                PLogger.d(LOG_TAG, "flushMessages: " + j + " msgSize: " + (list == null ? 0 : list.size()));
                if (list != null) {
                    for (WrapMsg wrapMsg : list) {
                        sendMsg(clientChannel, IpcMessageConstants.BIZ_APP, wrapMsg.getMsg(), wrapMsg.getCallback());
                    }
                }
                pendingAppMsgs.remove(Long.valueOf(j));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void removeToken(long j) {
        pendingAppMsgs.remove(Long.valueOf(j));
    }

    private static void sendMsg(IIpcChannel iIpcChannel, String str, Message message) {
        sendMsg(iIpcChannel, str, message, null);
    }

    public static void sendMsgToAllClient(String str, int i, Bundle bundle) {
        sendMsgToAllClient(str, i, bundle, null);
    }

    public static void sendMsgToClient(int i, String str, int i2, Bundle bundle) {
        sendMsgToClient(i, str, i2, bundle, null);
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
        } catch (RemoteException e) {
            PLogger.e(LOG_TAG, "IpcMsgServer send error " + Log.getStackTraceString(e));
            if (iMessageCallback != null) {
                iMessageCallback.onFail(e.getMessage());
            }
        }
    }

    public static void sendMsgToAllClient(String str, int i, Bundle bundle, IMessageCallback iMessageCallback) {
        if (i == 4) {
            PLogger.w(LOG_TAG, "send SERVER_MSG_FORCE_FINISH with stack: " + Log.getStackTraceString(new Throwable("Just Print")));
        }
        Message message = new Message();
        message.what = i;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong(IpcMessageConstants.EXTRA_START_TIME, SystemClock.elapsedRealtime());
        bundle.setClassLoader(IpcServerUtils.class.getClassLoader());
        message.setData(bundle);
        for (int i2 = 1; i2 <= 5; i2++) {
            long j = i2;
            IIpcChannel clientChannel = IpcChannelManager.getInstance().getClientChannel(j);
            if (clientChannel == null) {
                PLogger.d(LOG_TAG, "sendMsgToClient (pending) " + i + " token: " + i2);
                addPendingAppMsgs(j, message, iMessageCallback);
            } else {
                PLogger.d(LOG_TAG, "sendMsgToClient (direct) " + i + " token: " + i2);
                sendMsg(clientChannel, str, message, iMessageCallback);
            }
        }
    }

    public static void sendMsgToClient(int i, String str, int i2, Bundle bundle, IMessageCallback iMessageCallback) {
        if (i2 == 4) {
            PLogger.w(LOG_TAG, "send SERVER_MSG_FORCE_FINISH with stack: " + Log.getStackTraceString(new Throwable("Just Print")));
        }
        Message message = new Message();
        message.what = i2;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong(IpcMessageConstants.EXTRA_START_TIME, SystemClock.elapsedRealtime());
        bundle.setClassLoader(IpcServerUtils.class.getClassLoader());
        message.setData(bundle);
        long j = i;
        IIpcChannel clientChannel = IpcChannelManager.getInstance().getClientChannel(j);
        if (clientChannel == null) {
            PLogger.d(LOG_TAG, "sendMsgToClient (pending) " + i2 + " token: " + i);
            addPendingAppMsgs(j, message, iMessageCallback);
            return;
        }
        PLogger.d(LOG_TAG, "sendMsgToClient (direct) " + i2 + " token: " + i);
        sendMsg(clientChannel, str, message, iMessageCallback);
    }
}
