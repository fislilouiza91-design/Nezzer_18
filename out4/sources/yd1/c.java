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

    @NotNull
    public final String a;

    @Nullable
    public final LinkedHashMap b;

    @Nullable
    public final String c;

    public c(@NotNull String str, @Nullable String str2, @Nullable LinkedHashMap linkedHashMap) {
        this.a = str;
        this.b = linkedHashMap;
        this.c = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1413212425") ? (String) iSurgeon.surgeon$dispatch("-1413212425", new Object[]{this}) : this.a;
    }

    @Nullable
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1371243483") ? (Map) iSurgeon.surgeon$dispatch("-1371243483", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1165907689") ? (String) iSurgeon.surgeon$dispatch("-1165907689", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177332345")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1177332345", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.a.equals(cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c)) {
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
        int iHashCode = this.a.hashCode() * 31;
        LinkedHashMap linkedHashMap = this.b;
        int iHashCode2 = (iHashCode + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045726764")) {
            return (String) iSurgeon.surgeon$dispatch("-1045726764", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ExposureEventInfo(eventName=");
        sb.append(this.a);
        sb.append(", extraMap=");
        sb.append(this.b);
        sb.append(", spmC=");
        return z0.b(sb, this.c, ')');
    }
}
