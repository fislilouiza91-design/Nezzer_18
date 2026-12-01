package d80;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f51096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f51097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f51098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f51099d;

    public k(@NotNull String features, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        kotlin.jvm.internal.i.f(features, "features");
        this.f51096a = features;
        this.f51097b = str;
        this.f51098c = str2;
        this.f51099d = str3;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1001226351") ? (String) iSurgeon.surgeon$dispatch("1001226351", new Object[]{this}) : this.f51097b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "438362040") ? (String) iSurgeon.surgeon$dispatch("438362040", new Object[]{this}) : this.f51096a;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-923429807") ? (String) iSurgeon.surgeon$dispatch("-923429807", new Object[]{this}) : this.f51098c;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1991010147") ? (String) iSurgeon.surgeon$dispatch("-1991010147", new Object[]{this}) : this.f51099d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829897840")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1829897840", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.i.a(this.f51096a, kVar.f51096a) && kotlin.jvm.internal.i.a(this.f51097b, kVar.f51097b) && kotlin.jvm.internal.i.a(this.f51098c, kVar.f51098c) && kotlin.jvm.internal.i.a(this.f51099d, kVar.f51099d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702077479")) {
            return ((Integer) iSurgeon.surgeon$dispatch("702077479", new Object[]{this})).intValue();
        }
        int iHashCode = this.f51096a.hashCode() * 31;
        String str = this.f51097b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f51098c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f51099d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003934397")) {
            return (String) iSurgeon.surgeon$dispatch("2003934397", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("StepOrderNavParams(features=");
        sb2.append(this.f51096a);
        sb2.append(", fastPaymentData=");
        sb2.append(this.f51097b);
        sb2.append(", paymentSdkSubmitData=");
        sb2.append(this.f51098c);
        sb2.append(", totalFee=");
        return z0.b(sb2, this.f51099d, ')');
    }
}
