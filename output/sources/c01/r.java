package c01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final LinkedHashMap f6231b;

    public r(@Nullable LinkedHashMap linkedHashMap, @NotNull String eventId) {
        kotlin.jvm.internal.i.f(eventId, "eventId");
        this.f6230a = eventId;
        this.f6231b = linkedHashMap;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1172627485") ? (String) iSurgeon.surgeon$dispatch("-1172627485", new Object[]{this}) : this.f6230a;
    }

    @Nullable
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "519740737") ? (Map) iSurgeon.surgeon$dispatch("519740737", new Object[]{this}) : this.f6231b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948256803")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1948256803", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof r) {
                r rVar = (r) obj;
                if (!kotlin.jvm.internal.i.a(this.f6230a, rVar.f6230a) || !this.f6231b.equals(rVar.f6231b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673182316")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1673182316", new Object[]{this})).intValue();
        }
        String str = this.f6230a;
        return this.f6231b.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845257456")) {
            return (String) iSurgeon.surgeon$dispatch("845257456", new Object[]{this});
        }
        return "CustomEventInfo(eventId=" + this.f6230a + ", extraMap=" + this.f6231b + ")";
    }
}
