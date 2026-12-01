package cr;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONObject f50374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final JSONObject f50375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Long f50376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f50377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f50378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final HashMap f50379f;

    public a(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2, @Nullable Long l12, long j12, long j13, @Nullable HashMap map) {
        this.f50374a = jSONObject;
        this.f50375b = jSONObject2;
        this.f50376c = l12;
        this.f50377d = j12;
        this.f50378e = j13;
        this.f50379f = map;
    }

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876279856") ? (JSONObject) iSurgeon.surgeon$dispatch("1876279856", new Object[]{this}) : this.f50375b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1292662871")) {
            return (String) iSurgeon.surgeon$dispatch("1292662871", new Object[]{this});
        }
        HashMap map = this.f50379f;
        if (map != null) {
            return (String) map.get("manifestUrl");
        }
        return null;
    }

    @NotNull
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1785584000") ? (JSONObject) iSurgeon.surgeon$dispatch("-1785584000", new Object[]{this}) : this.f50374a;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1278000885") ? ((Long) iSurgeon.surgeon$dispatch("-1278000885", new Object[]{this})).longValue() : this.f50377d;
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-268612498") ? ((Long) iSurgeon.surgeon$dispatch("-268612498", new Object[]{this})).longValue() : this.f50378e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097502220")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2097502220", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f50374a.equals(aVar.f50374a) && this.f50375b.equals(aVar.f50375b) && i.a(this.f50376c, aVar.f50376c) && this.f50377d == aVar.f50377d && this.f50378e == aVar.f50378e && i.a(this.f50379f, aVar.f50379f)) {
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
        Long l12 = this.f50376c;
        return l12 != null && l12.longValue() > 0 && (System.currentTimeMillis() - this.f50377d) / ((long) 1000) > l12.longValue();
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519821648")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-519821648", new Object[]{this})).booleanValue();
        }
        HashMap map = this.f50379f;
        return i.a(map != null ? (String) map.get("isManualPrefetch") : null, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073887659")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2073887659", new Object[]{this})).intValue();
        }
        int iHashCode = (this.f50375b.hashCode() + (this.f50374a.hashCode() * 31)) * 31;
        Long l12 = this.f50376c;
        int iHashCode2 = l12 == null ? 0 : l12.hashCode();
        long j12 = this.f50377d;
        int i12 = (((iHashCode + iHashCode2) * 31) + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f50378e;
        int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        HashMap map = this.f50379f;
        return i13 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "513616825")) {
            return (String) iSurgeon.surgeon$dispatch("513616825", new Object[]{this});
        }
        return "DataCacheItem(response=" + this.f50374a + ", content=" + this.f50375b + ", expireTime=" + this.f50376c + ", saveTime=" + this.f50377d + ", startTime=" + this.f50378e + ", extraParams=" + this.f50379f + ')';
    }
}
