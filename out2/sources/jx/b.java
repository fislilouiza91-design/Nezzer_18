package jx;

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

    @NotNull
    public final JSONObject a;

    @NotNull
    public final d b;

    @NotNull
    public final String c;
    public final int d;
    public final long e;

    @Nullable
    public final JSONObject f;

    public b(@NotNull JSONObject jSONObject, @NotNull d dVar, @NotNull String str, int i, long j, @Nullable JSONObject jSONObject2) {
        i.f(str, "productId");
        this.a = jSONObject;
        this.b = dVar;
        this.c = str;
        this.d = i;
        this.e = j;
        this.f = jSONObject2;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1048163483") ? (JSONObject) iSurgeon.surgeon$dispatch("1048163483", new Object[]{this}) : this.f;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1402284065") ? ((Integer) iSurgeon.surgeon$dispatch("1402284065", new Object[]{this})).intValue() : this.d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1353084829") ? (String) iSurgeon.surgeon$dispatch("1353084829", new Object[]{this}) : this.c;
    }

    @NotNull
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "872858792") ? (JSONObject) iSurgeon.surgeon$dispatch("872858792", new Object[]{this}) : this.a;
    }

    @NotNull
    public final d e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1109183661") ? (d) iSurgeon.surgeon$dispatch("-1109183661", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494351144")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1494351144", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && i.a(this.c, bVar.c) && this.d == bVar.d && this.e == bVar.e && i.a(this.f, bVar.f);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137354383")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1137354383", new Object[]{this})).intValue();
        }
        int iA = (d1.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c) + this.d) * 31;
        long j = this.e;
        int i = (iA + ((int) (j ^ (j >>> 32)))) * 31;
        JSONObject jSONObject = this.f;
        return i + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031430997")) {
            return (String) iSurgeon.surgeon$dispatch("2031430997", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AddCartOverlayPendingData(rawResult=");
        sb.append(this.a);
        sb.append(", template=");
        sb.append(this.b);
        sb.append(", productId=");
        sb.append(this.c);
        sb.append(", itemIndex=");
        sb.append(this.d);
        sb.append(", timestamp=");
        sb.append(this.e);
        sb.append(", cardStatus=");
        return android.taobao.windvane.webview.c.b(sb, this.f, ')');
    }
}
