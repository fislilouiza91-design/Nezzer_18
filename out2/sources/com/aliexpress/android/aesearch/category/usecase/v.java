package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v {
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
            return InstrumentAPI.support(iSurgeon, "1648841982") ? (Map) iSurgeon.surgeon$dispatch("1648841982", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "336336438") ? (String) iSurgeon.surgeon$dispatch("336336438", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "817431375")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("817431375", new Object[]{this, obj})).booleanValue();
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
            return InstrumentAPI.support(iSurgeon, "-33852154") ? ((Integer) iSurgeon.surgeon$dispatch("-33852154", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "682245054")) {
                return (String) iSurgeon.surgeon$dispatch("682245054", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("TrackParam(event=");
            sb.append(this.a);
            sb.append(", args=");
            return android.taobao.windvane.extra.uc.m.b(sb, this.b, ')');
        }
    }

    public final Map<String, String> a(hx.d dVar, int i, String str, JSONObject jSONObject, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607581480")) {
            return (Map) iSurgeon.surgeon$dispatch("-607581480", new Object[]{this, dVar, Integer.valueOf(i), str, jSONObject, Boolean.valueOf(z)});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("spm-cnt", "a1z65.categorymp.filter." + i);
        linkedHashMap.put("spmC", "filter");
        linkedHashMap.put("spmD", String.valueOf(i));
        if (dVar.n().length() > 0) {
            linkedHashMap.put("filter_type", dVar.n());
        }
        if (dVar.f().length() > 0) {
            linkedHashMap.put("filter_value", dVar.f());
        }
        linkedHashMap.put("position", String.valueOf(i));
        if (str.length() > 0) {
            linkedHashMap.put("category_id", str);
        }
        Object objClone = jSONObject != null ? jSONObject.clone() : null;
        JSONObject jSONObject2 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("isCache", Boolean.valueOf(z));
        linkedHashMap.put("utLogMap", jSONObject2.toString());
        return linkedHashMap;
    }

    @NotNull
    public final a b(@NotNull hx.d dVar, int i, @NotNull String str, @Nullable JSONObject jSONObject, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1305530303")) {
            return (a) iSurgeon.surgeon$dispatch("1305530303", new Object[]{this, dVar, Integer.valueOf(i), str, jSONObject, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(dVar, "item");
        kotlin.jvm.internal.i.f(str, "categoryId");
        return new a("category_filter_clk", a(dVar, i, str, jSONObject, z));
    }

    @NotNull
    public final a c(@NotNull hx.d dVar, int i, @NotNull String str, @Nullable JSONObject jSONObject, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819722661")) {
            return (a) iSurgeon.surgeon$dispatch("-819722661", new Object[]{this, dVar, Integer.valueOf(i), str, jSONObject, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(str, "categoryId");
        return new a("category_filter_expo", a(dVar, i, str, jSONObject, z));
    }
}
