package wf1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f72045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f72046b;

    public e(b bVar, Object obj) {
        this.f72045a = bVar;
        this.f72046b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f72045a;
        Object obj = this.f72046b;
        bVar.f72025b = obj;
        eg1.c.a aVar = bVar.f72032i;
        if (aVar != null) {
            aVar.a(obj);
        }
    }
}
