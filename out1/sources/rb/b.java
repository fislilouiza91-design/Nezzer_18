package rb;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f15642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final JSONObject f15643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AHERuntimeContext f15645d;

    public b(@NotNull String str, @Nullable JSONObject jSONObject, boolean z10, @NotNull AHERuntimeContext aHERuntimeContext) {
        i.f(aHERuntimeContext, "runtimeContext");
        this.f15642a = str;
        this.f15643b = jSONObject;
        this.f15644c = z10;
        this.f15645d = aHERuntimeContext;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-795213134") ? (JSONObject) iSurgeon.surgeon$dispatch("-795213134", new Object[]{this}) : this.f15643b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-210796969") ? (String) iSurgeon.surgeon$dispatch("-210796969", new Object[]{this}) : this.f15642a;
    }

    @NotNull
    public final AHERuntimeContext c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-975447843") ? (AHERuntimeContext) iSurgeon.surgeon$dispatch("-975447843", new Object[]{this}) : this.f15645d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307171047")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1307171047", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.f15642a, bVar.f15642a) && i.a(this.f15643b, bVar.f15643b) && this.f15644c == bVar.f15644c && i.a(this.f15645d, bVar.f15645d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444768976")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1444768976", new Object[]{this})).intValue();
        }
        int iHashCode = this.f15642a.hashCode() * 31;
        JSONObject jSONObject = this.f15643b;
        int iHashCode2 = (iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31;
        boolean z10 = this.f15644c;
        return this.f15645d.hashCode() + ((iHashCode2 + (z10 ? 1 : z10)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755920588")) {
            return (String) iSurgeon.surgeon$dispatch("-755920588", new Object[]{this});
        }
        return "AHEInnerEvent(eventName=" + this.f15642a + ", data=" + this.f15643b + ", asyncThread=" + this.f15644c + ", runtimeContext=" + this.f15645d + ')';
    }
}
