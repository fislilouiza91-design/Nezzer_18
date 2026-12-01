package th1;

import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f69282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f69284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f69285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f69286f;

    public a(int i12, long j12, int i13, int i14, long j13) {
        this.f69282b = j12;
        this.f69283c = i12;
        this.f69284d = i13;
        this.f69285e = j13;
        this.f69286f = i14;
    }

    @Override // th1.e
    public final int a() {
        return this.f69284d;
    }

    @Override // th1.e
    public final long b() {
        return this.f69285e;
    }

    @Override // th1.e
    public final int c() {
        return this.f69283c;
    }

    @Override // th1.e
    public final int d() {
        return this.f69286f;
    }

    @Override // th1.e
    public final long e() {
        return this.f69282b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f69282b == eVar.e() && this.f69283c == eVar.c() && this.f69284d == eVar.a() && this.f69285e == eVar.b() && this.f69286f == eVar.d();
    }

    public final int hashCode() {
        long j12 = this.f69282b;
        int i12 = (((((((int) (j12 ^ (j12 >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f69283c) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f69284d) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j13 = this.f69285e;
        return this.f69286f ^ ((i12 ^ ((int) (j13 ^ (j13 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f69282b);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f69283c);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f69284d);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f69285e);
        sb2.append(", maxBlobByteSizePerRow=");
        return com.alibaba.fastjson.serializer.b.c(this.f69286f, "}", sb2);
    }
}
