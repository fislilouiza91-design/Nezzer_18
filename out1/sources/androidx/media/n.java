package androidx.media;

import android.os.IBinder;
import android.support.v4.os.ResultReceiver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.o f3072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f3074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.n f3075d;

    public n(MediaBrowserServiceCompat.n nVar, MediaBrowserServiceCompat.o oVar, String str, ResultReceiver resultReceiver) {
        this.f3075d = nVar;
        this.f3072a = oVar;
        this.f3073b = str;
        this.f3074c = resultReceiver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f3072a.f3041a.getBinder();
        MediaBrowserServiceCompat.n nVar = this.f3075d;
        MediaBrowserServiceCompat.f fVar = MediaBrowserServiceCompat.this.mConnections.get(binder);
        if (fVar == null) {
            return;
        }
        MediaBrowserServiceCompat.this.performLoadItem(this.f3073b, fVar, this.f3074c);
    }
}
