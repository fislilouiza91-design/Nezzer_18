package mh1;

import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f61894a;

    public f(long j12) {
        this.f61894a = j12;
    }

    @Override // mh1.j
    public final long b() {
        return this.f61894a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof j) && this.f61894a == ((j) obj).b();
    }

    public final int hashCode() {
        long j12 = this.f61894a;
        return ((int) (j12 ^ (j12 >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
    }

    public final String toString() {
        return a50.a.d(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.f61894a, "}");
    }
}
