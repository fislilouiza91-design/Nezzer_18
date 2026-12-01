package hx;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @Nullable
    public final JSONObject b;

    @NotNull
    public final Map<String, String> c;
    public final boolean d;

    public k() {
        throw null;
    }

    public k(int i, JSONObject jSONObject, Map map, int i2) {
        jSONObject = (i2 & 2) != 0 ? null : jSONObject;
        map = (i2 & 4) != 0 ? i0.e() : map;
        boolean z = (i2 & 8) == 0;
        kotlin.jvm.internal.i.f(map, "recommendParams");
        this.a = i;
        this.b = jSONObject;
        this.c = map;
        this.d = z;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1236510789") ? (JSONObject) iSurgeon.surgeon$dispatch("-1236510789", new Object[]{this}) : this.b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-791408492") ? ((Boolean) iSurgeon.surgeon$dispatch("-791408492", new Object[]{this})).booleanValue() : this.d;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-664042759") ? ((Integer) iSurgeon.surgeon$dispatch("-664042759", new Object[]{this})).intValue() : this.a;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-318672210") ? (Map) iSurgeon.surgeon$dispatch("-318672210", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228437210")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1228437210", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a == kVar.a && kotlin.jvm.internal.i.a(this.b, kVar.b) && kotlin.jvm.internal.i.a(this.c, kVar.c) && this.d == kVar.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608943837")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1608943837", new Object[]{this})).intValue();
        }
        int i = this.a * 31;
        JSONObject jSONObject = this.b;
        int iB = com.alibaba.aliexpresshd.home.ui.j.b((i + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31, 31, this.c);
        boolean z = this.d;
        return iB + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684828359")) {
            return (String) iSurgeon.surgeon$dispatch("1684828359", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryRefreshCommand(position=");
        sb.append(this.a);
        sb.append(", appUrlParams=");
        sb.append(this.b);
        sb.append(", recommendParams=");
        sb.append(this.c);
        sb.append(", deferred=");
        return androidx.recyclerview.widget.c.c(sb, this.d, ')');
    }
}
