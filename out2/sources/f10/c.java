package f10;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    @NotNull
    public final String i;

    @NotNull
    public final String j;
    public final long k;
    public final long l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;

    public c() {
        this(0);
    }

    public static c a(c cVar, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, String str, String str2, long j9, long j11, boolean z, int i) {
        char c;
        char c2;
        long j12;
        long j13 = (i & 1) != 0 ? cVar.a : j;
        long j14 = (i & 2) != 0 ? cVar.b : j2;
        long j15 = (i & 4) != 0 ? cVar.c : j3;
        long j16 = (i & 8) != 0 ? cVar.d : j4;
        long j17 = (i & 16) != 0 ? cVar.e : j5;
        long j18 = (i & 32) != 0 ? cVar.f : j6;
        long j19 = (i & 64) != 0 ? cVar.g : j7;
        long j21 = (i & 128) != 0 ? cVar.h : j8;
        String str3 = (i & 256) != 0 ? cVar.i : str;
        String str4 = (i & 512) != 0 ? cVar.j : str2;
        if ((i & 1024) != 0) {
            c = 16;
            c2 = '\b';
            j12 = cVar.k;
        } else {
            c = 16;
            c2 = '\b';
            j12 = j9;
        }
        long j22 = (i & 2048) != 0 ? cVar.l : j11;
        boolean z2 = (i & 4096) != 0 ? cVar.m : z;
        boolean z3 = (i & 8192) != 0 ? cVar.n : true;
        boolean z4 = (i & 16384) != 0 ? cVar.o : true;
        boolean z5 = (i & 32768) != 0 ? cVar.p : true;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-1075322320")) {
            i.f(str3, "serverCost");
            i.f(str4, "costTrackData");
            return new c(j13, j14, j15, j16, j17, j18, j19, j21, str3, str4, j12, j22, z2, z3, z4, z5);
        }
        Long lValueOf = Long.valueOf(j13);
        Long lValueOf2 = Long.valueOf(j14);
        Long lValueOf3 = Long.valueOf(j15);
        Long lValueOf4 = Long.valueOf(j16);
        Long lValueOf5 = Long.valueOf(j17);
        Long lValueOf6 = Long.valueOf(j18);
        Long lValueOf7 = Long.valueOf(j19);
        Long lValueOf8 = Long.valueOf(j21);
        Long lValueOf9 = Long.valueOf(j12);
        Long lValueOf10 = Long.valueOf(j22);
        Boolean boolValueOf = Boolean.valueOf(z2);
        Boolean boolValueOf2 = Boolean.valueOf(z3);
        Boolean boolValueOf3 = Boolean.valueOf(z4);
        Boolean boolValueOf4 = Boolean.valueOf(z5);
        Object[] objArr = new Object[17];
        objArr[0] = cVar;
        objArr[1] = lValueOf;
        objArr[2] = lValueOf2;
        objArr[3] = lValueOf3;
        objArr[4] = lValueOf4;
        objArr[5] = lValueOf5;
        objArr[6] = lValueOf6;
        objArr[7] = lValueOf7;
        objArr[c2] = lValueOf8;
        objArr[9] = str3;
        objArr[10] = str4;
        objArr[11] = lValueOf9;
        objArr[12] = lValueOf10;
        objArr[13] = boolValueOf;
        objArr[14] = boolValueOf2;
        objArr[15] = boolValueOf3;
        objArr[c] = boolValueOf4;
        return (c) iSurgeon.surgeon$dispatch("-1075322320", objArr);
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "222638946") ? ((Long) iSurgeon.surgeon$dispatch("222638946", new Object[]{this})).longValue() : this.l;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1840942253") ? ((Long) iSurgeon.surgeon$dispatch("1840942253", new Object[]{this})).longValue() : this.f;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1401837498") ? ((Long) iSurgeon.surgeon$dispatch("-1401837498", new Object[]{this})).longValue() : this.e;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-207683153") ? (String) iSurgeon.surgeon$dispatch("-207683153", new Object[]{this}) : this.j;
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
        return this.a == cVar.a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g && this.h == cVar.h && i.a(this.i, cVar.i) && i.a(this.j, cVar.j) && this.k == cVar.k && this.l == cVar.l && this.m == cVar.m && this.n == cVar.n && this.o == cVar.o && this.p == cVar.p;
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1847265792") ? ((Long) iSurgeon.surgeon$dispatch("1847265792", new Object[]{this})).longValue() : this.k;
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "256837677") ? ((Long) iSurgeon.surgeon$dispatch("256837677", new Object[]{this})).longValue() : this.a;
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-250686512") ? ((Long) iSurgeon.surgeon$dispatch("-250686512", new Object[]{this})).longValue() : this.d;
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
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776581339")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1776581339", new Object[]{this})).intValue();
        }
        long j = this.a;
        long j2 = this.b;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.c;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.d;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.e;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.g;
        int i6 = (i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.h;
        int iA = d1.a(d1.a((i6 + ((int) (j8 ^ (j8 >>> 32)))) * 31, 31, this.i), 31, this.j);
        long j9 = this.k;
        int i7 = (iA + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j11 = this.l;
        int i8 = (i7 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        boolean z = this.m;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int i9 = (i8 + r3) * 31;
        boolean z2 = this.n;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i11 = (i9 + r4) * 31;
        boolean z3 = this.o;
        ?? r5 = z3;
        if (z3) {
            r5 = 1;
        }
        int i12 = (i11 + r5) * 31;
        boolean z4 = this.p;
        return i12 + (z4 ? 1 : z4);
    }

    public final long i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1412386135") ? ((Long) iSurgeon.surgeon$dispatch("-1412386135", new Object[]{this})).longValue() : this.c;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-767679173") ? ((Long) iSurgeon.surgeon$dispatch("-767679173", new Object[]{this})).longValue() : this.h;
    }

    public final long k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-26127020") ? ((Long) iSurgeon.surgeon$dispatch("-26127020", new Object[]{this})).longValue() : this.g;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1187710272") ? ((Boolean) iSurgeon.surgeon$dispatch("1187710272", new Object[]{this})).booleanValue() : this.n;
    }

    @NotNull
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1418570913") ? (String) iSurgeon.surgeon$dispatch("-1418570913", new Object[]{this}) : this.i;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "846258393") ? ((Boolean) iSurgeon.surgeon$dispatch("846258393", new Object[]{this})).booleanValue() : this.o;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "654386013") ? ((Boolean) iSurgeon.surgeon$dispatch("654386013", new Object[]{this})).booleanValue() : this.m;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387068041")) {
            return (String) iSurgeon.surgeon$dispatch("1387068041", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PerfTrackState(pageCreateTime=");
        sb.append(this.a);
        sb.append(", dataReceivedTime=");
        sb.append(this.b);
        sb.append(", parseStartTime=");
        sb.append(this.c);
        sb.append(", parseEndTime=");
        sb.append(this.d);
        sb.append(", appbarRenderStartTime=");
        sb.append(this.e);
        sb.append(", appbarRenderEndTime=");
        sb.append(this.f);
        sb.append(", renderStartTime=");
        sb.append(this.g);
        sb.append(", renderEndTime=");
        sb.append(this.h);
        sb.append(", serverCost=");
        sb.append(this.i);
        sb.append(", costTrackData=");
        sb.append(this.j);
        sb.append(", imageLoadedTime=");
        sb.append(this.k);
        sb.append(", apmTime=");
        sb.append(this.l);
        sb.append(", isStream=");
        sb.append(this.m);
        sb.append(", rendered=");
        sb.append(this.n);
        sb.append(", isAnalysisSend=");
        sb.append(this.o);
        sb.append(", isFirstRenderFinish=");
        return androidx.recyclerview.widget.c.c(sb, this.p, ')');
    }

    public /* synthetic */ c(int i) {
        this(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, 0L, 0L, false, false, false, false);
    }

    public c(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, @NotNull String str, @NotNull String str2, long j9, long j11, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = str;
        this.j = str2;
        this.k = j9;
        this.l = j11;
        this.m = z;
        this.n = z2;
        this.o = z3;
        this.p = z4;
    }
}
