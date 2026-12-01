package du0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONObject f51625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final JSONObject f51626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f51627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f51628d;

    public a(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2, long j12, long j13) {
        this.f51625a = jSONObject;
        this.f51626b = jSONObject2;
        this.f51627c = j12;
        this.f51628d = j13;
    }

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-602618330") ? (JSONObject) iSurgeon.surgeon$dispatch("-602618330", new Object[]{this}) : this.f51626b;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1480745941") ? ((Long) iSurgeon.surgeon$dispatch("1480745941", new Object[]{this})).longValue() : this.f51627c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834799524")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("834799524", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2025053546")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2025053546", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f51625a.equals(aVar.f51625a) && this.f51626b.equals(aVar.f51626b) && this.f51627c == aVar.f51627c && this.f51628d == aVar.f51628d) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391191329")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1391191329", new Object[]{this})).intValue();
        }
        int iHashCode = (this.f51626b.hashCode() + (this.f51625a.hashCode() * 31)) * 961;
        long j12 = this.f51627c;
        int i12 = (iHashCode + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f51628d;
        return (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536173309")) {
            return (String) iSurgeon.surgeon$dispatch("-536173309", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DataCacheItem(response=");
        sb2.append(this.f51625a);
        sb2.append(", content=");
        sb2.append(this.f51626b);
        sb2.append(", expireTime=null, saveTime=");
        sb2.append(this.f51627c);
        sb2.append(", startTime=");
        return a50.a.d(sb2, this.f51628d, ", extraParams=null)");
    }
}
