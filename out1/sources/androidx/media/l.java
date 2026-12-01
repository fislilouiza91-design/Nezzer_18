package androidx.media;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.o f3063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IBinder f3065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f3066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.n f3067e;

    public l(MediaBrowserServiceCompat.n nVar, MediaBrowserServiceCompat.o oVar, String str, IBinder iBinder, Bundle bundle) {
        this.f3067e = nVar;
        this.f3063a = oVar;
        this.f3064b = str;
        this.f3065c = iBinder;
        this.f3066d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f3063a.f3041a.getBinder();
        MediaBrowserServiceCompat.n nVar = this.f3067e;
        MediaBrowserServiceCompat.f fVar = MediaBrowserServiceCompat.this.mConnections.get(binder);
        if (fVar == null) {
            return;
        }
        MediaBrowserServiceCompat.this.addSubscription(this.f3064b, fVar, this.f3065c, this.f3066d);
    }
}
