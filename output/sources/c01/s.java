package c01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f6233b;

    public s(@NotNull String str, @Nullable Map<String, String> map) {
        this.f6232a = str;
        this.f6233b = map;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "201199309") ? (String) iSurgeon.surgeon$dispatch("201199309", new Object[]{this}) : this.f6232a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "881557299")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("881557299", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof s) {
                s sVar = (s) obj;
                if (!kotlin.jvm.internal.i.a(this.f6232a, sVar.f6232a) || !kotlin.jvm.internal.i.a(this.f6233b, sVar.f6233b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1651128554")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1651128554", new Object[]{this})).intValue();
        }
        String str = this.f6232a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, String> map = this.f6233b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1624818598")) {
            return (String) iSurgeon.surgeon$dispatch("-1624818598", new Object[]{this});
        }
        return "ExposureEventInfo(eventId=" + this.f6232a + ", extraMap=" + this.f6233b + ")";
    }
}
