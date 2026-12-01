package xk1;

import androidx.annotation.NonNull;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f73199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f73200c;

    public a(String str, long j12, long j13) {
        this.f73198a = str;
        this.f73199b = j12;
        this.f73200c = j13;
    }

    @Override // xk1.g
    @NonNull
    public final String a() {
        return this.f73198a;
    }

    @Override // xk1.g
    @NonNull
    public final long b() {
        return this.f73200c;
    }

    @Override // xk1.g
    @NonNull
    public final long c() {
        return this.f73199b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f73198a.equals(gVar.a()) && this.f73199b == gVar.c() && this.f73200c == gVar.b();
    }

    public final int hashCode() {
        int iHashCode = (this.f73198a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j12 = this.f73199b;
        int i12 = (iHashCode ^ ((int) (j12 ^ (j12 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j13 = this.f73200c;
        return i12 ^ ((int) (j13 ^ (j13 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f73198a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f73199b);
        sb2.append(", tokenCreationTimestamp=");
        return a50.a.d(sb2, this.f73200c, "}");
    }
}
