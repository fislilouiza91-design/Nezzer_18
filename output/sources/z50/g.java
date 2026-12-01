package z50;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f75179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f75180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f75181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f75182d;

    public g() {
        this(null, null, null, null);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1693111998") ? (String) iSurgeon.surgeon$dispatch("1693111998", new Object[]{this}) : this.f75182d;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-242520893") ? (String) iSurgeon.surgeon$dispatch("-242520893", new Object[]{this}) : this.f75179a;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2126261866") ? (String) iSurgeon.surgeon$dispatch("-2126261866", new Object[]{this}) : this.f75181c;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "312141327") ? (String) iSurgeon.surgeon$dispatch("312141327", new Object[]{this}) : this.f75180b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142211445")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2142211445", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return i.a(this.f75179a, gVar.f75179a) && i.a(this.f75180b, gVar.f75180b) && i.a(this.f75181c, gVar.f75181c) && i.a(this.f75182d, gVar.f75182d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1754211262")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1754211262", new Object[]{this})).intValue();
        }
        String str = this.f75179a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f75180b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f75181c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f75182d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-872369150")) {
            return (String) iSurgeon.surgeon$dispatch("-872369150", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RibbonInfo(text=");
        sb2.append(this.f75179a);
        sb2.append(", url=");
        sb2.append(this.f75180b);
        sb2.append(", textColor=");
        sb2.append(this.f75181c);
        sb2.append(", bgColor=");
        return z0.b(sb2, this.f75182d, ')');
    }

    public g(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.f75179a = str;
        this.f75180b = str2;
        this.f75181c = str3;
        this.f75182d = str4;
    }
}
