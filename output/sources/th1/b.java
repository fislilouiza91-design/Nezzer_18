package th1;

import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f69287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nh1.s f69288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nh1.m f69289c;

    public b(long j12, nh1.s sVar, nh1.m mVar) {
        this.f69287a = j12;
        if (sVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f69288b = sVar;
        if (mVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f69289c = mVar;
    }

    @Override // th1.g
    public final nh1.m a() {
        return this.f69289c;
    }

    @Override // th1.g
    public final long b() {
        return this.f69287a;
    }

    @Override // th1.g
    public final nh1.s c() {
        return this.f69288b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f69287a == gVar.b() && this.f69288b.equals(gVar.c()) && this.f69289c.equals(gVar.a());
    }

    public final int hashCode() {
        long j12 = this.f69287a;
        return ((((((int) (j12 ^ (j12 >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f69288b.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f69289c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f69287a + ", transportContext=" + this.f69288b + ", event=" + this.f69289c + "}";
    }
}
