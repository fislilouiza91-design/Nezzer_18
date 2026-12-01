package anetwork.channel.aidl.adapter;

import anet.channel.util.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (c.f4825c) {
            c.f4825c = false;
            ALog.e("anet.RemoteGetter", "binding service timeout. reset status!", null, new Object[0]);
        }
    }
}
