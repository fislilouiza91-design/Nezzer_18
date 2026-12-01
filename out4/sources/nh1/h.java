package nh1;

import androidx.annotation.Nullable;
import com.lazada.msg.ui.data.model.CardType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends m {
    public final String a;
    public final Integer b;
    public final l c;
    public final long d;
    public final long e;
    public final HashMap f;

    public static final class a extends m.a {
        public String a;
        public Integer b;
        public l c;
        public Long d;
        public Long e;
        public HashMap f;

        public final h b() {
            String strB = this.a == null ? " transportName" : "";
            if (this.c == null) {
                strB = strB.concat(" encodedPayload");
            }
            if (this.d == null) {
                strB = android.taobao.windvane.jsbridge.api.d.b(strB, " eventMillis");
            }
            if (this.e == null) {
                strB = android.taobao.windvane.jsbridge.api.d.b(strB, " uptimeMillis");
            }
            if (this.f == null) {
                strB = android.taobao.windvane.jsbridge.api.d.b(strB, " autoMetadata");
            }
            if (strB.isEmpty()) {
                return new h(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f);
            }
            throw new IllegalStateException("Missing required properties:".concat(strB));
        }
    }

    public h(String str, Integer num, l lVar, long j, long j2, HashMap map) {
        this.a = str;
        this.b = num;
        this.c = lVar;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    @Override // nh1.m
    public final Map<String, String> b() {
        return this.f;
    }

    @Override // nh1.m
    @Nullable
    public final Integer c() {
        return this.b;
    }

    @Override // nh1.m
    public final l d() {
        return this.c;
    }

    @Override // nh1.m
    public final long e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (!this.a.equals(mVar.g())) {
            return false;
        }
        Integer num = this.b;
        if (num == null) {
            if (mVar.c() != null) {
                return false;
            }
        } else if (!num.equals(mVar.c())) {
            return false;
        }
        return this.c.equals(mVar.d()) && this.d == mVar.e() && this.e == mVar.h() && this.f.equals(mVar.b());
    }

    @Override // nh1.m
    public final String g() {
        return this.a;
    }

    @Override // nh1.m
    public final long h() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.c.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
