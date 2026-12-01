package x70;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f72878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f72879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f72880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f72882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f72883f;

    public k(@NotNull String str, int i12, @NotNull String str2, @NotNull String str3, @Nullable String str4, boolean z12) {
        this.f72878a = str;
        this.f72879b = str2;
        this.f72880c = str3;
        this.f72881d = i12;
        this.f72882e = z12;
        this.f72883f = str4;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1783507526") ? (String) iSurgeon.surgeon$dispatch("-1783507526", new Object[]{this}) : this.f72878a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-849094817") ? ((Integer) iSurgeon.surgeon$dispatch("-849094817", new Object[]{this})).intValue() : this.f72881d;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "47871946") ? ((Boolean) iSurgeon.surgeon$dispatch("47871946", new Object[]{this})).booleanValue() : this.f72882e;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1386524994") ? (String) iSurgeon.surgeon$dispatch("-1386524994", new Object[]{this}) : this.f72883f;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1018820030") ? (String) iSurgeon.surgeon$dispatch("1018820030", new Object[]{this}) : this.f72879b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30851226")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("30851226", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.i.a(this.f72878a, kVar.f72878a) && kotlin.jvm.internal.i.a(this.f72879b, kVar.f72879b) && kotlin.jvm.internal.i.a(this.f72880c, kVar.f72880c) && this.f72881d == kVar.f72881d && this.f72882e == kVar.f72882e && kotlin.jvm.internal.i.a(this.f72883f, kVar.f72883f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061817775")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2061817775", new Object[]{this})).intValue();
        }
        int iA = (d1.a(d1.a(this.f72878a.hashCode() * 31, 31, this.f72879b), 31, this.f72880c) + this.f72881d) * 31;
        boolean z12 = this.f72882e;
        int i12 = (iA + (z12 ? 1 : z12)) * 31;
        String str = this.f72883f;
        return i12 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068064211")) {
            return (String) iSurgeon.surgeon$dispatch("2068064211", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("OrderStatusInfo(orderId=");
        sb2.append(this.f72878a);
        sb2.append(", paymentGroup=");
        sb2.append(this.f72879b);
        sb2.append(", quoteCurrency=");
        sb2.append(this.f72880c);
        sb2.append(", orderLineSize=");
        sb2.append(this.f72881d);
        sb2.append(", paymentDisableBox=");
        sb2.append(this.f72882e);
        sb2.append(", paymentDisableBoxReason=");
        return z0.b(sb2, this.f72883f, ')');
    }
}
