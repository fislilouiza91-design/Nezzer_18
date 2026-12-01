package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat.f;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.o f3076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f3080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.n f3081f;

    public o(int i10, int i11, Bundle bundle, MediaBrowserServiceCompat.n nVar, MediaBrowserServiceCompat.o oVar, String str) {
        this.f3081f = nVar;
        this.f3076a = oVar;
        this.f3077b = i10;
        this.f3078c = str;
        this.f3079d = i11;
        this.f3080e = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.f fVar;
        MediaBrowserServiceCompat.o oVar = this.f3076a;
        IBinder binder = oVar.f3041a.getBinder();
        MediaBrowserServiceCompat.n nVar = this.f3081f;
        MediaBrowserServiceCompat.this.mConnections.remove(binder);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
        Iterator<MediaBrowserServiceCompat.f> it = mediaBrowserServiceCompat.mPendingConnections.iterator();
        while (true) {
            fVar = null;
            if (!it.hasNext()) {
                break;
            }
            MediaBrowserServiceCompat.f next = it.next();
            if (next.f3018c == this.f3077b) {
                if (TextUtils.isEmpty(this.f3078c) || this.f3079d <= 0) {
                    fVar = mediaBrowserServiceCompat.new f(next.f3016a, next.f3017b, next.f3018c, this.f3080e, oVar);
                }
                it.remove();
                break;
            }
        }
        if (fVar == null) {
            fVar = mediaBrowserServiceCompat.new f(this.f3078c, this.f3079d, this.f3077b, this.f3080e, oVar);
        }
        mediaBrowserServiceCompat.mConnections.put(binder, fVar);
        try {
            binder.linkToDeath(fVar, 0);
        } catch (RemoteException unused) {
        }
    }
}
