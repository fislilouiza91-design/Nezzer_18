package mh1;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.firebase.encoders.annotations.Encodable;
import com.lazada.msg.ui.data.model.CardType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends i {
    public final long a;
    public final long b;
    public final com.google.android.datatransport.cct.internal.b c;
    public final Integer d;
    public final String e;
    public final ArrayList f;
    public final QosTier g;

    public e() {
        throw null;
    }

    public e(long j, long j2, com.google.android.datatransport.cct.internal.b bVar, Integer num, String str, ArrayList arrayList, QosTier qosTier) {
        this.a = j;
        this.b = j2;
        this.c = bVar;
        this.d = num;
        this.e = str;
        this.f = arrayList;
        this.g = qosTier;
    }

    @Override // mh1.i
    @Nullable
    public final ClientInfo a() {
        return this.c;
    }

    @Override // mh1.i
    @Nullable
    @Encodable.Field(name = "logEvent")
    public final List<h> b() {
        return this.f;
    }

    @Override // mh1.i
    @Nullable
    public final Integer c() {
        return this.d;
    }

    @Override // mh1.i
    @Nullable
    public final String d() {
        return this.e;
    }

    @Override // mh1.i
    @Nullable
    public final QosTier e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.a != iVar.f() || this.b != iVar.g()) {
            return false;
        }
        com.google.android.datatransport.cct.internal.b bVar = this.c;
        if (bVar == null) {
            if (iVar.a() != null) {
                return false;
            }
        } else if (!bVar.equals(iVar.a())) {
            return false;
        }
        Integer num = this.d;
        if (num == null) {
            if (iVar.c() != null) {
                return false;
            }
        } else if (!num.equals(iVar.c())) {
            return false;
        }
        String str = this.e;
        if (str == null) {
            if (iVar.d() != null) {
                return false;
            }
        } else if (!str.equals(iVar.d())) {
            return false;
        }
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            if (iVar.b() != null) {
                return false;
            }
        } else if (!arrayList.equals(iVar.b())) {
            return false;
        }
        QosTier qosTier = this.g;
        if (qosTier == null) {
            return iVar.e() == null;
        }
        return qosTier.equals(iVar.e());
    }

    @Override // mh1.i
    public final long f() {
        return this.a;
    }

    @Override // mh1.i
    public final long g() {
        return this.b;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j2 = this.b;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        com.google.android.datatransport.cct.internal.b bVar = this.c;
        int iHashCode = (i2 ^ (bVar == null ? 0 : bVar.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        ArrayList arrayList = this.f;
        int iHashCode4 = (iHashCode3 ^ (arrayList == null ? 0 : arrayList.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        QosTier qosTier = this.g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }
}
