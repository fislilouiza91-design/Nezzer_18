package androidx.core.app;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f2234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g.a f2235b;

    public e(Application application, g.a aVar) {
        this.f2234a = application;
        this.f2235b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2234a.unregisterActivityLifecycleCallbacks(this.f2235b);
    }
}
