package v00;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;
    public final long d;
    public final long e;

    @NotNull
    public final String f;
    public final boolean g;
    public final long h;
    public final long i;
    public final long j;

    /* JADX WARN: Illegal instructions before constructor call */
    public g() {
        int i = 4095;
        this(i, 0L, null, null);
    }

    public static g a(g gVar, long j, String str, long j2, long j3, long j4, int i) {
        boolean z = (i & 1) != 0 ? gVar.a : false;
        String str2 = gVar.b;
        String str3 = gVar.c;
        long j5 = gVar.d;
        long j6 = (i & 16) != 0 ? gVar.e : j;
        String str4 = (i & 32) != 0 ? gVar.f : str;
        boolean z2 = (i & 64) != 0 ? gVar.g : true;
        long j7 = (i & 128) != 0 ? gVar.h : j2;
        long j8 = (i & 256) != 0 ? gVar.i : j3;
        long j9 = (i & 512) != 0 ? gVar.j : j4;
        gVar.getClass();
        gVar.getClass();
        gVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194746674")) {
            return (g) iSurgeon.surgeon$dispatch("-1194746674", new Object[]{gVar, Boolean.valueOf(z), str2, str3, Long.valueOf(j5), Long.valueOf(j6), str4, Boolean.valueOf(z2), Long.valueOf(j7), Long.valueOf(j8), Long.valueOf(j9), 0L, 0L});
        }
        i.f(str2, "actionName");
        i.f(str3, AHEWrapperView.MODULE_NAME);
        i.f(str4, "traceId");
        return new g(z, str2, str3, j5, j6, str4, z2, j7, j8, j9);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-215044882") ? (String) iSurgeon.surgeon$dispatch("-215044882", new Object[]{this}) : this.b;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1192620754") ? ((Long) iSurgeon.surgeon$dispatch("1192620754", new Object[]{this})).longValue() : this.d;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "921640123") ? ((Long) iSurgeon.surgeon$dispatch("921640123", new Object[]{this})).longValue() : this.j;
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2093930260") ? ((Long) iSurgeon.surgeon$dispatch("2093930260", new Object[]{this})).longValue() : this.h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487965822")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1487965822", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.a == gVar.a && i.a(this.b, gVar.b) && i.a(this.c, gVar.c) && this.d == gVar.d && this.e == gVar.e && i.a(this.f, gVar.f) && this.g == gVar.g && this.h == gVar.h && this.i == gVar.i && this.j == gVar.j) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-494726364") ? (String) iSurgeon.surgeon$dispatch("-494726364", new Object[]{this}) : this.c;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "423688942") ? ((Boolean) iSurgeon.surgeon$dispatch("423688942", new Object[]{this})).booleanValue() : this.g;
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-816812463") ? ((Long) iSurgeon.surgeon$dispatch("-816812463", new Object[]{this})).longValue() : this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    public final int hashCode() {
        ?? r1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "262318393")) {
            return ((Integer) iSurgeon.surgeon$dispatch("262318393", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        if (z) {
            r1 = z;
            r1 = 1;
        }
        r1 = z;
        int iA = d1.a(d1.a(r1 * 31, 31, this.b), 31, this.c);
        long j = this.d;
        int i = (iA + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int iA2 = d1.a((i + ((int) (j2 ^ (j2 >>> 32)))) * 31, 31, this.f);
        boolean z2 = this.g;
        ?? r0 = z2 ? 1 : z2;
        long j3 = this.h;
        int i2 = (((iA2 + r0) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.i;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.j;
        int i4 = (int) 0;
        return ((((i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + i4) * 31) + i4;
    }

    public final long i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "974458097") ? ((Long) iSurgeon.surgeon$dispatch("974458097", new Object[]{this})).longValue() : this.i;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2094980471") ? (String) iSurgeon.surgeon$dispatch("-2094980471", new Object[]{this}) : this.f;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-155716606") ? ((Boolean) iSurgeon.surgeon$dispatch("-155716606", new Object[]{this})).booleanValue() : this.a;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065591317")) {
            return (String) iSurgeon.surgeon$dispatch("-2065591317", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("TrackCycleState(isNeedTrack=");
        sb.append(this.a);
        sb.append(", actionName=");
        sb.append(this.b);
        sb.append(", moduleName=");
        sb.append(this.c);
        sb.append(", actionStartTime=");
        sb.append(this.d);
        sb.append(", receiveDataTime=");
        sb.append(this.e);
        sb.append(", traceId=");
        sb.append(this.f);
        sb.append(", receiveData=");
        sb.append(this.g);
        sb.append(", maxCardRenderTime=");
        sb.append(this.h);
        sb.append(", renderFinishTime=");
        sb.append(this.i);
        sb.append(", lastItemRenderTime=");
        return a50.a.d(sb, this.j, ", nonStreamRequestStartTime=0, nonStreamRequestEndTime=0)");
    }

    public /* synthetic */ g(int i, long j, String str, String str2) {
        this((i & 1) == 0, (i & 2) != 0 ? InitSecurityBridge.BLANK_STRING : str, (i & 4) != 0 ? InitSecurityBridge.BLANK_STRING : str2, (i & 8) != 0 ? 0L : j, 0L, InitSecurityBridge.BLANK_STRING, false, 0L, 0L, 0L);
    }

    public g(boolean z, @NotNull String str, @NotNull String str2, long j, long j2, @NotNull String str3, boolean z2, long j3, long j4, long j5) {
        i.f(str, "actionName");
        i.f(str2, AHEWrapperView.MODULE_NAME);
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = str3;
        this.g = z2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
    }
}
