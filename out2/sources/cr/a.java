package cr;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a;

    @NotNull
    public final JSONObject b;

    @Nullable
    public final Long c;
    public final long d;
    public final long e;

    @Nullable
    public final HashMap f;

    public a(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2, @Nullable Long l, long j, long j2, @Nullable HashMap map) {
        this.a = jSONObject;
        this.b = jSONObject2;
        this.c = l;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876279856") ? (JSONObject) iSurgeon.surgeon$dispatch("1876279856", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1292662871")) {
            return (String) iSurgeon.surgeon$dispatch("1292662871", new Object[]{this});
        }
        HashMap map = this.f;
        if (map != null) {
            return (String) map.get("manifestUrl");
        }
        return null;
    }

    @NotNull
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1785584000") ? (JSONObject) iSurgeon.surgeon$dispatch("-1785584000", new Object[]{this}) : this.a;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1278000885") ? ((Long) iSurgeon.surgeon$dispatch("-1278000885", new Object[]{this})).longValue() : this.d;
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-268612498") ? ((Long) iSurgeon.surgeon$dispatch("-268612498", new Object[]{this})).longValue() : this.e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097502220")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2097502220", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b) && i.a(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e && i.a(this.f, aVar.f)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517495854")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1517495854", new Object[]{this})).booleanValue();
        }
        Long l = this.c;
        return l != null && l.longValue() > 0 && (System.currentTimeMillis() - this.d) / ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC) > l.longValue();
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519821648")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-519821648", new Object[]{this})).booleanValue();
        }
        HashMap map = this.f;
        return i.a(map != null ? (String) map.get("isManualPrefetch") : null, "true");
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073887659")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2073887659", new Object[]{this})).intValue();
        }
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Long l = this.c;
        int iHashCode2 = l == null ? 0 : l.hashCode();
        long j = this.d;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        HashMap map = this.f;
        return i2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "513616825")) {
            return (String) iSurgeon.surgeon$dispatch("513616825", new Object[]{this});
        }
        return "DataCacheItem(response=" + this.a + ", content=" + this.b + ", expireTime=" + this.c + ", saveTime=" + this.d + ", startTime=" + this.e + ", extraParams=" + this.f + ')';
    }
}
