package d3;

import android.text.TextUtils;
import anet.channel.detect.LimitedQueue;
import anet.channel.status.NetworkStatusHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements NetworkStatusHelper.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f12762a;

    public p(q qVar) {
        this.f12762a = qVar;
    }

    @Override // anet.channel.status.NetworkStatusHelper.b
    public final void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (anet.channel.b.W0()) {
            String strC = NetworkStatusHelper.c(networkStatus);
            if (TextUtils.isEmpty(strC) || !strC.equalsIgnoreCase(this.f12762a.f12767c)) {
                return;
            }
            this.f12762a.f12765a = new LimitedQueue<>(10);
            this.f12762a.f12766b = new LimitedQueue<>(10);
            this.f12762a.f12767c = strC;
        }
    }
}
