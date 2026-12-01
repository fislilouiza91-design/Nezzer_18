package js;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f57173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f57174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f57176d;

    public c(@NotNull String str, @NotNull String str2, boolean z12, boolean z13) {
        this.f57173a = str;
        this.f57174b = str2;
        this.f57175c = z12;
        this.f57176d = z13;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1661010319") ? (String) iSurgeon.surgeon$dispatch("1661010319", new Object[]{this}) : "POST";
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1114624263") ? (String) iSurgeon.surgeon$dispatch("-1114624263", new Object[]{this}) : this.f57174b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1095181854") ? (String) iSurgeon.surgeon$dispatch("-1095181854", new Object[]{this}) : this.f57173a;
    }

    @Nullable
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1164839211")) {
            return (Map) iSurgeon.surgeon$dispatch("1164839211", new Object[]{this});
        }
        return null;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-8445091") ? ((Boolean) iSurgeon.surgeon$dispatch("-8445091", new Object[]{this})).booleanValue() : this.f57175c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574615817")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-574615817", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (!this.f57173a.equals(cVar.f57173a) || !this.f57174b.equals(cVar.f57174b) || this.f57175c != cVar.f57175c || this.f57176d != cVar.f57176d) {
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1053112460") ? (String) iSurgeon.surgeon$dispatch("1053112460", new Object[]{this}) : "1.0";
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1961493245") ? ((Boolean) iSurgeon.surgeon$dispatch("-1961493245", new Object[]{this})).booleanValue() : this.f57176d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public final int hashCode() {
        ?? r1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6369106")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-6369106", new Object[]{this})).intValue();
        }
        int iHashCode = (((((this.f57174b.hashCode() + (this.f57173a.hashCode() * 31)) * 31) + 48563) * 31) + 2461856) * 31;
        boolean z12 = this.f57175c;
        if (z12) {
            r1 = z12;
            r1 = 1;
        }
        r1 = z12;
        int i12 = (iHashCode + r1) * 31;
        boolean z13 = this.f57176d;
        return (i12 + (z13 ? 1 : z13)) * 31;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "478455062")) {
            return (String) iSurgeon.surgeon$dispatch("478455062", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RequestConfigInfo(apiTag=");
        sb2.append(this.f57173a);
        sb2.append(", apiName=");
        sb2.append(this.f57174b);
        sb2.append(", version=1.0, apiMethod=POST, needLogin=");
        sb2.append(this.f57175c);
        sb2.append(", isNeedAddMteeHeader=");
        return z0.c(sb2, ", extraParams=null)", this.f57176d);
    }
}
