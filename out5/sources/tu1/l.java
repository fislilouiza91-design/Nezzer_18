package tu1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l {
    public final com.alibaba.aliexpresshd.notification.headsup.scene.c a;
    public final j b;
    public volatile boolean c = true;

    public l(com.alibaba.aliexpresshd.notification.headsup.scene.c cVar, j jVar) {
        this.a = cVar;
        this.b = jVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.a == lVar.a && this.b.equals(lVar.b);
    }

    public final int hashCode() {
        return this.b.d.hashCode() + this.a.hashCode();
    }
}
