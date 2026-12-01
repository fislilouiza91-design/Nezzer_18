package com.taobao.monitor.network;

import com.taobao.monitor.annotation.UnsafeMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkSenderProxy implements INetworkSender {
    private static volatile NetworkSenderProxy singleton;
    private final List<INetworkSender> senderList = new ArrayList();

    private NetworkSenderProxy() {
    }

    public static NetworkSenderProxy instance() {
        if (singleton == null) {
            synchronized (NetworkSenderProxy.class) {
                try {
                    if (singleton == null) {
                        singleton = new NetworkSenderProxy();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return singleton;
    }

    public NetworkSenderProxy addSender(INetworkSender iNetworkSender) {
        if (iNetworkSender != null) {
            this.senderList.add(iNetworkSender);
        }
        return this;
    }

    @UnsafeMethod
    public boolean removeSender(INetworkSender iNetworkSender) {
        if (iNetworkSender != null) {
            return this.senderList.remove(iNetworkSender);
        }
        return false;
    }

    @Override // com.taobao.monitor.network.INetworkSender
    public void send(String str, String str2, boolean z12) {
        for (INetworkSender iNetworkSender : this.senderList) {
            if (iNetworkSender != null) {
                iNetworkSender.send(str, str2, z12);
            }
        }
    }

    @UnsafeMethod
    public boolean removeSender(Class cls) {
        if (cls == null) {
            return false;
        }
        Iterator<INetworkSender> it = this.senderList.iterator();
        while (it.hasNext()) {
            INetworkSender next = it.next();
            if (next != null && next.getClass() == cls) {
                it.remove();
            }
        }
        return false;
    }
}
