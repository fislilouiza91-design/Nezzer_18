package xw;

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
    public final int f73447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f73448b;

    public g(int i12, @NotNull String tabId) {
        i.f(tabId, "tabId");
        this.f73447a = i12;
        this.f73448b = tabId;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1407549524") ? ((Integer) iSurgeon.surgeon$dispatch("1407549524", new Object[]{this})).intValue() : this.f73447a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2050753712") ? (String) iSurgeon.surgeon$dispatch("-2050753712", new Object[]{this}) : this.f73448b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-502835285")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-502835285", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f73447a == gVar.f73447a && i.a(this.f73448b, gVar.f73448b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1059716766") ? ((Integer) iSurgeon.surgeon$dispatch("-1059716766", new Object[]{this})).intValue() : this.f73448b.hashCode() + (this.f73447a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1591315742")) {
            return (String) iSurgeon.surgeon$dispatch("-1591315742", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("TabSelectedEvent(position=");
        sb2.append(this.f73447a);
        sb2.append(", tabId=");
        return z0.b(sb2, this.f73448b, ')');
    }
}
