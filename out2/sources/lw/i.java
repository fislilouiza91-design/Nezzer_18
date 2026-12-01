package lw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.types.DisplayMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    @NotNull
    public final f b;

    @NotNull
    public final c c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;
    public final boolean f;

    @NotNull
    public final DisplayMode g;

    public i(@NotNull b bVar, @NotNull f fVar, @NotNull c cVar, @Nullable String str, @Nullable String str2, boolean z, @NotNull DisplayMode displayMode) {
        kotlin.jvm.internal.i.f(bVar, "coinSubState");
        kotlin.jvm.internal.i.f(fVar, "pigSubState");
        kotlin.jvm.internal.i.f(displayMode, "displayMode");
        this.a = bVar;
        this.b = fVar;
        this.c = cVar;
        this.d = str;
        this.e = str2;
        this.f = z;
        this.g = displayMode;
    }

    @NotNull
    public final b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2146373683") ? (b) iSurgeon.surgeon$dispatch("-2146373683", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1091120413") ? (String) iSurgeon.surgeon$dispatch("1091120413", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1240344169") ? (String) iSurgeon.surgeon$dispatch("-1240344169", new Object[]{this}) : this.e;
    }

    @NotNull
    public final c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-137890991") ? (c) iSurgeon.surgeon$dispatch("-137890991", new Object[]{this}) : this.c;
    }

    @NotNull
    public final f e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "135618431") ? (f) iSurgeon.surgeon$dispatch("135618431", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1929889997")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1929889997", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.i.a(this.a, iVar.a) && kotlin.jvm.internal.i.a(this.b, iVar.b) && kotlin.jvm.internal.i.a(this.c, iVar.c) && kotlin.jvm.internal.i.a(this.d, iVar.d) && kotlin.jvm.internal.i.a(this.e, iVar.e) && this.f == iVar.f && this.g == iVar.g;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2027602093") ? ((Boolean) iSurgeon.surgeon$dispatch("-2027602093", new Object[]{this})).booleanValue() : this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-616107798")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-616107798", new Object[]{this})).intValue();
        }
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.f;
        return this.g.hashCode() + ((iHashCode3 + (z ? 1 : z)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414628442")) {
            return (String) iSurgeon.surgeon$dispatch("1414628442", new Object[]{this});
        }
        return "TopBarState(coinSubState=" + this.a + ", pigSubState=" + this.b + ", messageSubState=" + this.c + ", logoImageUrl=" + this.d + ", logoLightImageUrl=" + this.e + ", isDarkMode=" + this.f + ", displayMode=" + this.g + ')';
    }
}
