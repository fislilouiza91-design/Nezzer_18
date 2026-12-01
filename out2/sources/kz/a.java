package kz;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final long b;

    @NotNull
    public final String c;
    public final int d;
    public final float e;

    @NotNull
    public final String f;
    public final int g;

    @Nullable
    public final String h;

    public a() {
        this(0);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "212484199") ? ((Integer) iSurgeon.surgeon$dispatch("212484199", new Object[]{this})).intValue() : this.d;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-973209412") ? (String) iSurgeon.surgeon$dispatch("-973209412", new Object[]{this}) : this.h;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1361405942") ? (String) iSurgeon.surgeon$dispatch("1361405942", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1968821914") ? (String) iSurgeon.surgeon$dispatch("1968821914", new Object[]{this}) : this.c;
    }

    public final long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2112468657") ? ((Long) iSurgeon.surgeon$dispatch("2112468657", new Object[]{this})).longValue() : this.b;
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
        return i.a(this.a, aVar.a) && this.b == aVar.b && i.a(this.c, aVar.c) && this.d == aVar.d && Float.valueOf(this.e).equals(Float.valueOf(aVar.e)) && i.a(this.f, aVar.f) && this.g == aVar.g && i.a(this.h, aVar.h);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "433090019") ? (String) iSurgeon.surgeon$dispatch("433090019", new Object[]{this}) : this.f;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-858515843")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-858515843", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int iA = (d1.a((Float.floatToIntBits(this.e) + ((d1.a((iHashCode + ((int) (j ^ (j >>> 32)))) * 31, 31, this.c) + this.d) * 31)) * 31, 31, this.f) + this.g) * 31;
        String str = this.h;
        return iA + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64476967")) {
            return (String) iSurgeon.surgeon$dispatch("64476967", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("KrComplianceConfig(templateName=");
        sb.append(this.a);
        sb.append(", templateVersion=");
        sb.append(this.b);
        sb.append(", templateUrl=");
        sb.append(this.c);
        sb.append(", appearAfterRequestCount=");
        sb.append(this.d);
        sb.append(", cardHeightRatio=");
        sb.append(this.e);
        sb.append(", viewMoreTitle=");
        sb.append(this.f);
        sb.append(", marginBottom=");
        sb.append(this.g);
        sb.append(", fieldsRawJson=");
        return z0.b(sb, this.h, ')');
    }

    public /* synthetic */ a(int i) {
        this(InitSecurityBridge.BLANK_STRING, 10000L, InitSecurityBridge.BLANK_STRING, 13, 1.41f, InitSecurityBridge.BLANK_STRING, 0, null);
    }

    public a(@NotNull String str, long j, @NotNull String str2, int i, float f, @NotNull String str3, int i2, @Nullable String str4) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = i;
        this.e = f;
        this.f = str3;
        this.g = i2;
        this.h = str4;
    }
}
