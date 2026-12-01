package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f54107a;

    public f(@NotNull ArrayList arrayList) {
        this.f54107a = arrayList;
    }

    @NotNull
    public final List<l> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "512116388") ? (List) iSurgeon.surgeon$dispatch("512116388", new Object[]{this}) : this.f54107a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-23740217")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-23740217", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof f) && this.f54107a.equals(((f) obj).f54107a));
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1563566718") ? ((Integer) iSurgeon.surgeon$dispatch("1563566718", new Object[]{this})).intValue() : this.f54107a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "375729478")) {
            return (String) iSurgeon.surgeon$dispatch("375729478", new Object[]{this});
        }
        return "ShadingContainer(querys=" + this.f54107a + ')';
    }
}
