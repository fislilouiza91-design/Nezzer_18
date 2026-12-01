package i00;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f55500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f55501b;

    public a(@Nullable String str, @Nullable String str2) {
        this.f55500a = str;
        this.f55501b = str2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-893324809") ? (String) iSurgeon.surgeon$dispatch("-893324809", new Object[]{this}) : this.f55500a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1621529103") ? (String) iSurgeon.surgeon$dispatch("-1621529103", new Object[]{this}) : this.f55501b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278364445")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-278364445", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f55500a, aVar.f55500a) && i.a(this.f55501b, aVar.f55501b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1125947546")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1125947546", new Object[]{this})).intValue();
        }
        String str = this.f55500a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f55501b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072313002")) {
            return (String) iSurgeon.surgeon$dispatch("1072313002", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SuggestBarData(tipsMessage=");
        sb2.append(this.f55500a);
        sb2.append(", traceClick=");
        return z0.b(sb2, this.f55501b, ')');
    }
}
