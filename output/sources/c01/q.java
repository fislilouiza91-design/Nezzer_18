package c01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final LinkedHashMap f6229b;

    public q(@Nullable LinkedHashMap linkedHashMap, @NotNull String str) {
        this.f6228a = str;
        this.f6229b = linkedHashMap;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-777907171") ? (String) iSurgeon.surgeon$dispatch("-777907171", new Object[]{this}) : this.f6228a;
    }

    @Nullable
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2134314104") ? (Map) iSurgeon.surgeon$dispatch("-2134314104", new Object[]{this}) : this.f6229b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648398154")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-648398154", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof q) {
                q qVar = (q) obj;
                if (!this.f6228a.equals(qVar.f6228a) || !this.f6229b.equals(qVar.f6229b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-491890067") ? ((Integer) iSurgeon.surgeon$dispatch("-491890067", new Object[]{this})).intValue() : this.f6229b.hashCode() + (this.f6228a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1808797385")) {
            return (String) iSurgeon.surgeon$dispatch("-1808797385", new Object[]{this});
        }
        return "ClickEventInfo(controlName=" + this.f6228a + ", extraMap=" + this.f6229b + ")";
    }
}
