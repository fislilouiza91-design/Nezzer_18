package xw;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a;

    @Nullable
    public final String b;
    public final boolean c;

    @Nullable
    public final JSONObject d;

    public a(@Nullable String str, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, boolean z) {
        this.a = jSONObject;
        this.b = str;
        this.c = z;
        this.d = jSONObject2;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-147100669") ? (JSONObject) iSurgeon.surgeon$dispatch("-147100669", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "250886843") ? (String) iSurgeon.surgeon$dispatch("250886843", new Object[]{this}) : this.b;
    }

    @Nullable
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1297217189") ? (JSONObject) iSurgeon.surgeon$dispatch("1297217189", new Object[]{this}) : this.d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-341615893") ? ((Boolean) iSurgeon.surgeon$dispatch("-341615893", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198021154")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1198021154", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && this.c == aVar.c && i.a(this.d, aVar.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574035349")) {
            return ((Integer) iSurgeon.surgeon$dispatch("574035349", new Object[]{this})).intValue();
        }
        JSONObject jSONObject = this.a;
        int iHashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.c;
        int i = (iHashCode2 + (z ? 1 : z)) * 31;
        JSONObject jSONObject2 = this.d;
        return i + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1667241201")) {
            return (String) iSurgeon.surgeon$dispatch("-1667241201", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FilterRefreshEvent(appUrlParams=");
        sb.append(this.a);
        sb.append(", filterType=");
        sb.append(this.b);
        sb.append(", vehicle=");
        sb.append(this.c);
        sb.append(", rawParams=");
        return android.taobao.windvane.webview.c.b(sb, this.d, ')');
    }
}
