package d3;

import anet.channel.status.NetworkStatusHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements NetworkStatusHelper.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f12699a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            bVar.f12699a.f12709f.clear();
            d dVar = bVar.f12699a;
            dVar.f12704a = 0L;
            dVar.f12708e = 0;
        }
    }

    public b(d dVar) {
        this.f12699a = dVar;
    }

    @Override // anet.channel.status.NetworkStatusHelper.b
    public final void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
        t3.b.c(new a());
    }
}
