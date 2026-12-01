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
    public final int a;

    @NotNull
    public final String b;

    public g(int i, @NotNull String str) {
        i.f(str, "tabId");
        this.a = i;
        this.b = str;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1407549524") ? ((Integer) iSurgeon.surgeon$dispatch("1407549524", new Object[]{this})).intValue() : this.a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2050753712") ? (String) iSurgeon.surgeon$dispatch("-2050753712", new Object[]{this}) : this.b;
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
        return this.a == gVar.a && i.a(this.b, gVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1059716766") ? ((Integer) iSurgeon.surgeon$dispatch("-1059716766", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1591315742")) {
            return (String) iSurgeon.surgeon$dispatch("-1591315742", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("TabSelectedEvent(position=");
        sb.append(this.a);
        sb.append(", tabId=");
        return z0.b(sb, this.b, ')');
    }
}
