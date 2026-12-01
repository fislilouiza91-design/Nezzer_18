package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.media.MediaBrowserServiceCompat.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.o f3055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f3059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.n f3060f;

    public j(int i10, int i11, Bundle bundle, MediaBrowserServiceCompat.n nVar, MediaBrowserServiceCompat.o oVar, String str) {
        this.f3060f = nVar;
        this.f3055a = oVar;
        this.f3056b = str;
        this.f3057c = i10;
        this.f3058d = i11;
        this.f3059e = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.o oVar = this.f3055a;
        IBinder binder = oVar.f3041a.getBinder();
        MediaBrowserServiceCompat.n nVar = this.f3060f;
        MediaBrowserServiceCompat.this.mConnections.remove(binder);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
        mediaBrowserServiceCompat.mCurConnection = mediaBrowserServiceCompat.new f(this.f3056b, this.f3057c, this.f3058d, this.f3059e, oVar);
        mediaBrowserServiceCompat.onGetRoot(this.f3056b, this.f3058d, this.f3059e);
        mediaBrowserServiceCompat.mCurConnection = null;
        try {
            oVar.b(2, null);
        } catch (RemoteException unused) {
        }
    }
}
