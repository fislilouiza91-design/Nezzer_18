package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/aifilter/e;", "Lwx/a;", "Lcom/aliexpress/android/aesearch/srp/module/base/BaseFloorViewModel;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public vz.a f;

    @Nullable
    public String g;

    @Nullable
    public String h;

    @NotNull
    public final String e = "deepInsight";
    public boolean i = true;

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        vz.a aVar;
        ArrayList arrayList;
        Map mapE;
        Map mapE2;
        Map mapE3;
        Map mapE4;
        JSONObject jSONObject2;
        Iterator it;
        Map mapE5;
        Set setEntrySet;
        String string;
        JSONObject jSONObject3;
        String string2;
        String string3;
        String string4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271945862")) {
            iSurgeon.surgeon$dispatch("1271945862", new Object[]{this, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "json");
        if (this.f != null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "119770572")) {
            aVar = (vz.a) iSurgeon2.surgeon$dispatch("119770572", new Object[]{this, jSONObject});
        } else {
            try {
                String string5 = jSONObject.getString("aiScene");
                String str = string5 == null ? InitSecurityBridge.BLANK_STRING : string5;
                String string6 = jSONObject.getString("iconUrl");
                String str2 = string6 == null ? InitSecurityBridge.BLANK_STRING : string6;
                String string7 = jSONObject.getString("horizontalWordsText");
                String str3 = string7 == null ? InitSecurityBridge.BLANK_STRING : string7;
                JSONArray jSONArray = jSONObject.getJSONArray("sortedTerms");
                if (jSONArray != null) {
                    arrayList = new ArrayList();
                    for (Object obj : jSONArray) {
                        if (obj instanceof String) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = EmptyList.INSTANCE;
                }
                ArrayList arrayList2 = arrayList;
                JSONObject jSONObject4 = jSONObject.getJSONObject("researchTerms");
                if (jSONObject4 != null) {
                    Set<Map.Entry> setEntrySet2 = jSONObject4.entrySet();
                    kotlin.jvm.internal.i.e(setEntrySet2, "obj.entries");
                    int iA = h0.a(s.m(setEntrySet2));
                    if (iA < 16) {
                        iA = 16;
                    }
                    mapE = new LinkedHashMap(iA);
                    for (Map.Entry entry : setEntrySet2) {
                        kotlin.jvm.internal.i.e(entry, "(k, v)");
                        String str4 = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (value == null || (string4 = value.toString()) == null) {
                            string4 = InitSecurityBridge.BLANK_STRING;
                        }
                        Pair pair = new Pair(str4, string4);
                        mapE.put(pair.getFirst(), pair.getSecond());
                    }
                } else {
                    mapE = i0.e();
                }
                JSONObject jSONObject5 = jSONObject.getJSONObject("querySearchMap");
                if (jSONObject5 != null) {
                    Set<Map.Entry> setEntrySet3 = jSONObject5.entrySet();
                    kotlin.jvm.internal.i.e(setEntrySet3, "obj.entries");
                    int iA2 = h0.a(s.m(setEntrySet3));
                    if (iA2 < 16) {
                        iA2 = 16;
                    }
                    mapE2 = new LinkedHashMap(iA2);
                    for (Map.Entry entry2 : setEntrySet3) {
                        kotlin.jvm.internal.i.e(entry2, "(k, v)");
                        String str5 = (String) entry2.getKey();
                        Object value2 = entry2.getValue();
                        if (value2 == null || (string3 = value2.toString()) == null) {
                            string3 = InitSecurityBridge.BLANK_STRING;
                        }
                        Pair pair2 = new Pair(str5, string3);
                        mapE2.put(pair2.getFirst(), pair2.getSecond());
                    }
                } else {
                    mapE2 = i0.e();
                }
                JSONObject jSONObject6 = jSONObject.getJSONObject("trace");
                JSONObject jSONObject7 = jSONObject6 != null ? jSONObject6.getJSONObject("utLogMap") : null;
                if (jSONObject7 == null || (jSONObject3 = jSONObject7.getJSONObject("commonUtLogMap")) == null) {
                    mapE3 = i0.e();
                } else {
                    Set<Map.Entry> setEntrySet4 = jSONObject3.entrySet();
                    kotlin.jvm.internal.i.e(setEntrySet4, "obj.entries");
                    int iA3 = h0.a(s.m(setEntrySet4));
                    if (iA3 < 16) {
                        iA3 = 16;
                    }
                    mapE3 = new LinkedHashMap(iA3);
                    for (Map.Entry entry3 : setEntrySet4) {
                        kotlin.jvm.internal.i.e(entry3, "(k, v)");
                        String str6 = (String) entry3.getKey();
                        Object value3 = entry3.getValue();
                        if (value3 == null || (string2 = value3.toString()) == null) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        Pair pair3 = new Pair(str6, string2);
                        mapE3.put(pair3.getFirst(), pair3.getSecond());
                    }
                }
                if (jSONObject7 == null || (jSONObject2 = jSONObject7.getJSONObject("queryUtLogMap")) == null) {
                    mapE4 = i0.e();
                } else {
                    Set setEntrySet5 = jSONObject2.entrySet();
                    kotlin.jvm.internal.i.e(setEntrySet5, "obj.entries");
                    int iA4 = h0.a(s.m(setEntrySet5));
                    if (iA4 < 16) {
                        iA4 = 16;
                    }
                    mapE4 = new LinkedHashMap(iA4);
                    Iterator it2 = setEntrySet5.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry4 = (Map.Entry) it2.next();
                        kotlin.jvm.internal.i.e(entry4, "(k, v)");
                        String str7 = (String) entry4.getKey();
                        Object value4 = entry4.getValue();
                        JSONObject jSONObject8 = value4 instanceof JSONObject ? (JSONObject) value4 : null;
                        if (jSONObject8 == null || (setEntrySet = jSONObject8.entrySet()) == null) {
                            it = it2;
                            mapE5 = i0.e();
                        } else {
                            int iA5 = h0.a(s.m(setEntrySet));
                            if (iA5 < 16) {
                                iA5 = 16;
                            }
                            mapE5 = new LinkedHashMap(iA5);
                            Iterator it3 = setEntrySet.iterator();
                            while (it3.hasNext()) {
                                Map.Entry entry5 = (Map.Entry) it3.next();
                                Iterator it4 = it2;
                                kotlin.jvm.internal.i.e(entry5, "(ik, iv)");
                                String str8 = (String) entry5.getKey();
                                Object value5 = entry5.getValue();
                                if (value5 == null || (string = value5.toString()) == null) {
                                    string = InitSecurityBridge.BLANK_STRING;
                                }
                                Iterator it5 = it3;
                                Pair pair4 = new Pair(str8, string);
                                mapE5.put(pair4.getFirst(), pair4.getSecond());
                                it2 = it4;
                                it3 = it5;
                            }
                            it = it2;
                        }
                        Pair pair5 = new Pair(str7, mapE5);
                        mapE4.put(pair5.getFirst(), pair5.getSecond());
                        it2 = it;
                    }
                }
                aVar = new vz.a(str, str2, str3, arrayList2, mapE, mapE2, mapE3, mapE4);
            } catch (Exception unused) {
                aVar = null;
            }
        }
        this.f = aVar;
    }

    public final void T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "736175513")) {
            iSurgeon.surgeon$dispatch("736175513", new Object[]{this});
        } else {
            this.h = null;
        }
    }

    @NotNull
    public final String U0() {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1852069204")) {
            return (String) iSurgeon.surgeon$dispatch("-1852069204", new Object[]{this});
        }
        vz.a aVar = this.f;
        return (aVar == null || (strA = aVar.a()) == null) ? InitSecurityBridge.BLANK_STRING : strA;
    }

    @NotNull
    public final Map<String, String> V0() {
        Map<String, String> mapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448891461")) {
            return (Map) iSurgeon.surgeon$dispatch("448891461", new Object[]{this});
        }
        vz.a aVar = this.f;
        return (aVar == null || (mapB = aVar.b()) == null) ? i0.e() : mapB;
    }

    @NotNull
    public final List<String> W0() {
        List<String> listG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2077054438")) {
            return (List) iSurgeon.surgeon$dispatch("-2077054438", new Object[]{this});
        }
        vz.a aVar = this.f;
        if (aVar == null || (listG = aVar.g()) == null) {
            listG = EmptyList.INSTANCE;
        }
        String str = this.g;
        return (str == null || listG.contains(str)) ? listG : y.V(q.b(str), listG);
    }

    @NotNull
    public final String X0() {
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771166366")) {
            return (String) iSurgeon.surgeon$dispatch("1771166366", new Object[]{this});
        }
        vz.a aVar = this.f;
        return (aVar == null || (strC = aVar.c()) == null) ? InitSecurityBridge.BLANK_STRING : strC;
    }

    @NotNull
    public final Map<String, String> Y0() {
        Map<String, String> mapD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150311643")) {
            return (Map) iSurgeon.surgeon$dispatch("150311643", new Object[]{this});
        }
        vz.a aVar = this.f;
        return (aVar == null || (mapD = aVar.d()) == null) ? i0.e() : mapD;
    }

    @NotNull
    public final Map<String, String> Z0(@NotNull String str) {
        Map<String, Map<String, String>> mapE;
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1016376376")) {
            return (Map) iSurgeon.surgeon$dispatch("1016376376", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "term");
        vz.a aVar = this.f;
        return (aVar == null || (mapE = aVar.e()) == null || (map = mapE.get(str)) == null) ? i0.e() : map;
    }

    @NotNull
    public final String a1(@NotNull String str) {
        Map<String, String> mapF;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "222409131")) {
            return (String) iSurgeon.surgeon$dispatch("222409131", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "term");
        vz.a aVar = this.f;
        if (aVar != null && (mapF = aVar.f()) != null) {
            String str2 = mapF.get(str);
            if (str2 != null) {
                return str2;
            }
            Iterator<T> it = mapF.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!t.m((String) ((Map.Entry) next).getKey(), str, true));
            Map.Entry entry = (Map.Entry) next;
            String str3 = entry != null ? (String) entry.getValue() : null;
            if (str3 != null) {
                return str3;
            }
        }
        return str;
    }

    @Nullable
    public final String b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-315217291") ? (String) iSurgeon.surgeon$dispatch("-315217291", new Object[]{this}) : this.h;
    }

    public final boolean c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1624505239") ? ((Boolean) iSurgeon.surgeon$dispatch("-1624505239", new Object[]{this})).booleanValue() : this.i;
    }

    public final boolean d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-824142812") ? ((Boolean) iSurgeon.surgeon$dispatch("-824142812", new Object[]{this})).booleanValue() : true ^ W0().isEmpty();
    }

    public final void e1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470531332")) {
            iSurgeon.surgeon$dispatch("1470531332", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017051811")) {
            iSurgeon.surgeon$dispatch("-1017051811", new Object[]{this, Boolean.FALSE});
        } else {
            this.i = false;
        }
    }

    public final void g1(@Nullable String str) {
        List<String> listG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "686375071")) {
            iSurgeon.surgeon$dispatch("686375071", new Object[]{this, str});
            return;
        }
        if (str == null) {
            this.h = null;
            this.g = null;
            return;
        }
        this.h = str;
        vz.a aVar = this.f;
        if (aVar == null || (listG = aVar.g()) == null) {
            listG = EmptyList.INSTANCE;
        }
        if (listG.contains(str)) {
            str = null;
        }
        this.g = str;
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1621284088") ? (String) iSurgeon.surgeon$dispatch("-1621284088", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888044087")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("888044087", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof e) && kotlin.jvm.internal.i.a(this.f, ((e) aVar).f);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "742486603")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("742486603", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return aVar instanceof e;
    }
}
