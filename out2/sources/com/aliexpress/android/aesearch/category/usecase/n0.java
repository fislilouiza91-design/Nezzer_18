package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a;

    @Nullable
    public final JSONObject b;
    public final int c;

    public n0(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, int i) {
        this.a = jSONObject;
        this.b = jSONObject2;
        this.c = i;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1215304158") ? (JSONObject) iSurgeon.surgeon$dispatch("1215304158", new Object[]{this}) : this.a;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1004642650") ? (JSONObject) iSurgeon.surgeon$dispatch("1004642650", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1779636299")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1779636299", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof n0) {
                n0 n0Var = (n0) obj;
                if (this.a.equals(n0Var.a) && kotlin.jvm.internal.i.a(this.b, n0Var.b) && this.c == n0Var.c) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061748222")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1061748222", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        JSONObject jSONObject = this.b;
        return ((iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31) + this.c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "445826626")) {
            return (String) iSurgeon.surgeon$dispatch("445826626", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryPreloadEntry(configData=");
        sb.append(this.a);
        sb.append(", recommendData=");
        sb.append(this.b);
        sb.append(", cacheStatus=");
        return android.taobao.windvane.webview.c.a(sb, this.c, ')');
    }
}
