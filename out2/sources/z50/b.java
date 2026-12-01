package z50;

import aa0.z0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONArray a;

    @Nullable
    public final JSONArray b;

    @Nullable
    public final JSONObject c;

    @Nullable
    public final JSONObject d;

    @Nullable
    public final Object e;

    @Nullable
    public final String f;

    public b() {
        this(null, null, null, null, null, null);
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1442585718") ? (JSONObject) iSurgeon.surgeon$dispatch("1442585718", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-622263878") ? (String) iSurgeon.surgeon$dispatch("-622263878", new Object[]{this}) : this.f;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1106566298") ? (JSONObject) iSurgeon.surgeon$dispatch("1106566298", new Object[]{this}) : this.c;
    }

    @Nullable
    public final JSONArray d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-569251942") ? (JSONArray) iSurgeon.surgeon$dispatch("-569251942", new Object[]{this}) : this.b;
    }

    @Nullable
    public final JSONArray e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1545463575") ? (JSONArray) iSurgeon.surgeon$dispatch("1545463575", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1326695273")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1326695273", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && i.a(this.d, bVar.d) && i.a(this.e, bVar.e) && i.a(this.f, bVar.f);
    }

    @Nullable
    public final Object f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1113081642") ? iSurgeon.surgeon$dispatch("-1113081642", new Object[]{this}) : this.e;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375885024")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1375885024", new Object[]{this})).intValue();
        }
        JSONArray jSONArray = this.a;
        int iHashCode = (jSONArray == null ? 0 : jSONArray.hashCode()) * 31;
        JSONArray jSONArray2 = this.b;
        int iHashCode2 = (iHashCode + (jSONArray2 == null ? 0 : jSONArray2.hashCode())) * 31;
        JSONObject jSONObject = this.c;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.d;
        int iHashCode4 = (iHashCode3 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        Object obj = this.e;
        int iHashCode5 = (iHashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.f;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-710443292")) {
            return (String) iSurgeon.surgeon$dispatch("-710443292", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BottomBarData(rightButtons=");
        sb.append(this.a);
        sb.append(", leftButtons=");
        sb.append(this.b);
        sb.append(", footRibbonInfo=");
        sb.append(this.c);
        sb.append(", bottomBarExtraInfo=");
        sb.append(this.d);
        sb.append(", showCoinPromotionMark=");
        sb.append(this.e);
        sb.append(", buttonArrangement=");
        return z0.b(sb, this.f, ')');
    }

    public b(@Nullable JSONArray jSONArray, @Nullable JSONArray jSONArray2, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable Object obj, @Nullable String str) {
        this.a = jSONArray;
        this.b = jSONArray2;
        this.c = jSONObject;
        this.d = jSONObject2;
        this.e = obj;
        this.f = str;
    }
}
