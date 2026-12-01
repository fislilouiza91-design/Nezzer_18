package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public final JSONObject b;

    public j(@NotNull String str, @Nullable JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
    }

    @Nullable
    public final Object a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2089313998") ? iSurgeon.surgeon$dispatch("2089313998", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1752388297") ? (String) iSurgeon.surgeon$dispatch("-1752388297", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-262094841")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-262094841", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof j) {
                j jVar = (j) obj;
                if (this.a.equals(jVar.a) && kotlin.jvm.internal.i.a(this.b, jVar.b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1633919422")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1633919422", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        JSONObject jSONObject = this.b;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1576670726")) {
            return (String) iSurgeon.surgeon$dispatch("1576670726", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("LocalRefreshUpdate(path=");
        sb.append(this.a);
        sb.append(", data=");
        return android.taobao.windvane.webview.c.b(sb, this.b, ')');
    }
}
