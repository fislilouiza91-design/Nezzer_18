package lw;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61461a;

    public c() {
        this(3);
    }

    @Nullable
    public final Integer a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018300328")) {
            return (Integer) iSurgeon.surgeon$dispatch("1018300328", new Object[]{this});
        }
        return null;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-423649561") ? ((Boolean) iSurgeon.surgeon$dispatch("-423649561", new Object[]{this})).booleanValue() : this.f61461a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-358896288")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-358896288", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof c) && this.f61461a == ((c) obj).f61461a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-403807977")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-403807977", new Object[]{this})).intValue();
        }
        boolean z12 = this.f61461a;
        return (z12 ? 1 : z12) * 31;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1424174131") ? (String) iSurgeon.surgeon$dispatch("-1424174131", new Object[]{this}) : z0.c(new StringBuilder("MessageEntryState(visible="), ", iconTint=null)", this.f61461a);
    }

    public c(int i12) {
        this.f61461a = true;
    }
}
