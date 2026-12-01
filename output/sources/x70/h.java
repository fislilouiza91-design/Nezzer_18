package x70;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f72861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f72862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f72863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f72864d;

    public h(String str, String optData) {
        kotlin.jvm.internal.i.f(optData, "optData");
        this.f72861a = str;
        this.f72862b = optData;
        this.f72863c = "";
        this.f72864d = "";
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1227131090") ? (String) iSurgeon.surgeon$dispatch("-1227131090", new Object[]{this}) : this.f72864d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2146601275") ? (String) iSurgeon.surgeon$dispatch("-2146601275", new Object[]{this}) : this.f72862b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1293528661") ? (String) iSurgeon.surgeon$dispatch("1293528661", new Object[]{this}) : this.f72861a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "932080849") ? (String) iSurgeon.surgeon$dispatch("932080849", new Object[]{this}) : this.f72863c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609279261")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1609279261", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.i.a(this.f72861a, hVar.f72861a) && kotlin.jvm.internal.i.a(this.f72862b, hVar.f72862b) && kotlin.jvm.internal.i.a(this.f72863c, hVar.f72863c) && kotlin.jvm.internal.i.a(this.f72864d, hVar.f72864d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1790735002") ? ((Integer) iSurgeon.surgeon$dispatch("1790735002", new Object[]{this})).intValue() : this.f72864d.hashCode() + d1.a(d1.a(this.f72861a.hashCode() * 31, 31, this.f72862b), 31, this.f72863c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531340630")) {
            return (String) iSurgeon.surgeon$dispatch("-1531340630", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("OrderOperationParams(optType=");
        sb2.append(this.f72861a);
        sb2.append(", optData=");
        sb2.append(this.f72862b);
        sb2.append(", orderId=");
        sb2.append(this.f72863c);
        sb2.append(", actionData=");
        return z0.b(sb2, this.f72864d, ')');
    }
}
