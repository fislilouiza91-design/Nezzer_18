package ax0;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends eg0.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5305a;

    public b() {
        super("bindPayMethodResult");
        this.f5305a = true;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90568363")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("90568363", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof b) && this.f5305a == ((b) obj).f5305a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615341982")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-615341982", new Object[]{this})).intValue();
        }
        boolean z12 = this.f5305a;
        return (z12 ? 1 : z12) * 31;
    }

    @Override // eg0.a
    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-375671838") ? (String) iSurgeon.surgeon$dispatch("-375671838", new Object[]{this}) : z0.c(new StringBuilder("BindPayMethodResultEvent(success="), ", errorMessage=null)", this.f5305a);
    }
}
