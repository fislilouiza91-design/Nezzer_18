package mh1;

import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends j {
    public final long a;

    public f(long j) {
        this.a = j;
    }

    @Override // mh1.j
    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof j) && this.a == ((j) obj).b();
    }

    public final int hashCode() {
        long j = this.a;
        return ((int) (j ^ (j >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
    }

    public final String toString() {
        return a50.a.d(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
