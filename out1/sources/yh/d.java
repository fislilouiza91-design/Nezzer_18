package yh;

import uh.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.android.prefetchx.core.jsmodule.d f17338a;

    public d(com.alibaba.android.prefetchx.core.jsmodule.d dVar) {
        this.f17338a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        com.alibaba.android.prefetchx.core.jsmodule.d dVar = this.f17338a;
        if (!dVar.f9207e.d()) {
            uh.a.b.c("refresh fired, but JSModule is disabled by orange config.", new Throwable[0]);
        } else {
            if (dVar.f9209g.get()) {
                return;
            }
            f.a().f16525d.a(new e(dVar));
        }
    }
}
