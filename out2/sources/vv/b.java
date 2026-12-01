package vv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.appBar.types.AtmosphereMode;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AtmosphereMode a;

    @Nullable
    public final String b;

    @NotNull
    public final e c;

    @Nullable
    public final Integer d;

    public b(@NotNull AtmosphereMode atmosphereMode, @Nullable String str, @NotNull e eVar, @Nullable Integer num) {
        i.f(atmosphereMode, "mode");
        this.a = atmosphereMode;
        this.b = str;
        this.c = eVar;
        this.d = num;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "86445082") ? (String) iSurgeon.surgeon$dispatch("86445082", new Object[]{this}) : this.b;
    }

    @NotNull
    public final AtmosphereMode b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1947772405") ? (AtmosphereMode) iSurgeon.surgeon$dispatch("1947772405", new Object[]{this}) : this.a;
    }

    @NotNull
    public final e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-726059934") ? (e) iSurgeon.surgeon$dispatch("-726059934", new Object[]{this}) : this.c;
    }

    @Nullable
    public final Integer d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2036459135") ? (Integer) iSurgeon.surgeon$dispatch("-2036459135", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500448261")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-500448261", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && i.a(this.d, bVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015214670")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1015214670", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Integer num = this.d;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517317998")) {
            return (String) iSurgeon.surgeon$dispatch("-1517317998", new Object[]{this});
        }
        return "AtmosphereSpec(mode=" + this.a + ", imageUrl=" + this.b + ", theme=" + this.c + ", topBackgroundColor=" + this.d + ')';
    }
}
