package com.aliexpress.android.moduleaidetail.usecase.sku;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617880705")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-617880705", new Object[]{this, jSONObject, jSONObject2});
        }
        if (jSONObject2 == null) {
            return jSONObject;
        }
        if (jSONObject == null) {
            return jSONObject2;
        }
        JSONObject jSONObject3 = new JSONObject(jSONObject);
        for (Map.Entry entry : jSONObject2.entrySet()) {
            jSONObject3.put(entry.getKey(), entry.getValue());
        }
        return jSONObject3;
    }

    @Nullable
    public final JSONObject b(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615431841")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("615431841", new Object[]{this, jSONObject, jSONObject2, str});
        }
        if (jSONObject2 != null && str != null && str.length() != 0) {
            jSONObject = jSONObject == null ? new JSONObject() : new JSONObject(jSONObject);
            Object obj = jSONObject2.get(str);
            if (obj != null) {
                jSONObject.put(str, obj);
            }
        }
        return jSONObject;
    }

    @NotNull
    public final List<c60.c> c(@NotNull List<c60.c> list, @NotNull List<c60.c> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1339577475")) {
            return (List) iSurgeon.surgeon$dispatch("1339577475", new Object[]{this, list, list2});
        }
        i.f(list, "existing");
        i.f(list2, "incoming");
        if (list.isEmpty()) {
            return list2;
        }
        if (list2.isEmpty()) {
            return list;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (c60.c cVar : list) {
            linkedHashMap.put(cVar.f(), cVar);
        }
        for (c60.c cVar2 : list2) {
            linkedHashMap.put(cVar2.f(), cVar2);
        }
        Collection collectionValues = linkedHashMap.values();
        i.e(collectionValues, "mergedMap.values");
        return y.i0(collectionValues);
    }

    @NotNull
    public final Map<String, c60.d> d(@NotNull Map<String, c60.d> map, @NotNull Map<String, c60.d> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212872413")) {
            return (Map) iSurgeon.surgeon$dispatch("-1212872413", new Object[]{this, map, map2});
        }
        i.f(map, "existing");
        i.f(map2, "incoming");
        if (map.isEmpty()) {
            return map2;
        }
        if (map2.isEmpty()) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    @NotNull
    public final Map e(@Nullable String str, @NotNull Map map, @NotNull Map map2) {
        c60.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859100731")) {
            return (Map) iSurgeon.surgeon$dispatch("-1859100731", new Object[]{this, map, map2, str});
        }
        i.f(map, "existing");
        i.f(map2, "incoming");
        if (str == null || str.length() == 0 || (dVar = (c60.d) map2.get(str)) == null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(str, dVar);
        return linkedHashMap;
    }

    @NotNull
    public final List<c60.e> f(@NotNull List<c60.e> list, @NotNull List<c60.e> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1447385546")) {
            return (List) iSurgeon.surgeon$dispatch("1447385546", new Object[]{this, list, list2});
        }
        i.f(list, "existing");
        i.f(list2, "incoming");
        if (list.isEmpty()) {
            return list2;
        }
        if (list2.isEmpty()) {
            return list;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (c60.e eVar : list) {
            linkedHashMap.put(eVar.j(), eVar);
        }
        for (c60.e eVar2 : list2) {
            linkedHashMap.put(eVar2.j(), eVar2);
        }
        Collection collectionValues = linkedHashMap.values();
        i.e(collectionValues, "mergedMap.values");
        return y.i0(collectionValues);
    }
}
