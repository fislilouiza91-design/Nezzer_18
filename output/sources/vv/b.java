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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtmosphereMode f71752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f71753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f71754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f71755d;

    public b(@NotNull AtmosphereMode mode, @Nullable String str, @NotNull e eVar, @Nullable Integer num) {
        i.f(mode, "mode");
        this.f71752a = mode;
        this.f71753b = str;
        this.f71754c = eVar;
        this.f71755d = num;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "86445082") ? (String) iSurgeon.surgeon$dispatch("86445082", new Object[]{this}) : this.f71753b;
    }

    @NotNull
    public final AtmosphereMode b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1947772405") ? (AtmosphereMode) iSurgeon.surgeon$dispatch("1947772405", new Object[]{this}) : this.f71752a;
    }

    @NotNull
    public final e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-726059934") ? (e) iSurgeon.surgeon$dispatch("-726059934", new Object[]{this}) : this.f71754c;
    }

    @Nullable
    public final Integer d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2036459135") ? (Integer) iSurgeon.surgeon$dispatch("-2036459135", new Object[]{this}) : this.f71755d;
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
        return this.f71752a == bVar.f71752a && i.a(this.f71753b, bVar.f71753b) && i.a(this.f71754c, bVar.f71754c) && i.a(this.f71755d, bVar.f71755d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015214670")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1015214670", new Object[]{this})).intValue();
        }
        int iHashCode = this.f71752a.hashCode() * 31;
        String str = this.f71753b;
        int iHashCode2 = (this.f71754c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Integer num = this.f71755d;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517317998")) {
            return (String) iSurgeon.surgeon$dispatch("-1517317998", new Object[]{this});
        }
        return "AtmosphereSpec(mode=" + this.f71752a + ", imageUrl=" + this.f71753b + ", theme=" + this.f71754c + ", topBackgroundColor=" + this.f71755d + ')';
    }
}
