package a9;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f89a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f90b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f91c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public LinkedHashMap f92d;

    public k() {
        throw null;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1773475479") ? (String) iSurgeon.surgeon$dispatch("-1773475479", new Object[]{this}) : this.f91c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "880491837") ? (String) iSurgeon.surgeon$dispatch("880491837", new Object[]{this}) : this.f89a;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "192203656") ? (String) iSurgeon.surgeon$dispatch("192203656", new Object[]{this}) : this.f90b;
    }

    @Nullable
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "525353281") ? (Map) iSurgeon.surgeon$dispatch("525353281", new Object[]{this}) : this.f92d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334994627")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1334994627", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof k) {
                k kVar = (k) obj;
                if (kotlin.jvm.internal.i.a(this.f89a, kVar.f89a) && kotlin.jvm.internal.i.a(this.f90b, kVar.f90b) && kotlin.jvm.internal.i.a(this.f91c, kVar.f91c) && this.f92d.equals(kVar.f92d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221738618")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1221738618", new Object[]{this})).intValue();
        }
        String str = this.f89a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f90b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f91c;
        return this.f92d.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-453163318")) {
            return (String) iSurgeon.surgeon$dispatch("-453163318", new Object[]{this});
        }
        return "SearchTrackAsyncBean(eventId=" + this.f89a + ", pageName=" + this.f90b + ", arg1=" + this.f91c + ", params=" + this.f92d + ')';
    }
}
