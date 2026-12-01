package g01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.form.component.utils.CompValidResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f53272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f53273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final CompValidResult f53275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final a f53276e;

    public b(@NotNull String name, boolean z12, boolean z13, @NotNull CompValidResult validResult, @Nullable a aVar) {
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(validResult, "validResult");
        this.f53272a = name;
        this.f53273b = z12;
        this.f53274c = z13;
        this.f53275d = validResult;
        this.f53276e = aVar;
    }

    @Nullable
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-591217803") ? (a) iSurgeon.surgeon$dispatch("-591217803", new Object[]{this}) : this.f53276e;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1834085794") ? (String) iSurgeon.surgeon$dispatch("-1834085794", new Object[]{this}) : this.f53272a;
    }

    @NotNull
    public final JSONObject c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875684212")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1875684212", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f53272a);
            jSONObject.put("isMustFill", this.f53273b);
            jSONObject.put("isFilled", this.f53274c);
            jSONObject.put("validResult", this.f53275d.getStatisStr());
            a aVar = this.f53276e;
            if (aVar != null) {
                jSONObject.put("errorType", aVar.c().getStatisStr());
                jSONObject.put("errorMsg", aVar.e(null));
                return jSONObject;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return jSONObject;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1225245240")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1225245240", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (!kotlin.jvm.internal.i.a(this.f53272a, bVar.f53272a) || this.f53273b != bVar.f53273b || this.f53274c != bVar.f53274c || !kotlin.jvm.internal.i.a(this.f53275d, bVar.f53275d) || !kotlin.jvm.internal.i.a(this.f53276e, bVar.f53276e)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1341603457")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1341603457", new Object[]{this})).intValue();
        }
        String str = this.f53272a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z12 = this.f53273b;
        ?? r6 = z12;
        if (z12) {
            r6 = 1;
        }
        int i12 = (iHashCode + r6) * 31;
        boolean z13 = this.f53274c;
        int i13 = (i12 + (z13 ? 1 : z13)) * 31;
        CompValidResult compValidResult = this.f53275d;
        int iHashCode2 = (i13 + (compValidResult != null ? compValidResult.hashCode() : 0)) * 31;
        a aVar = this.f53276e;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1783779429")) {
            return (String) iSurgeon.surgeon$dispatch("1783779429", new Object[]{this});
        }
        return "CompFillInfo(name=" + this.f53272a + ", isMustFill=" + this.f53273b + ", isFilled=" + this.f53274c + ", validResult=" + this.f53275d + ", errorInfo=" + this.f53276e + ")";
    }
}
