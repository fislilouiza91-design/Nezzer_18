package yd1;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f74184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final LinkedHashMap f74185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f74186c;

    public c(@NotNull String str, @Nullable String str2, @Nullable LinkedHashMap linkedHashMap) {
        this.f74184a = str;
        this.f74185b = linkedHashMap;
        this.f74186c = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1413212425") ? (String) iSurgeon.surgeon$dispatch("-1413212425", new Object[]{this}) : this.f74184a;
    }

    @Nullable
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1371243483") ? (Map) iSurgeon.surgeon$dispatch("-1371243483", new Object[]{this}) : this.f74185b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1165907689") ? (String) iSurgeon.surgeon$dispatch("-1165907689", new Object[]{this}) : this.f74186c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177332345")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1177332345", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.f74184a.equals(cVar.f74184a) && i.a(this.f74185b, cVar.f74185b) && i.a(this.f74186c, cVar.f74186c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412700624")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-412700624", new Object[]{this})).intValue();
        }
        int iHashCode = this.f74184a.hashCode() * 31;
        LinkedHashMap linkedHashMap = this.f74185b;
        int iHashCode2 = (iHashCode + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31;
        String str = this.f74186c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045726764")) {
            return (String) iSurgeon.surgeon$dispatch("-1045726764", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ExposureEventInfo(eventName=");
        sb2.append(this.f74184a);
        sb2.append(", extraMap=");
        sb2.append(this.f74185b);
        sb2.append(", spmC=");
        return z0.b(sb2, this.f74186c, ')');
    }
}
