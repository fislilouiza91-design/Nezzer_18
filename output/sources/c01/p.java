package c01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f6223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f6224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f6225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f6226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Object f6227f;

    public p(@NotNull String eventId, @NotNull String compKey, @NotNull String errorCode, @Nullable String str, @Nullable String str2, @Nullable Map<String, String> map) {
        kotlin.jvm.internal.i.f(eventId, "eventId");
        kotlin.jvm.internal.i.f(compKey, "compKey");
        kotlin.jvm.internal.i.f(errorCode, "errorCode");
        this.f6222a = eventId;
        this.f6223b = compKey;
        this.f6224c = errorCode;
        this.f6225d = str;
        this.f6226e = str2;
        this.f6227f = map;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1952597231") ? (String) iSurgeon.surgeon$dispatch("-1952597231", new Object[]{this}) : this.f6223b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1840107355") ? (String) iSurgeon.surgeon$dispatch("-1840107355", new Object[]{this}) : this.f6226e;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1580460118") ? (String) iSurgeon.surgeon$dispatch("1580460118", new Object[]{this}) : this.f6224c;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1032326674") ? (String) iSurgeon.surgeon$dispatch("-1032326674", new Object[]{this}) : this.f6225d;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "342924054") ? (String) iSurgeon.surgeon$dispatch("342924054", new Object[]{this}) : this.f6222a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "136347530")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("136347530", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof p) {
                p pVar = (p) obj;
                if (!kotlin.jvm.internal.i.a(this.f6222a, pVar.f6222a) || !kotlin.jvm.internal.i.a(this.f6223b, pVar.f6223b) || !kotlin.jvm.internal.i.a(this.f6224c, pVar.f6224c) || !kotlin.jvm.internal.i.a(this.f6225d, pVar.f6225d) || !kotlin.jvm.internal.i.a(this.f6226e, pVar.f6226e) || !kotlin.jvm.internal.i.a(this.f6227f, pVar.f6227f)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @Nullable
    public final Map<String, String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "717965620") ? (Map) iSurgeon.surgeon$dispatch("717965620", new Object[]{this}) : this.f6227f;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1088370879")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1088370879", new Object[]{this})).intValue();
        }
        String str = this.f6222a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f6223b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f6224c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f6225d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f6226e;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Object obj = this.f6227f;
        return iHashCode5 + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043482339")) {
            return (String) iSurgeon.surgeon$dispatch("1043482339", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AlertEventInfo(eventId=");
        sb2.append(this.f6222a);
        sb2.append(", compKey=");
        sb2.append(this.f6223b);
        sb2.append(", errorCode=");
        sb2.append(this.f6224c);
        sb2.append(", errorMsg=");
        sb2.append(this.f6225d);
        sb2.append(", configInfo=");
        sb2.append(this.f6226e);
        sb2.append(", extraMap=");
        return androidx.core.util.c.a(sb2, ")", this.f6227f);
    }
}
