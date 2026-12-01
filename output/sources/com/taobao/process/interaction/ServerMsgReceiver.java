package com.taobao.process.interaction;

import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.process.interaction.api.IpcMessageHandler;
import com.taobao.process.interaction.data.IpcMessage;
import com.taobao.process.interaction.ipc.uniform.IIpcChannel;
import com.taobao.process.interaction.utils.IpcServerUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ServerMsgReceiver {
    private static final String TAG = "ServerMsgReceiver";
    private static ServerMsgReceiver instance;
    private final Bundle EMPTY = new Bundle();
    private final Map<String, List<IpcMessageHandler>> bizMaps = new HashMap();

    private ServerMsgReceiver() {
        IpcChannelManager.getInstance().registerClientListener(new IpcChannelManager.ClientListener() { // from class: com.taobao.process.interaction.ServerMsgReceiver.1
            @Override // com.taobao.process.interaction.IpcChannelManager.ClientListener
            public void onRegister(long j12, IIpcChannel iIpcChannel) {
                IpcServerUtils.flushMessages(j12);
            }

            @Override // com.taobao.process.interaction.IpcChannelManager.ClientListener
            public void onUnRegister(long j12) {
                IpcServerUtils.removeToken(j12);
            }
        });
    }

    public static ServerMsgReceiver getInstance() {
        if (instance == null) {
            synchronized (ServerMsgReceiver.class) {
                instance = new ServerMsgReceiver();
            }
        }
        return instance;
    }

    public void handleMessage(IpcMessage ipcMessage) {
        Bundle data = ipcMessage.bizMsg.getData();
        if (data == null) {
            data = this.EMPTY;
        }
        data.setClassLoader(ServerMsgReceiver.class.getClassLoader());
        String str = ipcMessage.biz;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.bizMaps) {
            try {
                List<IpcMessageHandler> list = this.bizMaps.get(str);
                if (list != null) {
                    Iterator<IpcMessageHandler> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().handleMessage(ipcMessage);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void registerBizHandler(String str, IpcMessageHandler ipcMessageHandler) {
        synchronized (this.bizMaps) {
            try {
                List<IpcMessageHandler> arrayList = this.bizMaps.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.bizMaps.put(str, arrayList);
                }
                arrayList.add(ipcMessageHandler);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unRegisterBizHandler(String str, IpcMessageHandler ipcMessageHandler) {
        Objects.toString(ipcMessageHandler);
        if (ipcMessageHandler == null) {
            return;
        }
        synchronized (this.bizMaps) {
            try {
                List<IpcMessageHandler> list = this.bizMaps.get(str);
                if (list == null) {
                    return;
                }
                list.remove(ipcMessageHandler);
                if (list.size() == 0) {
                    this.bizMaps.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
