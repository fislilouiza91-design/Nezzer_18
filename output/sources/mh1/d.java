package mh1;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f61873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f61874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f61876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f61878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.datatransport.cct.internal.c f61879g;

    public static final class a extends h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f61880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f61881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f61882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f61883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f61884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f61885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public com.google.android.datatransport.cct.internal.c f61886g;
    }

    public d(long j12, Integer num, long j13, byte[] bArr, String str, long j14, com.google.android.datatransport.cct.internal.c cVar) {
        this.f61873a = j12;
        this.f61874b = num;
        this.f61875c = j13;
        this.f61876d = bArr;
        this.f61877e = str;
        this.f61878f = j14;
        this.f61879g = cVar;
    }

    @Override // mh1.h
    @Nullable
    public final Integer a() {
        return this.f61874b;
    }

    @Override // mh1.h
    public final long b() {
        return this.f61873a;
    }

    @Override // mh1.h
    public final long c() {
        return this.f61875c;
    }

    @Override // mh1.h
    @Nullable
    public final NetworkConnectionInfo d() {
        return this.f61879g;
    }

    @Override // mh1.h
    @Nullable
    public final byte[] e() {
        return this.f61876d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f61873a != hVar.b()) {
            return false;
        }
        Integer num = this.f61874b;
        if (num == null) {
            if (hVar.a() != null) {
                return false;
            }
        } else if (!num.equals(hVar.a())) {
            return false;
        }
        if (this.f61875c != hVar.c()) {
            return false;
        }
        if (!Arrays.equals(this.f61876d, hVar instanceof d ? ((d) hVar).f61876d : hVar.e())) {
            return false;
        }
        String str = this.f61877e;
        if (str == null) {
            if (hVar.f() != null) {
                return false;
            }
        } else if (!str.equals(hVar.f())) {
            return false;
        }
        if (this.f61878f != hVar.g()) {
            return false;
        }
        com.google.android.datatransport.cct.internal.c cVar = this.f61879g;
        if (cVar == null) {
            return hVar.d() == null;
        }
        return cVar.equals(hVar.d());
    }

    @Override // mh1.h
    @Nullable
    public final String f() {
        return this.f61877e;
    }

    @Override // mh1.h
    public final long g() {
        return this.f61878f;
    }

    public final int hashCode() {
        long j12 = this.f61873a;
        int i12 = (((int) (j12 ^ (j12 >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        Integer num = this.f61874b;
        int iHashCode = (i12 ^ (num == null ? 0 : num.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j13 = this.f61875c;
        int iHashCode2 = (((iHashCode ^ ((int) (j13 ^ (j13 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ Arrays.hashCode(this.f61876d)) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        String str = this.f61877e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j14 = this.f61878f;
        int i13 = (iHashCode3 ^ ((int) (j14 ^ (j14 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        com.google.android.datatransport.cct.internal.c cVar = this.f61879g;
        return i13 ^ (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f61873a + ", eventCode=" + this.f61874b + ", eventUptimeMs=" + this.f61875c + ", sourceExtension=" + Arrays.toString(this.f61876d) + ", sourceExtensionJsonProto3=" + this.f61877e + ", timezoneOffsetSeconds=" + this.f61878f + ", networkConnectionInfo=" + this.f61879g + "}";
    }
}
