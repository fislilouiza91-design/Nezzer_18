package db;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f12903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f12904b;

    public c(@NotNull String str, @NotNull String str2) {
        this.f12903a = str;
        this.f12904b = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1492855565") ? (String) iSurgeon.surgeon$dispatch("1492855565", new Object[]{this}) : this.f12903a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1814787429") ? (String) iSurgeon.surgeon$dispatch("1814787429", new Object[]{this}) : this.f12904b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342846353")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("342846353", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.f12903a, cVar.f12903a) && i.a(this.f12904b, cVar.f12904b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-910253752") ? ((Integer) iSurgeon.surgeon$dispatch("-910253752", new Object[]{this})).intValue() : this.f12904b.hashCode() + (this.f12903a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1144988740")) {
            return (String) iSurgeon.surgeon$dispatch("-1144988740", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ImagerSortEvent(paramsName=");
        sb2.append(this.f12903a);
        sb2.append(", paramsValue=");
        return z0.b(sb2, this.f12904b, ')');
    }
}
