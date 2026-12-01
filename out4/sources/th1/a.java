package th1;

import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends e {
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    public a(int i, long j, int i2, int i3, long j2) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }

    @Override // th1.e
    public final int a() {
        return this.d;
    }

    @Override // th1.e
    public final long b() {
        return this.e;
    }

    @Override // th1.e
    public final int c() {
        return this.c;
    }

    @Override // th1.e
    public final int d() {
        return this.f;
    }

    @Override // th1.e
    public final long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.b == eVar.e() && this.c == eVar.c() && this.d == eVar.a() && this.e == eVar.b() && this.f == eVar.d();
    }

    public final int hashCode() {
        long j = this.b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.c) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.d) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j2 = this.e;
        return this.f ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.b);
        sb.append(", loadBatchSize=");
        sb.append(this.c);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.d);
        sb.append(", eventCleanUpAge=");
        sb.append(this.e);
        sb.append(", maxBlobByteSizePerRow=");
        return com.alibaba.fastjson.serializer.b.c(this.f, "}", sb);
    }
}
