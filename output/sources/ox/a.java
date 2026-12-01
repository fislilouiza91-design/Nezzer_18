package ox;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f65211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f65212b;

    public a(@NotNull String str, @NotNull String str2) {
        this.f65211a = str;
        this.f65212b = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1463104812") ? (String) iSurgeon.surgeon$dispatch("1463104812", new Object[]{this}) : this.f65211a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2093395266") ? (String) iSurgeon.surgeon$dispatch("-2093395266", new Object[]{this}) : this.f65212b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765152258")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1765152258", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f65211a, aVar.f65211a) && i.a(this.f65212b, aVar.f65212b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "280336821") ? ((Integer) iSurgeon.surgeon$dispatch("280336821", new Object[]{this})).intValue() : this.f65212b.hashCode() + (this.f65211a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068436241")) {
            return (String) iSurgeon.surgeon$dispatch("-2068436241", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DebugTestParam(key=");
        sb2.append(this.f65211a);
        sb2.append(", value=");
        return z0.b(sb2, this.f65212b, ')');
    }
}
