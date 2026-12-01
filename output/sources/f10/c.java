package f10;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f52565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f52566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f52567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f52568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f52569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f52570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f52571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f52572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f52573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f52574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f52575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f52576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f52577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f52578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f52579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f52580p;

    public c() {
        this(0);
    }

    public static c a(c cVar, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, String str, String str2, long j22, long j23, boolean z12, int i12) {
        char c12;
        char c13;
        long j24;
        long j25 = (i12 & 1) != 0 ? cVar.f52565a : j12;
        long j26 = (i12 & 2) != 0 ? cVar.f52566b : j13;
        long j27 = (i12 & 4) != 0 ? cVar.f52567c : j14;
        long j28 = (i12 & 8) != 0 ? cVar.f52568d : j15;
        long j29 = (i12 & 16) != 0 ? cVar.f52569e : j16;
        long j32 = (i12 & 32) != 0 ? cVar.f52570f : j17;
        long j33 = (i12 & 64) != 0 ? cVar.f52571g : j18;
        long j34 = (i12 & 128) != 0 ? cVar.f52572h : j19;
        String serverCost = (i12 & 256) != 0 ? cVar.f52573i : str;
        String costTrackData = (i12 & 512) != 0 ? cVar.f52574j : str2;
        if ((i12 & 1024) != 0) {
            c12 = 16;
            c13 = '\b';
            j24 = cVar.f52575k;
        } else {
            c12 = 16;
            c13 = '\b';
            j24 = j22;
        }
        long j35 = (i12 & 2048) != 0 ? cVar.f52576l : j23;
        boolean z13 = (i12 & 4096) != 0 ? cVar.f52577m : z12;
        boolean z14 = (i12 & 8192) != 0 ? cVar.f52578n : true;
        boolean z15 = (i12 & 16384) != 0 ? cVar.f52579o : true;
        boolean z16 = (i12 & 32768) != 0 ? cVar.f52580p : true;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-1075322320")) {
            i.f(serverCost, "serverCost");
            i.f(costTrackData, "costTrackData");
            return new c(j25, j26, j27, j28, j29, j32, j33, j34, serverCost, costTrackData, j24, j35, z13, z14, z15, z16);
        }
        Long lValueOf = Long.valueOf(j25);
        Long lValueOf2 = Long.valueOf(j26);
        Long lValueOf3 = Long.valueOf(j27);
        Long lValueOf4 = Long.valueOf(j28);
        Long lValueOf5 = Long.valueOf(j29);
        Long lValueOf6 = Long.valueOf(j32);
        Long lValueOf7 = Long.valueOf(j33);
        Long lValueOf8 = Long.valueOf(j34);
        Long lValueOf9 = Long.valueOf(j24);
        Long lValueOf10 = Long.valueOf(j35);
        Boolean boolValueOf = Boolean.valueOf(z13);
        Boolean boolValueOf2 = Boolean.valueOf(z14);
        Boolean boolValueOf3 = Boolean.valueOf(z15);
        Boolean boolValueOf4 = Boolean.valueOf(z16);
        Object[] objArr = new Object[17];
        objArr[0] = cVar;
        objArr[1] = lValueOf;
        objArr[2] = lValueOf2;
        objArr[3] = lValueOf3;
        objArr[4] = lValueOf4;
        objArr[5] = lValueOf5;
        objArr[6] = lValueOf6;
        objArr[7] = lValueOf7;
        objArr[c13] = lValueOf8;
        objArr[9] = serverCost;
        objArr[10] = costTrackData;
        objArr[11] = lValueOf9;
        objArr[12] = lValueOf10;
        objArr[13] = boolValueOf;
        objArr[14] = boolValueOf2;
        objArr[15] = boolValueOf3;
        objArr[c12] = boolValueOf4;
        return (c) iSurgeon.surgeon$dispatch("-1075322320", objArr);
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "222638946") ? ((Long) iSurgeon.surgeon$dispatch("222638946", new Object[]{this})).longValue() : this.f52576l;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1840942253") ? ((Long) iSurgeon.surgeon$dispatch("1840942253", new Object[]{this})).longValue() : this.f52570f;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1401837498") ? ((Long) iSurgeon.surgeon$dispatch("-1401837498", new Object[]{this})).longValue() : this.f52569e;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-207683153") ? (String) iSurgeon.surgeon$dispatch("-207683153", new Object[]{this}) : this.f52574j;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424525604")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("424525604", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f52565a == cVar.f52565a && this.f52566b == cVar.f52566b && this.f52567c == cVar.f52567c && this.f52568d == cVar.f52568d && this.f52569e == cVar.f52569e && this.f52570f == cVar.f52570f && this.f52571g == cVar.f52571g && this.f52572h == cVar.f52572h && i.a(this.f52573i, cVar.f52573i) && i.a(this.f52574j, cVar.f52574j) && this.f52575k == cVar.f52575k && this.f52576l == cVar.f52576l && this.f52577m == cVar.f52577m && this.f52578n == cVar.f52578n && this.f52579o == cVar.f52579o && this.f52580p == cVar.f52580p;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1847265792") ? ((Long) iSurgeon.surgeon$dispatch("1847265792", new Object[]{this})).longValue() : this.f52575k;
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "256837677") ? ((Long) iSurgeon.surgeon$dispatch("256837677", new Object[]{this})).longValue() : this.f52565a;
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-250686512") ? ((Long) iSurgeon.surgeon$dispatch("-250686512", new Object[]{this})).longValue() : this.f52568d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final int hashCode() {
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776581339")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1776581339", new Object[]{this})).intValue();
        }
        long j12 = this.f52565a;
        long j13 = this.f52566b;
        int i12 = ((((int) (j12 ^ (j12 >>> 32))) * 31) + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f52567c;
        int i13 = (i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f52568d;
        int i14 = (i13 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f52569e;
        int i15 = (i14 + ((int) (j16 ^ (j16 >>> 32)))) * 31;
        long j17 = this.f52570f;
        int i16 = (i15 + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        long j18 = this.f52571g;
        int i17 = (i16 + ((int) (j18 ^ (j18 >>> 32)))) * 31;
        long j19 = this.f52572h;
        int iA = d1.a(d1.a((i17 + ((int) (j19 ^ (j19 >>> 32)))) * 31, 31, this.f52573i), 31, this.f52574j);
        long j22 = this.f52575k;
        int i18 = (iA + ((int) (j22 ^ (j22 >>> 32)))) * 31;
        long j23 = this.f52576l;
        int i19 = (i18 + ((int) (j23 ^ (j23 >>> 32)))) * 31;
        boolean z12 = this.f52577m;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i22 = (i19 + r6) * 31;
        boolean z13 = this.f52578n;
        ?? r12 = z13;
        if (z13) {
            r12 = 1;
        }
        int i23 = (i22 + r12) * 31;
        boolean z14 = this.f52579o;
        ?? r13 = z14;
        if (z14) {
            r13 = 1;
        }
        int i24 = (i23 + r13) * 31;
        boolean z15 = this.f52580p;
        return i24 + (z15 ? 1 : z15);
    }

    public final long i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1412386135") ? ((Long) iSurgeon.surgeon$dispatch("-1412386135", new Object[]{this})).longValue() : this.f52567c;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-767679173") ? ((Long) iSurgeon.surgeon$dispatch("-767679173", new Object[]{this})).longValue() : this.f52572h;
    }

    public final long k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-26127020") ? ((Long) iSurgeon.surgeon$dispatch("-26127020", new Object[]{this})).longValue() : this.f52571g;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1187710272") ? ((Boolean) iSurgeon.surgeon$dispatch("1187710272", new Object[]{this})).booleanValue() : this.f52578n;
    }

    @NotNull
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1418570913") ? (String) iSurgeon.surgeon$dispatch("-1418570913", new Object[]{this}) : this.f52573i;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "846258393") ? ((Boolean) iSurgeon.surgeon$dispatch("846258393", new Object[]{this})).booleanValue() : this.f52579o;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "654386013") ? ((Boolean) iSurgeon.surgeon$dispatch("654386013", new Object[]{this})).booleanValue() : this.f52577m;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387068041")) {
            return (String) iSurgeon.surgeon$dispatch("1387068041", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PerfTrackState(pageCreateTime=");
        sb2.append(this.f52565a);
        sb2.append(", dataReceivedTime=");
        sb2.append(this.f52566b);
        sb2.append(", parseStartTime=");
        sb2.append(this.f52567c);
        sb2.append(", parseEndTime=");
        sb2.append(this.f52568d);
        sb2.append(", appbarRenderStartTime=");
        sb2.append(this.f52569e);
        sb2.append(", appbarRenderEndTime=");
        sb2.append(this.f52570f);
        sb2.append(", renderStartTime=");
        sb2.append(this.f52571g);
        sb2.append(", renderEndTime=");
        sb2.append(this.f52572h);
        sb2.append(", serverCost=");
        sb2.append(this.f52573i);
        sb2.append(", costTrackData=");
        sb2.append(this.f52574j);
        sb2.append(", imageLoadedTime=");
        sb2.append(this.f52575k);
        sb2.append(", apmTime=");
        sb2.append(this.f52576l);
        sb2.append(", isStream=");
        sb2.append(this.f52577m);
        sb2.append(", rendered=");
        sb2.append(this.f52578n);
        sb2.append(", isAnalysisSend=");
        sb2.append(this.f52579o);
        sb2.append(", isFirstRenderFinish=");
        return androidx.recyclerview.widget.c.c(sb2, this.f52580p, ')');
    }

    public /* synthetic */ c(int i12) {
        this(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, "", "", 0L, 0L, false, false, false, false);
    }

    public c(long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, @NotNull String str, @NotNull String str2, long j22, long j23, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f52565a = j12;
        this.f52566b = j13;
        this.f52567c = j14;
        this.f52568d = j15;
        this.f52569e = j16;
        this.f52570f = j17;
        this.f52571g = j18;
        this.f52572h = j19;
        this.f52573i = str;
        this.f52574j = str2;
        this.f52575k = j22;
        this.f52576l = j23;
        this.f52577m = z12;
        this.f52578n = z13;
        this.f52579o = z14;
        this.f52580p = z15;
    }
}
