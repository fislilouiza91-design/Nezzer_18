package t60;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;
    public final long b;

    @Nullable
    public final String c;
    public final int d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;

    @Nullable
    public final JSONObject g;

    @NotNull
    public final String h;

    @Nullable
    public final String i;

    public e(@Nullable String str, long j, @Nullable String str2, int i, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject, @NotNull String str5, @Nullable String str6) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = jSONObject;
        this.h = str5;
        this.i = str6;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1991608949") ? (String) iSurgeon.surgeon$dispatch("1991608949", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1403012999") ? (String) iSurgeon.surgeon$dispatch("-1403012999", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1804832823") ? (String) iSurgeon.surgeon$dispatch("-1804832823", new Object[]{this}) : this.e;
    }

    @Nullable
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-173643999") ? (JSONObject) iSurgeon.surgeon$dispatch("-173643999", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "43236227") ? (String) iSurgeon.surgeon$dispatch("43236227", new Object[]{this}) : this.f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375333113")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1375333113", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.a, eVar.a) && this.b == eVar.b && i.a(this.c, eVar.c) && this.d == eVar.d && i.a(this.e, eVar.e) && i.a(this.f, eVar.f) && i.a(this.g, eVar.g) && i.a(this.h, eVar.h) && i.a(this.i, eVar.i);
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-171314") ? (String) iSurgeon.surgeon$dispatch("-171314", new Object[]{this}) : this.a;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "904994518") ? ((Integer) iSurgeon.surgeon$dispatch("904994518", new Object[]{this})).intValue() : this.d;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1612172471") ? (String) iSurgeon.surgeon$dispatch("1612172471", new Object[]{this}) : this.c;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985148606")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1985148606", new Object[]{this})).intValue();
        }
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.c;
        int iHashCode2 = (((i + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        JSONObject jSONObject = this.g;
        int iA = d1.a((iHashCode4 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31, 31, this.h);
        String str5 = this.i;
        return iA + (str5 != null ? str5.hashCode() : 0);
    }

    public final long i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1121254189") ? ((Long) iSurgeon.surgeon$dispatch("-1121254189", new Object[]{this})).longValue() : this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1426022662")) {
            return (String) iSurgeon.surgeon$dispatch("1426022662", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("QueryCartInput(productId=");
        sb.append(this.a);
        sb.append(", selectedSkuId=");
        sb.append(this.b);
        sb.append(", selectedSkuAttr=");
        sb.append(this.c);
        sb.append(", quantity=");
        sb.append(this.d);
        sb.append(", fulfillmentService=");
        sb.append(this.e);
        sb.append(", matchVehicleData=");
        sb.append(this.f);
        sb.append(", globalData=");
        sb.append(this.g);
        sb.append(", buyerCountry=");
        sb.append(this.h);
        sb.append(", eventId=");
        return z0.b(sb, this.i, ')');
    }
}
