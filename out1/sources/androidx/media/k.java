package androidx.media;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.o f3061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.n f3062b;

    public k(MediaBrowserServiceCompat.n nVar, MediaBrowserServiceCompat.o oVar) {
        this.f3062b = nVar;
        this.f3061a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.f fVarRemove = MediaBrowserServiceCompat.this.mConnections.remove(this.f3061a.f3041a.getBinder());
        if (fVarRemove != null) {
            fVarRemove.f3021f.f3041a.getBinder().unlinkToDeath(fVarRemove, 0);
        }
    }
}
