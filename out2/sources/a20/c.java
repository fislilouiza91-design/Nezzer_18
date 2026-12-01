package a20;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap<String, wx.a> a;

    @NotNull
    public final List<wx.a> b;

    @NotNull
    public final List<wx.a> c;

    @NotNull
    public final LinkedHashMap<String, wx.b> d;

    @Nullable
    public final fy.a e;

    @Nullable
    public final JSONObject f;

    @Nullable
    public final b g;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull LinkedHashMap<String, wx.a> linkedHashMap, @NotNull List<? extends wx.a> list, @NotNull List<? extends wx.a> list2, @NotNull LinkedHashMap<String, wx.b> linkedHashMap2, @Nullable fy.a aVar, @Nullable JSONObject jSONObject, @Nullable b bVar) {
        i.f(linkedHashMap, "floorModels");
        i.f(list, "cells");
        i.f(list2, "listHeaderCells");
        i.f(linkedHashMap2, "extraFloorModels");
        this.a = linkedHashMap;
        this.b = list;
        this.c = list2;
        this.d = linkedHashMap2;
        this.e = aVar;
        this.f = jSONObject;
        this.g = bVar;
    }

    @NotNull
    public final List<wx.a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1337655034") ? (List) iSurgeon.surgeon$dispatch("1337655034", new Object[]{this}) : this.b;
    }

    @Nullable
    public final b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-576857494") ? (b) iSurgeon.surgeon$dispatch("-576857494", new Object[]{this}) : this.g;
    }

    @NotNull
    public final LinkedHashMap<String, wx.b> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1630716510") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("-1630716510", new Object[]{this}) : this.d;
    }

    @NotNull
    public final LinkedHashMap<String, wx.a> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "348169892") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("348169892", new Object[]{this}) : this.a;
    }

    @NotNull
    public final List<wx.a> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-384952081") ? (List) iSurgeon.surgeon$dispatch("-384952081", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073359511")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2073359511", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c) && i.a(this.d, cVar.d) && i.a(this.e, cVar.e) && i.a(this.f, cVar.f) && i.a(this.g, cVar.g);
    }

    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "92789020") ? (JSONObject) iSurgeon.surgeon$dispatch("92789020", new Object[]{this}) : this.f;
    }

    @Nullable
    public final fy.a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-802104161") ? (fy.a) iSurgeon.surgeon$dispatch("-802104161", new Object[]{this}) : this.e;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816006643")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1816006643", new Object[]{this})).booleanValue();
        }
        return this.g == null;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890965728")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-890965728", new Object[]{this})).intValue();
        }
        int iHashCode = (this.d.hashCode() + android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31;
        fy.a aVar = this.e;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        JSONObject jSONObject = this.f;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        b bVar = this.g;
        return iHashCode3 + (bVar != null ? bVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262040804")) {
            return (String) iSurgeon.surgeon$dispatch("1262040804", new Object[]{this});
        }
        return "XSearchParseResult(floorModels=" + this.a + ", cells=" + this.b + ", listHeaderCells=" + this.c + ", extraFloorModels=" + this.d + ", pageData=" + this.e + ", originData=" + this.f + ", error=" + this.g + ')';
    }

    public c(LinkedHashMap linkedHashMap, EmptyList emptyList, LinkedHashMap linkedHashMap2, fy.a aVar, JSONObject jSONObject, b bVar) {
        this(linkedHashMap, emptyList, EmptyList.INSTANCE, linkedHashMap2, aVar, jSONObject, bVar);
    }
}
