package mh1;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends h {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final com.google.android.datatransport.cct.internal.c g;

    public static final class a extends h.a {
        public Long a;
        public Integer b;
        public Long c;
        public byte[] d;
        public String e;
        public Long f;
        public com.google.android.datatransport.cct.internal.c g;
    }

    public d(long j, Integer num, long j2, byte[] bArr, String str, long j3, com.google.android.datatransport.cct.internal.c cVar) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = cVar;
    }

    @Override // mh1.h
    @Nullable
    public final Integer a() {
        return this.b;
    }

    @Override // mh1.h
    public final long b() {
        return this.a;
    }

    @Override // mh1.h
    public final long c() {
        return this.c;
    }

    @Override // mh1.h
    @Nullable
    public final NetworkConnectionInfo d() {
        return this.g;
    }

    @Override // mh1.h
    @Nullable
    public final byte[] e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.a != hVar.b()) {
            return false;
        }
        Integer num = this.b;
        if (num == null) {
            if (hVar.a() != null) {
                return false;
            }
        } else if (!num.equals(hVar.a())) {
            return false;
        }
        if (this.c != hVar.c()) {
            return false;
        }
        if (!Arrays.equals(this.d, hVar instanceof d ? ((d) hVar).d : hVar.e())) {
            return false;
        }
        String str = this.e;
        if (str == null) {
            if (hVar.f() != null) {
                return false;
            }
        } else if (!str.equals(hVar.f())) {
            return false;
        }
        if (this.f != hVar.g()) {
            return false;
        }
        com.google.android.datatransport.cct.internal.c cVar = this.g;
        if (cVar == null) {
            return hVar.d() == null;
        }
        return cVar.equals(hVar.d());
    }

    @Override // mh1.h
    @Nullable
    public final String f() {
        return this.e;
    }

    @Override // mh1.h
    public final long g() {
        return this.f;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j2 = this.c;
        int iHashCode2 = (((iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ Arrays.hashCode(this.d)) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j3 = this.f;
        int i2 = (iHashCode3 ^ ((int) (j3 ^ (j3 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        com.google.android.datatransport.cct.internal.c cVar = this.g;
        return i2 ^ (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }
}
