package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 {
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
            return InstrumentAPI.support(iSurgeon, "-1795350041") ? (Map) iSurgeon.surgeon$dispatch("-1795350041", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "735004319") ? (String) iSurgeon.surgeon$dispatch("735004319", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1661575622")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1661575622", new Object[]{this, obj})).booleanValue();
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
            return InstrumentAPI.support(iSurgeon, "-1414667907") ? ((Integer) iSurgeon.surgeon$dispatch("-1414667907", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1080912935")) {
                return (String) iSurgeon.surgeon$dispatch("1080912935", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("TrackParam(event=");
            sb.append(this.a);
            sb.append(", args=");
            return android.taobao.windvane.extra.uc.m.b(sb, this.b, ')');
        }
    }

    public final Map<String, String> a(int i, hx.m mVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "766741592")) {
            return (Map) iSurgeon.surgeon$dispatch("766741592", new Object[]{this, Integer.valueOf(i), mVar, str});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("spm-cnt", "a1z65.category.lv1tab." + i);
        if (str != null) {
        }
        JSONObject jSONObjectF = mVar.f();
        if (jSONObjectF != null) {
            linkedHashMap.put("utLogMap", jSONObjectF.toString());
        }
        return linkedHashMap;
    }

    @NotNull
    public final a b(@NotNull hx.m mVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1684362010") ? (a) iSurgeon.surgeon$dispatch("1684362010", new Object[]{this, mVar, Integer.valueOf(i)}) : new a("lv1Tab_Clk", a(i, mVar, mVar.e()));
    }

    @NotNull
    public final List<a> c(@NotNull List<hx.m> list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247978257")) {
            return (List) iSurgeon.surgeon$dispatch("-1247978257", new Object[]{this, list});
        }
        kotlin.jvm.internal.i.f(list, "items");
        List<hx.m> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            arrayList.add(new a("lv1Tab_Expo", a(i, (hx.m) obj, null)));
            i = i2;
        }
        return arrayList;
    }
}
