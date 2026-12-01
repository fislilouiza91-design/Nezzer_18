package f80;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiRenderSource;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a;

    @NotNull
    public final SemiRenderSource b;

    public c(@NotNull JSONObject jSONObject, @NotNull SemiRenderSource semiRenderSource) {
        i.f(semiRenderSource, "source");
        this.a = jSONObject;
        this.b = semiRenderSource;
    }

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1786990687") ? (JSONObject) iSurgeon.surgeon$dispatch("-1786990687", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574416374")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-574416374", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.a, cVar.a) && this.b == cVar.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1044931009") ? ((Integer) iSurgeon.surgeon$dispatch("1044931009", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484637795")) {
            return (String) iSurgeon.surgeon$dispatch("484637795", new Object[]{this});
        }
        return "SemiRenderData(data=" + this.a + ", source=" + this.b + ')';
    }
}
