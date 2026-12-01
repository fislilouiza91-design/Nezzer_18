package v00;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final long b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    public f(@NotNull String str, long j, @NotNull String str2, @NotNull String str3) {
        i.f(str, "actionName");
        i.f(str2, "traceId");
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1776415516") ? (String) iSurgeon.surgeon$dispatch("-1776415516", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1746194191") ? (String) iSurgeon.surgeon$dispatch("-1746194191", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "808666173") ? (String) iSurgeon.surgeon$dispatch("808666173", new Object[]{this}) : "ProductList";
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "508916645") ? ((Long) iSurgeon.surgeon$dispatch("508916645", new Object[]{this})).longValue() : this.b;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "587249235") ? (String) iSurgeon.surgeon$dispatch("587249235", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989443080")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1989443080", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                fVar.getClass();
                if (i.a(this.a, fVar.a) && this.b == fVar.b && i.a(this.c, fVar.c) && this.d.equals(fVar.d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919575471")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1919575471", new Object[]{this})).intValue();
        }
        int iA = d1.a(1161017235, 31, this.a);
        long j = this.b;
        return this.d.hashCode() + d1.a((iA + ((int) (j ^ (j >>> 32)))) * 31, 31, this.c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431517131")) {
            return (String) iSurgeon.surgeon$dispatch("-431517131", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SuccessCommitParams(pageName=ProductList, actionName=");
        sb.append(this.a);
        sb.append(", requestTime=");
        sb.append(this.b);
        sb.append(", traceId=");
        sb.append(this.c);
        sb.append(", extraInfo=");
        return z0.b(sb, this.d, ')');
    }
}
