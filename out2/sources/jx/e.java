package jx;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final int b;
    public final int c;

    @NotNull
    public final JSONObject d;

    @Nullable
    public final JSONObject e;

    public e(@NotNull String str, int i, int i2, @NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        i.f(str, "productId");
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = jSONObject;
        this.e = jSONObject2;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "977960444") ? (JSONObject) iSurgeon.surgeon$dispatch("977960444", new Object[]{this}) : this.e;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "864788254") ? ((Integer) iSurgeon.surgeon$dispatch("864788254", new Object[]{this})).intValue() : this.c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1600364968") ? ((Integer) iSurgeon.surgeon$dispatch("1600364968", new Object[]{this})).intValue() : this.b;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1227875586") ? (String) iSurgeon.surgeon$dispatch("-1227875586", new Object[]{this}) : this.a;
    }

    @NotNull
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2085713978") ? (JSONObject) iSurgeon.surgeon$dispatch("2085713978", new Object[]{this}) : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492320553")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1492320553", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.a, eVar.a) && this.b == eVar.b && this.c == eVar.c && i.a(this.d, eVar.d) && i.a(this.e, eVar.e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444104562")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-444104562", new Object[]{this})).intValue();
        }
        int iHashCode = (this.d.hashCode() + (((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31)) * 31;
        JSONObject jSONObject = this.e;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2094379318")) {
            return (String) iSurgeon.surgeon$dispatch("2094379318", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AddCartOverlayTriggerData(productId=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", dataPosition=");
        sb.append(this.c);
        sb.append(", rawData=");
        sb.append(this.d);
        sb.append(", cardStatus=");
        return android.taobao.windvane.webview.c.b(sb, this.e, ')');
    }
}
