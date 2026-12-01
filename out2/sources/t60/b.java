package t60;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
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

    @Nullable
    public final JSONObject h;

    @NotNull
    public final String i;
    public final int j;

    public b(@Nullable String str, long j, @Nullable String str2, int i, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @NotNull String str5, int i2) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = jSONObject;
        this.h = jSONObject2;
        this.i = str5;
        this.j = i2;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1655648410") ? ((Integer) iSurgeon.surgeon$dispatch("1655648410", new Object[]{this})).intValue() : this.j;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1371969833") ? (String) iSurgeon.surgeon$dispatch("1371969833", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-404969603") ? (String) iSurgeon.surgeon$dispatch("-404969603", new Object[]{this}) : this.e;
    }

    @Nullable
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1328405741") ? (JSONObject) iSurgeon.surgeon$dispatch("1328405741", new Object[]{this}) : this.h;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1135194057") ? (String) iSurgeon.surgeon$dispatch("-1135194057", new Object[]{this}) : this.f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1524951109")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1524951109", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.a, bVar.a) && this.b == bVar.b && i.a(this.c, bVar.c) && this.d == bVar.d && i.a(this.e, bVar.e) && i.a(this.f, bVar.f) && i.a(this.g, bVar.g) && i.a(this.h, bVar.h) && i.a(this.i, bVar.i) && this.j == bVar.j;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-162872712") ? ((Integer) iSurgeon.surgeon$dispatch("-162872712", new Object[]{this})).intValue() : this.d;
    }

    @Nullable
    public final JSONObject g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2032713454") ? (JSONObject) iSurgeon.surgeon$dispatch("2032713454", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-891162470") ? (String) iSurgeon.surgeon$dispatch("-891162470", new Object[]{this}) : this.a;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519315086")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-519315086", new Object[]{this})).intValue();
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
        int iHashCode5 = (iHashCode4 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.h;
        return d1.a((iHashCode5 + (jSONObject2 != null ? jSONObject2.hashCode() : 0)) * 31, 31, this.i) + this.j;
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1712705923") ? (String) iSurgeon.surgeon$dispatch("1712705923", new Object[]{this}) : this.c;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1116210297") ? ((Long) iSurgeon.surgeon$dispatch("-1116210297", new Object[]{this})).longValue() : this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082832082")) {
            return (String) iSurgeon.surgeon$dispatch("1082832082", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AsyncCartInput(productId=");
        sb.append(this.a);
        sb.append(", selectedSkuId=");
        sb.append(this.b);
        sb.append(", selectedSkuAttr=");
        sb.append(this.c);
        sb.append(", newQuantity=");
        sb.append(this.d);
        sb.append(", fulfillmentService=");
        sb.append(this.e);
        sb.append(", matchVehicleData=");
        sb.append(this.f);
        sb.append(", pdpCartParams=");
        sb.append(this.g);
        sb.append(", globalData=");
        sb.append(this.h);
        sb.append(", buyerCountry=");
        sb.append(this.i);
        sb.append(", addChoiceCartEventId=");
        return android.taobao.windvane.webview.c.a(sb, this.j, ')');
    }
}
