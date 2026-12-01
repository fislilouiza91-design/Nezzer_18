package androidx.core.app;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.a f2226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2227b;

    public d(g.a aVar, Object obj) {
        this.f2226a = aVar;
        this.f2227b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2226a.f2247a = this.f2227b;
    }
}
