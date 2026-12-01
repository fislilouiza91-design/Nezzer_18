package v00;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f71164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f71165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f71166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f71167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f71168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f71169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f71170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f71171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f71172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f71173j;

    /* JADX WARN: Illegal instructions before constructor call */
    public g() {
        int i12 = 4095;
        this(i12, 0L, null, null);
    }

    public static g a(g gVar, long j12, String str, long j13, long j14, long j15, int i12) {
        boolean z12 = (i12 & 1) != 0 ? gVar.f71164a : false;
        String actionName = gVar.f71165b;
        String moduleName = gVar.f71166c;
        long j16 = gVar.f71167d;
        long j17 = (i12 & 16) != 0 ? gVar.f71168e : j12;
        String traceId = (i12 & 32) != 0 ? gVar.f71169f : str;
        boolean z13 = (i12 & 64) != 0 ? gVar.f71170g : true;
        long j18 = (i12 & 128) != 0 ? gVar.f71171h : j13;
        long j19 = (i12 & 256) != 0 ? gVar.f71172i : j14;
        long j22 = (i12 & 512) != 0 ? gVar.f71173j : j15;
        gVar.getClass();
        gVar.getClass();
        gVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194746674")) {
            return (g) iSurgeon.surgeon$dispatch("-1194746674", new Object[]{gVar, Boolean.valueOf(z12), actionName, moduleName, Long.valueOf(j16), Long.valueOf(j17), traceId, Boolean.valueOf(z13), Long.valueOf(j18), Long.valueOf(j19), Long.valueOf(j22), 0L, 0L});
        }
        i.f(actionName, "actionName");
        i.f(moduleName, "moduleName");
        i.f(traceId, "traceId");
        return new g(z12, actionName, moduleName, j16, j17, traceId, z13, j18, j19, j22);
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-215044882") ? (String) iSurgeon.surgeon$dispatch("-215044882", new Object[]{this}) : this.f71165b;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1192620754") ? ((Long) iSurgeon.surgeon$dispatch("1192620754", new Object[]{this})).longValue() : this.f71167d;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "921640123") ? ((Long) iSurgeon.surgeon$dispatch("921640123", new Object[]{this})).longValue() : this.f71173j;
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2093930260") ? ((Long) iSurgeon.surgeon$dispatch("2093930260", new Object[]{this})).longValue() : this.f71171h;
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
            if (this.f71164a == gVar.f71164a && i.a(this.f71165b, gVar.f71165b) && i.a(this.f71166c, gVar.f71166c) && this.f71167d == gVar.f71167d && this.f71168e == gVar.f71168e && i.a(this.f71169f, gVar.f71169f) && this.f71170g == gVar.f71170g && this.f71171h == gVar.f71171h && this.f71172i == gVar.f71172i && this.f71173j == gVar.f71173j) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-494726364") ? (String) iSurgeon.surgeon$dispatch("-494726364", new Object[]{this}) : this.f71166c;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "423688942") ? ((Boolean) iSurgeon.surgeon$dispatch("423688942", new Object[]{this})).booleanValue() : this.f71170g;
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-816812463") ? ((Long) iSurgeon.surgeon$dispatch("-816812463", new Object[]{this})).longValue() : this.f71168e;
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
        boolean z12 = this.f71164a;
        if (z12) {
            r1 = z12;
            r1 = 1;
        }
        r1 = z12;
        int iA = d1.a(d1.a(r1 * 31, 31, this.f71165b), 31, this.f71166c);
        long j12 = this.f71167d;
        int i12 = (iA + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f71168e;
        int iA2 = d1.a((i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31, 31, this.f71169f);
        boolean z13 = this.f71170g;
        ?? r6 = z13 ? 1 : z13;
        long j14 = this.f71171h;
        int i13 = (((iA2 + r6) * 31) + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f71172i;
        int i14 = (i13 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f71173j;
        int i15 = (int) 0;
        return ((((i14 + ((int) (j16 ^ (j16 >>> 32)))) * 31) + i15) * 31) + i15;
    }

    public final long i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "974458097") ? ((Long) iSurgeon.surgeon$dispatch("974458097", new Object[]{this})).longValue() : this.f71172i;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2094980471") ? (String) iSurgeon.surgeon$dispatch("-2094980471", new Object[]{this}) : this.f71169f;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-155716606") ? ((Boolean) iSurgeon.surgeon$dispatch("-155716606", new Object[]{this})).booleanValue() : this.f71164a;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065591317")) {
            return (String) iSurgeon.surgeon$dispatch("-2065591317", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("TrackCycleState(isNeedTrack=");
        sb2.append(this.f71164a);
        sb2.append(", actionName=");
        sb2.append(this.f71165b);
        sb2.append(", moduleName=");
        sb2.append(this.f71166c);
        sb2.append(", actionStartTime=");
        sb2.append(this.f71167d);
        sb2.append(", receiveDataTime=");
        sb2.append(this.f71168e);
        sb2.append(", traceId=");
        sb2.append(this.f71169f);
        sb2.append(", receiveData=");
        sb2.append(this.f71170g);
        sb2.append(", maxCardRenderTime=");
        sb2.append(this.f71171h);
        sb2.append(", renderFinishTime=");
        sb2.append(this.f71172i);
        sb2.append(", lastItemRenderTime=");
        return a50.a.d(sb2, this.f71173j, ", nonStreamRequestStartTime=0, nonStreamRequestEndTime=0)");
    }

    public /* synthetic */ g(int i12, long j12, String str, String str2) {
        this((i12 & 1) == 0, (i12 & 2) != 0 ? "" : str, (i12 & 4) != 0 ? "" : str2, (i12 & 8) != 0 ? 0L : j12, 0L, "", false, 0L, 0L, 0L);
    }

    public g(boolean z12, @NotNull String actionName, @NotNull String moduleName, long j12, long j13, @NotNull String str, boolean z13, long j14, long j15, long j16) {
        i.f(actionName, "actionName");
        i.f(moduleName, "moduleName");
        this.f71164a = z12;
        this.f71165b = actionName;
        this.f71166c = moduleName;
        this.f71167d = j12;
        this.f71168e = j13;
        this.f71169f = str;
        this.f71170g = z13;
        this.f71171h = j14;
        this.f71172i = j15;
        this.f71173j = j16;
    }
}
