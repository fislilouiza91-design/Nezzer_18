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

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;
    public final int d;
    public final boolean e;

    @Nullable
    public final String f;

    public k(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @Nullable String str4, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = z;
        this.f = str4;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1783507526") ? (String) iSurgeon.surgeon$dispatch("-1783507526", new Object[]{this}) : this.a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-849094817") ? ((Integer) iSurgeon.surgeon$dispatch("-849094817", new Object[]{this})).intValue() : this.d;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "47871946") ? ((Boolean) iSurgeon.surgeon$dispatch("47871946", new Object[]{this})).booleanValue() : this.e;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1386524994") ? (String) iSurgeon.surgeon$dispatch("-1386524994", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1018820030") ? (String) iSurgeon.surgeon$dispatch("1018820030", new Object[]{this}) : this.b;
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
        return kotlin.jvm.internal.i.a(this.a, kVar.a) && kotlin.jvm.internal.i.a(this.b, kVar.b) && kotlin.jvm.internal.i.a(this.c, kVar.c) && this.d == kVar.d && this.e == kVar.e && kotlin.jvm.internal.i.a(this.f, kVar.f);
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
        int iA = (d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c) + this.d) * 31;
        boolean z = this.e;
        int i = (iA + (z ? 1 : z)) * 31;
        String str = this.f;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068064211")) {
            return (String) iSurgeon.surgeon$dispatch("2068064211", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("OrderStatusInfo(orderId=");
        sb.append(this.a);
        sb.append(", paymentGroup=");
        sb.append(this.b);
        sb.append(", quoteCurrency=");
        sb.append(this.c);
        sb.append(", orderLineSize=");
        sb.append(this.d);
        sb.append(", paymentDisableBox=");
        sb.append(this.e);
        sb.append(", paymentDisableBoxReason=");
        return z0.b(sb, this.f, ')');
    }
}
