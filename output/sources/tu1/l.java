package tu1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.alibaba.aliexpresshd.notification.headsup.scene.c f69810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f69811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f69812c = true;

    public l(com.alibaba.aliexpresshd.notification.headsup.scene.c cVar, j jVar) {
        this.f69810a = cVar;
        this.f69811b = jVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f69810a == lVar.f69810a && this.f69811b.equals(lVar.f69811b);
    }

    public final int hashCode() {
        return this.f69811b.f69807d.hashCode() + this.f69810a.hashCode();
    }
}
