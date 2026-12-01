package g00;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    @Nullable
    public final String b;

    public a(boolean z, @Nullable String str) {
        this.a = z;
        this.b = str;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1605593537") ? (String) iSurgeon.surgeon$dispatch("-1605593537", new Object[]{this}) : this.b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2074980582") ? ((Boolean) iSurgeon.surgeon$dispatch("2074980582", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708354622")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1708354622", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && i.a(this.b, aVar.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1267485561")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1267485561", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        int i = (z ? 1 : z) * 31;
        String str = this.b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307709525")) {
            return (String) iSurgeon.surgeon$dispatch("-307709525", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("DsaData(showDsa=");
        sb.append(this.a);
        sb.append(", iconUrl=");
        return z0.b(sb, this.b, ')');
    }
}
