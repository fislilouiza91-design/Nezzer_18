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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f71160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f71161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f71162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f71163d;

    public f(@NotNull String actionName, long j12, @NotNull String traceId, @NotNull String str) {
        i.f(actionName, "actionName");
        i.f(traceId, "traceId");
        this.f71160a = actionName;
        this.f71161b = j12;
        this.f71162c = traceId;
        this.f71163d = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1776415516") ? (String) iSurgeon.surgeon$dispatch("-1776415516", new Object[]{this}) : this.f71160a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1746194191") ? (String) iSurgeon.surgeon$dispatch("-1746194191", new Object[]{this}) : this.f71163d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "808666173") ? (String) iSurgeon.surgeon$dispatch("808666173", new Object[]{this}) : "ProductList";
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "508916645") ? ((Long) iSurgeon.surgeon$dispatch("508916645", new Object[]{this})).longValue() : this.f71161b;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "587249235") ? (String) iSurgeon.surgeon$dispatch("587249235", new Object[]{this}) : this.f71162c;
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
                if (i.a(this.f71160a, fVar.f71160a) && this.f71161b == fVar.f71161b && i.a(this.f71162c, fVar.f71162c) && this.f71163d.equals(fVar.f71163d)) {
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
        int iA = d1.a(1161017235, 31, this.f71160a);
        long j12 = this.f71161b;
        return this.f71163d.hashCode() + d1.a((iA + ((int) (j12 ^ (j12 >>> 32)))) * 31, 31, this.f71162c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431517131")) {
            return (String) iSurgeon.surgeon$dispatch("-431517131", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SuccessCommitParams(pageName=ProductList, actionName=");
        sb2.append(this.f71160a);
        sb2.append(", requestTime=");
        sb2.append(this.f71161b);
        sb2.append(", traceId=");
        sb2.append(this.f71162c);
        sb2.append(", extraInfo=");
        return z0.b(sb2, this.f71163d, ')');
    }
}
