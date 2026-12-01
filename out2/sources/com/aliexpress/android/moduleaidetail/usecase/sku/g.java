package com.aliexpress.android.moduleaidetail.usecase.sku;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, String> a(@Nullable c60.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1416263658")) {
            return (Map) iSurgeon.surgeon$dispatch("-1416263658", new Object[]{this, cVar});
        }
        if (cVar == null) {
            return i0.e();
        }
        String strG = cVar.g();
        if (strG == null) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = w.M(strG, new String[]{","}, 0, 6).iterator();
        while (it.hasNext()) {
            List listM = w.M((String) it.next(), new String[]{":"}, 0, 6);
            if (listM.size() >= 2) {
                linkedHashMap.put(listM.get(0), listM.get(1));
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final List<c60.e> b(@NotNull List<c60.c> list, @NotNull List<c60.e> list2, @NotNull Map<String, String> map, boolean z) {
        boolean zBooleanValue;
        char c = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1507321254")) {
            return (List) iSurgeon.surgeon$dispatch("-1507321254", new Object[]{this, list, list2, map, Boolean.valueOf(z)});
        }
        i.f(list, "skuInfoList");
        i.f(list2, "skuPropertyList");
        i.f(map, "selectedValues");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((c60.c) obj).c()) {
                arrayList.add(obj);
            }
        }
        List<c60.e> list3 = list2;
        ArrayList arrayList2 = new ArrayList(s.m(list3));
        for (c60.e eVar : list3) {
            List<c60.f> listF = eVar.f();
            ArrayList arrayList3 = new ArrayList(s.m(listF));
            for (c60.f fVar : listF) {
                boolean zA = i.a(map.get(eVar.j()), fVar.k());
                String strJ = eVar.j();
                String strK = fVar.k();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1569306755")) {
                    Boolean boolValueOf = Boolean.valueOf(z);
                    Object[] objArr = new Object[6];
                    objArr[0] = this;
                    objArr[c] = strJ;
                    objArr[2] = strK;
                    objArr[3] = map;
                    objArr[4] = arrayList;
                    objArr[5] = boolValueOf;
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1569306755", objArr)).booleanValue();
                } else {
                    LinkedHashMap linkedHashMapS = i0.s(map);
                    linkedHashMapS.put(strJ, strK);
                    if (z && !i.a(strJ, "200007763")) {
                        linkedHashMapS.remove("200007763");
                    }
                    if (arrayList.isEmpty()) {
                        zBooleanValue = false;
                    } else {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map<String, String> mapD = d(((c60.c) it.next()).g());
                                if (!linkedHashMapS.isEmpty()) {
                                    Iterator it2 = linkedHashMapS.entrySet().iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            Map.Entry entry = (Map.Entry) it2.next();
                                            if (!i.a(mapD.get((String) entry.getKey()), (String) entry.getValue())) {
                                            }
                                        }
                                    }
                                }
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                        }
                    }
                }
                arrayList3.add(c60.f.a(fVar, zA, zBooleanValue, false, null, 32575));
                c = 1;
            }
            arrayList2.add(c60.e.a(eVar, arrayList3, 16379));
            c = 1;
        }
        return arrayList2;
    }

    @Nullable
    public final c60.c c(@NotNull List<c60.c> list, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976933775")) {
            return (c60.c) iSurgeon.surgeon$dispatch("1976933775", new Object[]{this, list, map});
        }
        i.f(list, "skuInfoList");
        i.f(map, "selectedValues");
        Object obj = null;
        if (map.isEmpty()) {
            return null;
        }
        loop0: for (Object obj2 : list) {
            Map<String, String> mapD = d(((c60.c) obj2).g());
            if (mapD.size() == map.size()) {
                if (!map.isEmpty()) {
                    Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry<String, String> next = it.next();
                            if (!i.a(mapD.get(next.getKey()), next.getValue())) {
                            }
                        }
                    }
                }
                obj = obj2;
                break;
            }
        }
        return (c60.c) obj;
    }

    public final Map<String, String> d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444801174")) {
            return (Map) iSurgeon.surgeon$dispatch("444801174", new Object[]{this, str});
        }
        if (str == null || str.length() == 0) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = w.M(str, new String[]{","}, 0, 6).iterator();
        while (it.hasNext()) {
            List listM = w.M((String) it.next(), new String[]{":"}, 0, 6);
            if (listM.size() >= 2) {
                linkedHashMap.put(listM.get(0), listM.get(1));
            }
        }
        return linkedHashMap;
    }
}
