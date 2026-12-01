package androidx.core.app;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f1706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g.a f1707b;

    public e(Application application, g.a aVar) {
        this.f1706a = application;
        this.f1707b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1706a.unregisterActivityLifecycleCallbacks(this.f1707b);
    }
}
