package anet.channel.status;

import anet.channel.util.ALog;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NetworkStatusHelper.NetworkStatus f3971a;

    public a(NetworkStatusHelper.NetworkStatus networkStatus) {
        this.f3971a = networkStatus;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkStatusHelper.NetworkStatus networkStatus;
        try {
            Iterator<NetworkStatusHelper.b> it = NetworkStatusHelper.f3970c.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                networkStatus = this.f3971a;
                if (!zHasNext) {
                    break;
                } else {
                    it.next().onNetworkStatusChanged(networkStatus);
                }
            }
            for (NetworkStatusHelper.b bVar : NetworkStatusHelper.f3969b) {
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
