package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONObject f22251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final RenderDataType f22252b;

    public k(@NotNull JSONObject jSONObject, @NotNull RenderDataType renderDataType) {
        this.f22251a = jSONObject;
        this.f22252b = renderDataType;
    }

    @NotNull
    public final RenderDataType a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-695564884") ? (RenderDataType) iSurgeon.surgeon$dispatch("-695564884", new Object[]{this}) : this.f22252b;
    }

    @NotNull
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-742605309") ? (JSONObject) iSurgeon.surgeon$dispatch("-742605309", new Object[]{this}) : this.f22251a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1369612845")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1369612845", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.i.a(this.f22251a, kVar.f22251a) && this.f22252b == kVar.f22252b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-385183772") ? ((Integer) iSurgeon.surgeon$dispatch("-385183772", new Object[]{this})).intValue() : this.f22252b.hashCode() + (this.f22251a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620001440")) {
            return (String) iSurgeon.surgeon$dispatch("620001440", new Object[]{this});
        }
        return "RenderableChunk(resultJson=" + this.f22251a + ", renderDataType=" + this.f22252b + ')';
    }
}
