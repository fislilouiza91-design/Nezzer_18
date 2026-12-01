package vv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Integer f71756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Integer f71757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f71759d;

    public e() {
        this(0);
    }

    public static e a(e eVar, boolean z12) {
        Integer num = eVar.f71756a;
        Integer num2 = eVar.f71757b;
        Integer num3 = eVar.f71759d;
        eVar.getClass();
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1142825013") ? (e) iSurgeon.surgeon$dispatch("1142825013", new Object[]{eVar, num, num2, Boolean.valueOf(z12), num3, null}) : new e(num, num2, z12, num3);
    }

    @Nullable
    public final Integer b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-246983452") ? (Integer) iSurgeon.surgeon$dispatch("-246983452", new Object[]{this}) : this.f71757b;
    }

    @Nullable
    public final Integer c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1751228221") ? (Integer) iSurgeon.surgeon$dispatch("1751228221", new Object[]{this}) : this.f71759d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2033455120") ? ((Boolean) iSurgeon.surgeon$dispatch("-2033455120", new Object[]{this})).booleanValue() : this.f71758c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649793808")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("649793808", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (i.a(this.f71756a, eVar.f71756a) && i.a(this.f71757b, eVar.f71757b) && this.f71758c == eVar.f71758c && i.a(this.f71759d, eVar.f71759d)) {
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
        Integer num = this.f71756a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f71757b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        boolean z12 = this.f71758c;
        int i12 = (iHashCode2 + (z12 ? 1 : z12)) * 31;
        Integer num3 = this.f71759d;
        return (i12 + (num3 != null ? num3.hashCode() : 0)) * 31;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219552227")) {
            return (String) iSurgeon.surgeon$dispatch("-219552227", new Object[]{this});
        }
        return "ThemeState(bgColor=" + this.f71756a + ", toolbarColor=" + this.f71757b + ", isDarkMode=" + this.f71758c + ", venueBgColor=" + this.f71759d + ", firstPixelColor=null)";
    }

    public /* synthetic */ e(int i12) {
        this(null, null, false, null);
    }

    public e(@Nullable Integer num, @Nullable Integer num2, boolean z12, @Nullable Integer num3) {
        this.f71756a = num;
        this.f71757b = num2;
        this.f71758c = z12;
        this.f71759d = num3;
    }
}
