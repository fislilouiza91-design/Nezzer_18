package nh1;

import com.google.firebase.messaging.Constants;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends r {
    public final j a;
    public final String b = Constants.FirelogAnalytics.FCM_LOG_SOURCE;
    public final kh1.a c;
    public final android.taobao.windvane.jsbridge.api.a d;
    public final kh1.b e;

    public i(j jVar, kh1.a aVar, android.taobao.windvane.jsbridge.api.a aVar2, kh1.b bVar) {
        this.a = jVar;
        this.c = aVar;
        this.d = aVar2;
        this.e = bVar;
    }

    @Override // nh1.r
    public final kh1.b a() {
        return this.e;
    }

    @Override // nh1.r
    public final kh1.c<?> b() {
        return this.c;
    }

    @Override // nh1.r
    public final android.taobao.windvane.jsbridge.api.a c() {
        return this.d;
    }

    @Override // nh1.r
    public final s d() {
        return this.a;
    }

    @Override // nh1.r
    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.a.equals(rVar.d()) && this.b.equals(rVar.e()) && this.c.equals(rVar.b()) && this.d.equals(rVar.c()) && this.e.equals(rVar.a());
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.b.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.c.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.d.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.e.hashCode();
    }

    public final String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }
}
