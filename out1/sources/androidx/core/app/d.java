package androidx.core.app;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.a f1698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1699b;

    public d(g.a aVar, Object obj) {
        this.f1698a = aVar;
        this.f1699b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1698a.f1719a = this.f1699b;
    }
}
