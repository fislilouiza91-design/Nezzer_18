package com.aliexpress.android.aesearch.recommend.page;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @Nullable
    public final JSONObject b;
    public final boolean c;

    @Nullable
    public final String d;

    public c(int i, @Nullable JSONObject jSONObject, @Nullable String str, boolean z) {
        this.a = i;
        this.b = jSONObject;
        this.c = z;
        this.d = str;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2062109411") ? (JSONObject) iSurgeon.surgeon$dispatch("-2062109411", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1155154373") ? (String) iSurgeon.surgeon$dispatch("1155154373", new Object[]{this}) : this.d;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "763504401") ? ((Integer) iSurgeon.surgeon$dispatch("763504401", new Object[]{this})).intValue() : this.a;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "295680048") ? ((Boolean) iSurgeon.surgeon$dispatch("295680048", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "392580110")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("392580110", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && i.a(this.b, cVar.b) && this.c == cVar.c && i.a(this.d, cVar.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "133700549")) {
            return ((Integer) iSurgeon.surgeon$dispatch("133700549", new Object[]{this})).intValue();
        }
        int i = this.a * 31;
        JSONObject jSONObject = this.b;
        int iHashCode = (i + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        boolean z = this.c;
        int i2 = (iHashCode + (z ? 1 : z)) * 31;
        String str = this.d;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "396757727")) {
            return (String) iSurgeon.surgeon$dispatch("396757727", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("WaterfallDataEvent(position=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", isRefresh=");
        sb.append(this.c);
        sb.append(", error=");
        return z0.b(sb, this.d, ')');
    }
}
