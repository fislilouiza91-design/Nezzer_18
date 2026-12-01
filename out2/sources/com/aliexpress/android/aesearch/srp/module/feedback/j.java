package com.aliexpress.android.aesearch.srp.module.feedback;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/feedback/j;", "Lj00/b;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class j extends j00.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "userFeedBack";

    @Nullable
    public x00.a d;

    @Nullable
    public z00.a e;

    @Nullable
    public y00.b f;
    public boolean g;

    @Nullable
    public String h;

    @Override // j00.b
    public final void O0(@NotNull JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993238355")) {
            iSurgeon.surgeon$dispatch("-1993238355", new Object[]{this, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "rawData");
        try {
            obj = Result.constructor-impl(Y0(jSONObject));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        this.f = (y00.b) obj;
    }

    public final void P0(@NotNull x00.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339143643")) {
            iSurgeon.surgeon$dispatch("-1339143643", new Object[]{this, aVar});
        } else {
            this.d = aVar;
            this.e = new z00.a();
        }
    }

    @Nullable
    public final String S0(int i, @NotNull String str, boolean z) {
        y00.b bVar;
        String strB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1402744944")) {
            return (String) iSurgeon.surgeon$dispatch("-1402744944", new Object[]{this, str, Integer.valueOf(i), Boolean.valueOf(z)});
        }
        z00.a aVar = this.e;
        if (aVar == null || (bVar = this.f) == null || (strB = bVar.b()) == null) {
            return null;
        }
        return aVar.a(strB, i, str, z);
    }

    @NotNull
    public final Map<String, String> T0(@NotNull Map<String, String> map) {
        Map<String, String> mapE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372553172")) {
            return (Map) iSurgeon.surgeon$dispatch("1372553172", new Object[]{this, map});
        }
        z00.a aVar = this.e;
        if (aVar == null) {
            return map;
        }
        y00.b bVar = this.f;
        if (bVar == null || (mapE = bVar.d()) == null) {
            mapE = i0.e();
        }
        return aVar.b(mapE, map);
    }

    @Nullable
    public final y00.b U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2068661862") ? (y00.b) iSurgeon.surgeon$dispatch("2068661862", new Object[]{this}) : this.f;
    }

    @Nullable
    public final String V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1545451730") ? (String) iSurgeon.surgeon$dispatch("1545451730", new Object[]{this}) : this.h;
    }

    public final boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "152813471") ? ((Boolean) iSurgeon.surgeon$dispatch("152813471", new Object[]{this})).booleanValue() : this.g;
    }

    public final boolean X0() {
        x00.a aVar;
        y00.b bVar;
        y00.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713396474")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1713396474", new Object[]{this})).booleanValue();
        }
        z00.a aVar2 = this.e;
        if (aVar2 == null || (aVar = this.d) == null || (bVar = this.f) == null || (aVarA = bVar.a()) == null) {
            return false;
        }
        return aVar2.c(aVarA.d(), aVar.a());
    }

    public final y00.b Y0(JSONObject jSONObject) {
        y00.a aVar;
        Map mapE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658648971")) {
            return (y00.b) iSurgeon.surgeon$dispatch("1658648971", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("content");
        JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("toast") : null;
        if (jSONObject3 == null) {
            return null;
        }
        JSONObject jSONObject4 = jSONObject3.getJSONObject(ManifestProperty.FetchType.CONFIG);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-840165397")) {
            aVar = (y00.a) iSurgeon2.surgeon$dispatch("-840165397", new Object[]{this, jSONObject4});
        } else if (jSONObject4 == null) {
            aVar = new y00.a(0);
        } else {
            int intValue = jSONObject4.getIntValue("displayPosition");
            Integer numValueOf = Integer.valueOf(intValue);
            if (intValue <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : new y00.a(0).b();
            int intValue2 = jSONObject4.getIntValue("displayLessThan");
            Integer numValueOf2 = Integer.valueOf(intValue2);
            if (intValue2 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : new y00.a(0).a();
            boolean booleanValue = jSONObject4.getBooleanValue("displayWhenFilter");
            int intValue3 = jSONObject4.getIntValue("hideDaysAfterSelect");
            Integer numValueOf3 = Integer.valueOf(intValue3);
            if (intValue3 <= 0) {
                numValueOf3 = null;
            }
            aVar = new y00.a(iIntValue, iIntValue2, numValueOf3 != null ? numValueOf3.intValue() : new y00.a(0).d(), booleanValue);
        }
        JSONObject jSONObject5 = jSONObject3.getJSONObject("trace");
        JSONObject jSONObject6 = jSONObject5 != null ? jSONObject5.getJSONObject("utLogMap") : null;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-974367474")) {
            mapE = (Map) iSurgeon3.surgeon$dispatch("-974367474", new Object[]{this, jSONObject6});
        } else if (jSONObject6 == null) {
            mapE = i0.e();
        } else {
            Set<Map.Entry> setEntrySet = jSONObject6.entrySet();
            kotlin.jvm.internal.i.e(setEntrySet, "json.entries");
            int iA = h0.a(s.m(setEntrySet));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Map.Entry entry : setEntrySet) {
                Pair pair = new Pair(entry.getKey(), entry.getValue().toString());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            mapE = linkedHashMap;
        }
        return new y00.b(jSONObject3.getString("title"), jSONObject3.getString("link"), aVar, mapE);
    }

    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447993431")) {
            iSurgeon.surgeon$dispatch("-447993431", new Object[]{this});
            return;
        }
        x00.a aVar = this.d;
        if (aVar != null) {
            aVar.b(System.currentTimeMillis());
        }
    }

    public final void a1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022495169")) {
            iSurgeon.surgeon$dispatch("1022495169", new Object[]{this, Boolean.valueOf(z)});
        }
    }

    public final void b1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1300841500")) {
            iSurgeon.surgeon$dispatch("-1300841500", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316460379")) {
            iSurgeon.surgeon$dispatch("-1316460379", new Object[]{this, Boolean.TRUE});
        } else {
            this.g = true;
        }
    }

    public final boolean d1(int i) {
        y00.b bVar;
        y00.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1013652438")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1013652438", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        z00.a aVar = this.e;
        if (aVar == null || (bVar = this.f) == null || (aVarA = bVar.a()) == null) {
            return false;
        }
        return aVar.d(i, aVarA.a());
    }

    public final boolean e1(int i) {
        y00.b bVar;
        y00.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821317015")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("821317015", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        z00.a aVar = this.e;
        if (aVar == null || (bVar = this.f) == null || (aVarA = bVar.a()) == null) {
            return false;
        }
        return aVar.e(i, aVarA.b());
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2067060369") ? (String) iSurgeon.surgeon$dispatch("-2067060369", new Object[]{this}) : this.c;
    }
}
