package mk1;

import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f61939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f61940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61941c;

    public a(long j12, long j13, long j14) {
        this.f61939a = j12;
        this.f61940b = j13;
        this.f61941c = j14;
    }

    @Override // mk1.g
    public final long a() {
        return this.f61940b;
    }

    @Override // mk1.g
    public final long b() {
        return this.f61939a;
    }

    @Override // mk1.g
    public final long c() {
        return this.f61941c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f61939a == gVar.b() && this.f61940b == gVar.a() && this.f61941c == gVar.c();
    }

    public final int hashCode() {
        long j12 = this.f61939a;
        int i12 = (((int) (j12 ^ (j12 >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j13 = this.f61940b;
        int i13 = (i12 ^ ((int) (j13 ^ (j13 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j14 = this.f61941c;
        return ((int) (j14 ^ (j14 >>> 32))) ^ i13;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f61939a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f61940b);
        sb2.append(", uptimeMillis=");
        return a50.a.d(sb2, this.f61941c, "}");
    }
}
