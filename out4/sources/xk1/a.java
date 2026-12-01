package xk1;

import androidx.annotation.NonNull;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends g {
    public final String a;
    public final long b;
    public final long c;

    public a(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    @Override // xk1.g
    @NonNull
    public final String a() {
        return this.a;
    }

    @Override // xk1.g
    @NonNull
    public final long b() {
        return this.c;
    }

    @Override // xk1.g
    @NonNull
    public final long c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a.equals(gVar.a()) && this.b == gVar.c() && this.c == gVar.b();
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j = this.b;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j2 = this.c;
        return i ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationTokenResult{token=");
        sb.append(this.a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.b);
        sb.append(", tokenCreationTimestamp=");
        return a50.a.d(sb, this.c, "}");
    }
}
