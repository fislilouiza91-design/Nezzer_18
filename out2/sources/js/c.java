package js;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final boolean c;
    public final boolean d;

    public c(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1661010319") ? (String) iSurgeon.surgeon$dispatch("1661010319", new Object[]{this}) : NetType.POST;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1114624263") ? (String) iSurgeon.surgeon$dispatch("-1114624263", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1095181854") ? (String) iSurgeon.surgeon$dispatch("-1095181854", new Object[]{this}) : this.a;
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
        return InstrumentAPI.support(iSurgeon, "-8445091") ? ((Boolean) iSurgeon.surgeon$dispatch("-8445091", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574615817")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-574615817", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (!this.a.equals(cVar.a) || !this.b.equals(cVar.b) || this.c != cVar.c || this.d != cVar.d) {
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
        return InstrumentAPI.support(iSurgeon, "-1961493245") ? ((Boolean) iSurgeon.surgeon$dispatch("-1961493245", new Object[]{this})).booleanValue() : this.d;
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
        int iHashCode = (((((this.b.hashCode() + (this.a.hashCode() * 31)) * 31) + 48563) * 31) + 2461856) * 31;
        boolean z = this.c;
        if (z) {
            r1 = z;
            r1 = 1;
        }
        r1 = z;
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.d;
        return (i + (z2 ? 1 : z2)) * 31;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "478455062")) {
            return (String) iSurgeon.surgeon$dispatch("478455062", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RequestConfigInfo(apiTag=");
        sb.append(this.a);
        sb.append(", apiName=");
        sb.append(this.b);
        sb.append(", version=1.0, apiMethod=POST, needLogin=");
        sb.append(this.c);
        sb.append(", isNeedAddMteeHeader=");
        return z0.c(sb, ", extraParams=null)", this.d);
    }
}
