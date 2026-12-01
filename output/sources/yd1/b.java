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
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f74181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final LinkedHashMap f74182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f74183c;

    public b(@NotNull String str, @Nullable String str2, @Nullable LinkedHashMap linkedHashMap) {
        this.f74181a = str;
        this.f74182b = linkedHashMap;
        this.f74183c = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1554749088") ? (String) iSurgeon.surgeon$dispatch("1554749088", new Object[]{this}) : this.f74181a;
    }

    @Nullable
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "757610574") ? (Map) iSurgeon.surgeon$dispatch("757610574", new Object[]{this}) : this.f74182b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1651424306") ? (String) iSurgeon.surgeon$dispatch("-1651424306", new Object[]{this}) : this.f74183c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691815728")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("691815728", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f74181a.equals(bVar.f74181a) && i.a(this.f74182b, bVar.f74182b) && this.f74183c.equals(bVar.f74183c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "836278503")) {
            return ((Integer) iSurgeon.surgeon$dispatch("836278503", new Object[]{this})).intValue();
        }
        int iHashCode = this.f74181a.hashCode() * 31;
        LinkedHashMap linkedHashMap = this.f74182b;
        return this.f74183c.hashCode() + ((iHashCode + (linkedHashMap != null ? linkedHashMap.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083127293")) {
            return (String) iSurgeon.surgeon$dispatch("1083127293", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ClickEventInfo(eventName=");
        sb2.append(this.f74181a);
        sb2.append(", extraMap=");
        sb2.append(this.f74182b);
        sb2.append(", spmC=");
        return z0.b(sb2, this.f74183c, ')');
    }
}
