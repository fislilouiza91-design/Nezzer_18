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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f53258b;

    public a(boolean z12, @Nullable String str) {
        this.f53257a = z12;
        this.f53258b = str;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1605593537") ? (String) iSurgeon.surgeon$dispatch("-1605593537", new Object[]{this}) : this.f53258b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2074980582") ? ((Boolean) iSurgeon.surgeon$dispatch("2074980582", new Object[]{this})).booleanValue() : this.f53257a;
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
        return this.f53257a == aVar.f53257a && i.a(this.f53258b, aVar.f53258b);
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
        boolean z12 = this.f53257a;
        int i12 = (z12 ? 1 : z12) * 31;
        String str = this.f53258b;
        return i12 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307709525")) {
            return (String) iSurgeon.surgeon$dispatch("-307709525", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DsaData(showDsa=");
        sb2.append(this.f53257a);
        sb2.append(", iconUrl=");
        return z0.b(sb2, this.f53258b, ')');
    }
}
