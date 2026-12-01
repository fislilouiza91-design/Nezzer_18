package qq;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Objects;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f66702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f66703b;

    public a(@NotNull String event, @NotNull String data) {
        i.f(event, "event");
        i.f(data, "data");
        this.f66702a = event;
        this.f66703b = data;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-774246906") ? (String) iSurgeon.surgeon$dispatch("-774246906", new Object[]{this}) : this.f66703b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950173684") ? (String) iSurgeon.surgeon$dispatch("950173684", new Object[]{this}) : this.f66702a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391421905")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1391421905", new Object[]{this, obj})).booleanValue();
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f66702a, aVar.f66702a) && i.a(this.f66703b, aVar.f66703b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1250107272") ? ((Integer) iSurgeon.surgeon$dispatch("1250107272", new Object[]{this})).intValue() : Objects.hash(this.f66702a, this.f66703b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296082300")) {
            return (String) iSurgeon.surgeon$dispatch("1296082300", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AdcEventData(event=");
        sb2.append(this.f66702a);
        sb2.append(", data=");
        return z0.b(sb2, this.f66703b, ')');
    }
}
