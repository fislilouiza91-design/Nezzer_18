package xw;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f73446b;

    public f(int i12, @Nullable String str) {
        this.f73445a = i12;
        this.f73446b = str;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "651797621") ? (String) iSurgeon.surgeon$dispatch("651797621", new Object[]{this}) : this.f73446b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1385071887") ? ((Integer) iSurgeon.surgeon$dispatch("-1385071887", new Object[]{this})).intValue() : this.f73445a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1102691282")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1102691282", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f73445a == fVar.f73445a && i.a(this.f73446b, fVar.f73446b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420238309")) {
            return ((Integer) iSurgeon.surgeon$dispatch("420238309", new Object[]{this})).intValue();
        }
        int i12 = this.f73445a * 31;
        String str = this.f73446b;
        return i12 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1287984831")) {
            return (String) iSurgeon.surgeon$dispatch("1287984831", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("TabClickEvent(position=");
        sb2.append(this.f73445a);
        sb2.append(", appUrlParamsJson=");
        return z0.b(sb2, this.f73446b, ')');
    }
}
