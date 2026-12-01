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

    @NotNull
    public final ArrayList a;

    public f(@NotNull ArrayList arrayList) {
        this.a = arrayList;
    }

    @NotNull
    public final List<l> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "512116388") ? (List) iSurgeon.surgeon$dispatch("512116388", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-23740217")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-23740217", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof f) && this.a.equals(((f) obj).a));
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1563566718") ? ((Integer) iSurgeon.surgeon$dispatch("1563566718", new Object[]{this})).intValue() : this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "375729478")) {
            return (String) iSurgeon.surgeon$dispatch("375729478", new Object[]{this});
        }
        return "ShadingContainer(querys=" + this.a + ')';
    }
}
