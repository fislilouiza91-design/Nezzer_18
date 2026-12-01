package j3;

import anet.channel.status.NetworkStatusHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements NetworkStatusHelper.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f56894a;

    public b(c cVar) {
        this.f56894a = cVar;
    }

    @Override // anet.channel.status.NetworkStatusHelper.b
    public final void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        c cVar = this.f56894a;
        cVar.f56906c.f56913b = 0.0d;
        c.f56900i = 0L;
        cVar.b();
    }
}
