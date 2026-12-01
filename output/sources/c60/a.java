package c60;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final JSONArray f6432a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final JSONObject f6433b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final JSONObject f6434c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final JSONArray f6435d = null;

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805161855")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("805161855", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f6432a, aVar.f6432a) && i.a(this.f6433b, aVar.f6433b) && i.a(this.f6434c, aVar.f6434c) && i.a(this.f6435d, aVar.f6435d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683056438")) {
            return ((Integer) iSurgeon.surgeon$dispatch("683056438", new Object[]{this})).intValue();
        }
        JSONArray jSONArray = this.f6432a;
        int iHashCode = (jSONArray == null ? 0 : jSONArray.hashCode()) * 31;
        JSONObject jSONObject = this.f6433b;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.f6434c;
        int iHashCode3 = (iHashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONArray jSONArray2 = this.f6435d;
        return iHashCode3 + (jSONArray2 != null ? jSONArray2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301889934")) {
            return (String) iSurgeon.surgeon$dispatch("301889934", new Object[]{this});
        }
        return "MergedAdjustData(skuPathListJson=" + this.f6432a + ", skuPriceMap=" + this.f6433b + ", skuQuantityMap=" + this.f6434c + ", priceListJson=" + this.f6435d + ')';
    }
}
