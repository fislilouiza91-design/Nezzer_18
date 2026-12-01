package androidx.credentials;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e1 implements d61.f.a, zg0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2607a;

    @Override // zg0.d
    public void onConfigUpdate(String str) {
        vw.h.a(str);
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        d61.f.e eVar = (d61.f.e) bVar;
        switch (this.f2607a) {
            case 1:
                return com.aliexpress.sky.user.manager.z.b(eVar);
            default:
                return gu.b.a(eVar);
        }
    }
}
