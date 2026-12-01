package y50;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a;

    @Nullable
    public final String b;

    @Nullable
    public final String c;

    @Nullable
    public final JSONObject d;

    @Nullable
    public final JSONObject e;

    public h(@Nullable JSONObject jSONObject, @Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject2, @Nullable JSONObject jSONObject3) {
        this.a = jSONObject;
        this.b = str;
        this.c = str2;
        this.d = jSONObject2;
        this.e = jSONObject3;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-618643211") ? (JSONObject) iSurgeon.surgeon$dispatch("-618643211", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2075988630") ? (String) iSurgeon.surgeon$dispatch("2075988630", new Object[]{this}) : this.b;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-599086450") ? (JSONObject) iSurgeon.surgeon$dispatch("-599086450", new Object[]{this}) : this.e;
    }

    @Nullable
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "303444180") ? (JSONObject) iSurgeon.surgeon$dispatch("303444180", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576800580")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1576800580", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.i.a(this.a, hVar.a) && kotlin.jvm.internal.i.a(this.b, hVar.b) && kotlin.jvm.internal.i.a(this.c, hVar.c) && kotlin.jvm.internal.i.a(this.d, hVar.d) && kotlin.jvm.internal.i.a(this.e, hVar.e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-195241357")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-195241357", new Object[]{this})).intValue();
        }
        JSONObject jSONObject = this.a;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject2 = this.d;
        int iHashCode4 = (iHashCode3 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.e;
        return iHashCode4 + (jSONObject3 != null ? jSONObject3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524501519")) {
            return (String) iSurgeon.surgeon$dispatch("-524501519", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ParsedChunkResult(resultJson=");
        sb.append(this.a);
        sb.append(", chunkType=");
        sb.append(this.b);
        sb.append(", renderType=");
        sb.append(this.c);
        sb.append(", bizContextJson=");
        sb.append(this.d);
        sb.append(", globalJson=");
        return android.taobao.windvane.webview.c.b(sb, this.e, ')');
    }
}
