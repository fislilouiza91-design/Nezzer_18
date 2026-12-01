package nh1;

import androidx.annotation.Nullable;
import com.lazada.msg.ui.data.model.CardType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f63015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f63016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f63017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f63018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f63019f;

    public static final class a extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f63020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f63021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l f63022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Long f63023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f63024e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap f63025f;

        public final h b() {
            String strB = this.f63020a == null ? " transportName" : "";
            if (this.f63022c == null) {
                strB = strB.concat(" encodedPayload");
            }
            if (this.f63023d == null) {
                strB = android.taobao.windvane.jsbridge.api.d.b(strB, " eventMillis");
            }
            if (this.f63024e == null) {
                strB = android.taobao.windvane.jsbridge.api.d.b(strB, " uptimeMillis");
            }
            if (this.f63025f == null) {
                strB = android.taobao.windvane.jsbridge.api.d.b(strB, " autoMetadata");
            }
            if (strB.isEmpty()) {
                return new h(this.f63020a, this.f63021b, this.f63022c, this.f63023d.longValue(), this.f63024e.longValue(), this.f63025f);
            }
            throw new IllegalStateException("Missing required properties:".concat(strB));
        }
    }

    public h(String str, Integer num, l lVar, long j12, long j13, HashMap map) {
        this.f63014a = str;
        this.f63015b = num;
        this.f63016c = lVar;
        this.f63017d = j12;
        this.f63018e = j13;
        this.f63019f = map;
    }

    @Override // nh1.m
    public final Map<String, String> b() {
        return this.f63019f;
    }

    @Override // nh1.m
    @Nullable
    public final Integer c() {
        return this.f63015b;
    }

    @Override // nh1.m
    public final l d() {
        return this.f63016c;
    }

    @Override // nh1.m
    public final long e() {
        return this.f63017d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (!this.f63014a.equals(mVar.g())) {
            return false;
        }
        Integer num = this.f63015b;
        if (num == null) {
            if (mVar.c() != null) {
                return false;
            }
        } else if (!num.equals(mVar.c())) {
            return false;
        }
        return this.f63016c.equals(mVar.d()) && this.f63017d == mVar.e() && this.f63018e == mVar.h() && this.f63019f.equals(mVar.b());
    }

    @Override // nh1.m
    public final String g() {
        return this.f63014a;
    }

    @Override // nh1.m
    public final long h() {
        return this.f63018e;
    }

    public final int hashCode() {
        int iHashCode = (this.f63014a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        Integer num = this.f63015b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f63016c.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j12 = this.f63017d;
        int i12 = (iHashCode2 ^ ((int) (j12 ^ (j12 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j13 = this.f63018e;
        return ((i12 ^ ((int) (j13 ^ (j13 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f63019f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f63014a + ", code=" + this.f63015b + ", encodedPayload=" + this.f63016c + ", eventMillis=" + this.f63017d + ", uptimeMillis=" + this.f63018e + ", autoMetadata=" + this.f63019f + "}";
    }
}
