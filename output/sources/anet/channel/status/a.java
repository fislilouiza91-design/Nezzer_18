package anet.channel.status;

import anet.channel.util.ALog;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NetworkStatusHelper.NetworkStatus f4510a;

    public a(NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f4510a = networkStatus;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkStatusHelper.NetworkStatus networkStatus;
        try {
            Iterator<NetworkStatusHelper.b> it = NetworkStatusHelper.f4509c.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                networkStatus = this.f4510a;
                if (!zHasNext) {
                    break;
                } else {
                    it.next().onNetworkStatusChanged(networkStatus);
                }
            }
            for (NetworkStatusHelper.b bVar : NetworkStatusHelper.f4508b) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                bVar.onNetworkStatusChanged(networkStatus);
                if (System.currentTimeMillis() - jCurrentTimeMillis > 500) {
                    ALog.e("awcn.NetworkStatusHelper", "call back cost too much time", null, "listener", bVar);
                }
            }
        } catch (Exception unused) {
        }
    }
}
