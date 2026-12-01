package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final Map<String, String> b;

        public a(@NotNull String str, @NotNull Map<String, String> map) {
            kotlin.jvm.internal.i.f(map, "args");
            this.a = str;
            this.b = map;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-3262291") ? (Map) iSurgeon.surgeon$dispatch("-3262291", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "118196837") ? (String) iSurgeon.surgeon$dispatch("118196837", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-990720704")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-990720704", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "423706871") ? ((Integer) iSurgeon.surgeon$dispatch("423706871", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "464105453")) {
                return (String) iSurgeon.surgeon$dispatch("464105453", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("TrackParam(event=");
            sb.append(this.a);
            sb.append(", args=");
            return android.taobao.windvane.extra.uc.m.b(sb, this.b, ')');
        }
    }

    @NotNull
    public final a a(@NotNull hx.f fVar, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-366644614")) {
            return (a) iSurgeon.surgeon$dispatch("-366644614", new Object[]{this, fVar, Integer.valueOf(i), Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(fVar, "model");
        return new a("lv2Tab_Clk", g(fVar, i, Boolean.valueOf(z)));
    }

    @NotNull
    public final a b(@NotNull hx.f fVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598225004")) {
            return (a) iSurgeon.surgeon$dispatch("1598225004", new Object[]{this, fVar, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(fVar, "model");
        return new a("Page_Category_MainPage_lv2Tab_Expo", g(fVar, i, null));
    }

    @NotNull
    public final a c(@NotNull hx.g gVar, int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1040004267")) {
            return (a) iSurgeon.surgeon$dispatch("-1040004267", new Object[]{this, gVar, Integer.valueOf(i), str});
        }
        kotlin.jvm.internal.i.f(gVar, "item");
        kotlin.jvm.internal.i.f(str, "tabId");
        return new a("lv3recom_Clk", h(gVar, i, str));
    }

    @NotNull
    public final a d(@NotNull hx.g gVar, int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682933357")) {
            return (a) iSurgeon.surgeon$dispatch("1682933357", new Object[]{this, gVar, Integer.valueOf(i), str});
        }
        kotlin.jvm.internal.i.f(gVar, "item");
        kotlin.jvm.internal.i.f(str, "tabId");
        return new a("Page_Category_MainPage_lv3recom_Expo", h(gVar, i, str));
    }

    @NotNull
    public final a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-276241039") ? (a) iSurgeon.surgeon$dispatch("-276241039", new Object[]{this, Boolean.FALSE}) : new a("ThirdCategory_ViewMore_Click", i());
    }

    @NotNull
    public final a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1777868187") ? (a) iSurgeon.surgeon$dispatch("1777868187", new Object[]{this, Boolean.FALSE}) : new a("ThirdCategory_ViewMore_Exposure", i());
    }

    public final Map<String, String> g(hx.f fVar, int i, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1606328599")) {
            return (Map) iSurgeon.surgeon$dispatch("1606328599", new Object[]{this, fVar, Integer.valueOf(i), bool});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("spm-cnt", "a1z65.categorymp.lv2tab." + i);
        linkedHashMap.put("spmC", "lv2tab");
        linkedHashMap.put("spmD", String.valueOf(i));
        linkedHashMap.put("queryfrom", "category_navigation");
        JSONObject jSONObjectI = fVar.i();
        if (jSONObjectI != null) {
        }
        if (bool != null) {
            linkedHashMap.put("isClose", String.valueOf(bool.booleanValue()));
        }
        return linkedHashMap;
    }

    public final Map<String, String> h(hx.g gVar, int i, String str) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445780683")) {
            return (Map) iSurgeon.surgeon$dispatch("1445780683", new Object[]{this, gVar, Integer.valueOf(i), str});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("spm-cnt", "a1z65.categorymp.lv3recom." + i);
        linkedHashMap.put("spmC", "lv3recom");
        linkedHashMap.put("spmD", String.valueOf(i));
        linkedHashMap.put("tabId", str);
        JSONObject jSONObjectF = gVar.f();
        if (jSONObjectF != null && (jSONObject = jSONObjectF.getJSONObject("utLogMap")) != null) {
            linkedHashMap.put("utLogMap", jSONObject.toString());
        }
        return linkedHashMap;
    }

    public final Map i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205896733")) {
            return (Map) iSurgeon.surgeon$dispatch("205896733", new Object[]{this, Boolean.FALSE});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("spm-cnt", "a1z65.categorymp.thirdcategoryviewmore.0");
        linkedHashMap.put("spmC", "thirdcategoryviewmore");
        linkedHashMap.put("spmD", "0");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isCache", Boolean.FALSE);
        kotlin.l lVar = kotlin.l.a;
        linkedHashMap.put("utLogMap", jSONObject.toString());
        return linkedHashMap;
    }
}
