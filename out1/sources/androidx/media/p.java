package androidx.media;

import android.os.IBinder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.o f3082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.n f3083b;

    public p(MediaBrowserServiceCompat.n nVar, MediaBrowserServiceCompat.o oVar) {
        this.f3083b = nVar;
        this.f3082a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f3082a.f3041a.getBinder();
        MediaBrowserServiceCompat.f fVarRemove = MediaBrowserServiceCompat.this.mConnections.remove(binder);
        if (fVarRemove != null) {
            binder.unlinkToDeath(fVarRemove, 0);
        }
    }
}
