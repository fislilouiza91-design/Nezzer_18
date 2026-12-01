package d3;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements NetworkStatusHelper.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f12752a;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ NetworkStatusHelper.NetworkStatus f12753a;

        public a(NetworkStatusHelper.NetworkStatus networkStatus) {
            this.f12753a = networkStatus;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                NetworkStatusHelper.NetworkStatus networkStatus = this.f12753a;
                if (networkStatus != NetworkStatusHelper.NetworkStatus.NO && networkStatus != NetworkStatusHelper.NetworkStatus.NONE) {
                    n.a(m.this.f12752a, NetworkStatusHelper.c(networkStatus));
                }
            } catch (Throwable th2) {
                ALog.d("anet.MTUDetector", "MTU detecet fail.", null, th2, new Object[0]);
            }
        }
    }

    public m(n nVar) {
        this.f12752a = nVar;
    }

    @Override // anet.channel.status.NetworkStatusHelper.b
    public final void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        t3.b.c(new a(networkStatus));
    }
}
