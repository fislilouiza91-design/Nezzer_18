package vv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Integer a;

    @Nullable
    public final Integer b;
    public final boolean c;

    @Nullable
    public final Integer d;

    public e() {
        this(0);
    }

    public static e a(e eVar, boolean z) {
        Integer num = eVar.a;
        Integer num2 = eVar.b;
        Integer num3 = eVar.d;
        eVar.getClass();
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1142825013") ? (e) iSurgeon.surgeon$dispatch("1142825013", new Object[]{eVar, num, num2, Boolean.valueOf(z), num3, null}) : new e(num, num2, z, num3);
    }

    @Nullable
    public final Integer b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-246983452") ? (Integer) iSurgeon.surgeon$dispatch("-246983452", new Object[]{this}) : this.b;
    }

    @Nullable
    public final Integer c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1751228221") ? (Integer) iSurgeon.surgeon$dispatch("1751228221", new Object[]{this}) : this.d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2033455120") ? ((Boolean) iSurgeon.surgeon$dispatch("-2033455120", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649793808")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("649793808", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (i.a(this.a, eVar.a) && i.a(this.b, eVar.b) && this.c == eVar.c && i.a(this.d, eVar.d)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1126900935")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1126900935", new Object[]{this})).intValue();
        }
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        boolean z = this.c;
        int i = (iHashCode2 + (z ? 1 : z)) * 31;
        Integer num3 = this.d;
        return (i + (num3 != null ? num3.hashCode() : 0)) * 31;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219552227")) {
            return (String) iSurgeon.surgeon$dispatch("-219552227", new Object[]{this});
        }
        return "ThemeState(bgColor=" + this.a + ", toolbarColor=" + this.b + ", isDarkMode=" + this.c + ", venueBgColor=" + this.d + ", firstPixelColor=null)";
    }

    public /* synthetic */ e(int i) {
        this(null, null, false, null);
    }

    public e(@Nullable Integer num, @Nullable Integer num2, boolean z, @Nullable Integer num3) {
        this.a = num;
        this.b = num2;
        this.c = z;
        this.d = num3;
    }
}
