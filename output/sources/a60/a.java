package a60;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f163a;

    public a(@NotNull String str) {
        this.f163a = str;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074791207")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2074791207", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1017870458") ? (String) iSurgeon.surgeon$dispatch("-1017870458", new Object[]{this}) : this.f163a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422903820")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-422903820", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f163a.equals(((a) obj).f163a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2065521579") ? ((Integer) iSurgeon.surgeon$dispatch("2065521579", new Object[]{this})).intValue() : (this.f163a.hashCode() * 31) + 1;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "886559673") ? (String) iSurgeon.surgeon$dispatch("886559673", new Object[]{this}) : a0.b(new StringBuilder("EnergyNavParams(url="), this.f163a, ", showH5Overlay=true)");
    }
}
