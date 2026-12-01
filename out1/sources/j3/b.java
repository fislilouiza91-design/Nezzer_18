package j3;

import anet.channel.status.NetworkStatusHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements NetworkStatusHelper.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f14168a;

    public b(c cVar) {
        this.f14168a = cVar;
    }

    @Override // anet.channel.status.NetworkStatusHelper.b
    public final void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        c cVar = this.f14168a;
        cVar.f14180c.f14187b = 0.0d;
        c.f14174i = 0L;
        cVar.b();
    }
}
