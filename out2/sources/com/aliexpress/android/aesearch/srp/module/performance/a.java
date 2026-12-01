package com.aliexpress.android.aesearch.srp.module.performance;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.handler.e;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AHERootView a;

    @NotNull
    public final e b;

    @NotNull
    public final JSONObject c;

    public a(@NotNull AHERootView aHERootView, @NotNull e eVar, @NotNull JSONObject jSONObject) {
        i.f(aHERootView, "rootView");
        i.f(jSONObject, "initData");
        this.a = aHERootView;
        this.b = eVar;
        this.c = jSONObject;
    }

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1871079203") ? (JSONObject) iSurgeon.surgeon$dispatch("-1871079203", new Object[]{this}) : this.c;
    }

    @NotNull
    public final AHERootView b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1113531934") ? (AHERootView) iSurgeon.surgeon$dispatch("-1113531934", new Object[]{this}) : this.a;
    }

    @NotNull
    public final e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "167416732") ? (e) iSurgeon.surgeon$dispatch("167416732", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "166405662")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("166405662", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2129455659") ? ((Integer) iSurgeon.surgeon$dispatch("-2129455659", new Object[]{this})).intValue() : this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975284431")) {
            return (String) iSurgeon.surgeon$dispatch("1975284431", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AhePreRenderResult(rootView=");
        sb.append(this.a);
        sb.append(", userContext=");
        sb.append(this.b);
        sb.append(", initData=");
        return android.taobao.windvane.webview.c.b(sb, this.c, ')');
    }
}
