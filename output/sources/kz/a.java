package kz;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f60384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f60385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f60386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f60387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f60388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f60389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f60390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f60391h;

    public a() {
        this(0);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "212484199") ? ((Integer) iSurgeon.surgeon$dispatch("212484199", new Object[]{this})).intValue() : this.f60387d;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-973209412") ? (String) iSurgeon.surgeon$dispatch("-973209412", new Object[]{this}) : this.f60391h;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1361405942") ? (String) iSurgeon.surgeon$dispatch("1361405942", new Object[]{this}) : this.f60384a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1968821914") ? (String) iSurgeon.surgeon$dispatch("1968821914", new Object[]{this}) : this.f60386c;
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2112468657") ? ((Long) iSurgeon.surgeon$dispatch("2112468657", new Object[]{this})).longValue() : this.f60385b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1557801274")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1557801274", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f60384a, aVar.f60384a) && this.f60385b == aVar.f60385b && i.a(this.f60386c, aVar.f60386c) && this.f60387d == aVar.f60387d && Float.valueOf(this.f60388e).equals(Float.valueOf(aVar.f60388e)) && i.a(this.f60389f, aVar.f60389f) && this.f60390g == aVar.f60390g && i.a(this.f60391h, aVar.f60391h);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "433090019") ? (String) iSurgeon.surgeon$dispatch("433090019", new Object[]{this}) : this.f60389f;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-858515843")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-858515843", new Object[]{this})).intValue();
        }
        int iHashCode = this.f60384a.hashCode() * 31;
        long j12 = this.f60385b;
        int iA = (d1.a((Float.floatToIntBits(this.f60388e) + ((d1.a((iHashCode + ((int) (j12 ^ (j12 >>> 32)))) * 31, 31, this.f60386c) + this.f60387d) * 31)) * 31, 31, this.f60389f) + this.f60390g) * 31;
        String str = this.f60391h;
        return iA + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64476967")) {
            return (String) iSurgeon.surgeon$dispatch("64476967", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("KrComplianceConfig(templateName=");
        sb2.append(this.f60384a);
        sb2.append(", templateVersion=");
        sb2.append(this.f60385b);
        sb2.append(", templateUrl=");
        sb2.append(this.f60386c);
        sb2.append(", appearAfterRequestCount=");
        sb2.append(this.f60387d);
        sb2.append(", cardHeightRatio=");
        sb2.append(this.f60388e);
        sb2.append(", viewMoreTitle=");
        sb2.append(this.f60389f);
        sb2.append(", marginBottom=");
        sb2.append(this.f60390g);
        sb2.append(", fieldsRawJson=");
        return z0.b(sb2, this.f60391h, ')');
    }

    public /* synthetic */ a(int i12) {
        this("", 10000L, "", 13, 1.41f, "", 0, null);
    }

    public a(@NotNull String str, long j12, @NotNull String str2, int i12, float f12, @NotNull String str3, int i13, @Nullable String str4) {
        this.f60384a = str;
        this.f60385b = j12;
        this.f60386c = str2;
        this.f60387d = i12;
        this.f60388e = f12;
        this.f60389f = str3;
        this.f60390g = i13;
        this.f60391h = str4;
    }
}
