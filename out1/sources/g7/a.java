package g7;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f13539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f13540b;

    public a(b bVar, float f10) {
        this.f13540b = bVar;
        this.f13539a = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f10 = this.f13539a;
        if (f10 <= 0.0f || f10 > 100.0f) {
            return;
        }
        b bVar = this.f13540b;
        bVar.getClass();
        bVar.f13542b = f10;
        b bVar2 = this.f13540b;
        bVar2.d(bVar2.f13542b);
        l7.c.a().putLong("lasttimestamp", System.currentTimeMillis());
        l7.c.a().putFloat("score", this.f13539a);
        l7.c.a().commit();
    }
}
