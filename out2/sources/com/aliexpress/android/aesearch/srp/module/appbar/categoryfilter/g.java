package com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e00.c a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinkedHashMap a;

        @NotNull
        public final Set<String> b;

        public a(@NotNull LinkedHashMap linkedHashMap, @NotNull Set set) {
            i.f(set, "removeKeys");
            this.a = linkedHashMap;
            this.b = set;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "386647522") ? (Map) iSurgeon.surgeon$dispatch("386647522", new Object[]{this}) : this.a;
        }

        @NotNull
        public final Set<String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-312113206") ? (Set) iSurgeon.surgeon$dispatch("-312113206", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1330083394")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1330083394", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a.equals(aVar.a) && i.a(this.b, aVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-205771271") ? ((Integer) iSurgeon.surgeon$dispatch("-205771271", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-605411541")) {
                return (String) iSurgeon.surgeon$dispatch("-605411541", new Object[]{this});
            }
            return "CategoryFilterResult(params=" + this.a + ", removeKeys=" + this.b + ')';
        }
    }

    public g(@NotNull e00.c cVar) {
        this.a = cVar;
    }

    @Nullable
    public final a a(@NotNull zz.a aVar, boolean z, @NotNull Map<String, String> map, @Nullable String str) {
        Set<String> setB;
        String strN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283122046")) {
            return (a) iSurgeon.surgeon$dispatch("-1283122046", new Object[]{this, aVar, Boolean.valueOf(z), map, str});
        }
        i.f(map, "currentSearchParams");
        Map<String, String> mapE = aVar.e();
        LinkedHashMap linkedHashMapS = mapE != null ? i0.s(mapE) : new LinkedHashMap();
        Iterator<T> it = e00.c.b.a().iterator();
        while (it.hasNext()) {
            linkedHashMapS.remove((String) it.next());
        }
        EmptySet emptySet = EmptySet.INSTANCE;
        e00.c cVar = this.a;
        if (z) {
            linkedHashMapS.put("isSelected", "false");
            linkedHashMapS.put("categoryFilterElementId", InitSecurityBridge.BLANK_STRING);
            linkedHashMapS.put("postCatIds", InitSecurityBridge.BLANK_STRING);
            linkedHashMapS.put("vehicle", InitSecurityBridge.BLANK_STRING);
            linkedHashMapS.put("prt", InitSecurityBridge.BLANK_STRING);
            linkedHashMapS.put("selectedSwitches", InitSecurityBridge.BLANK_STRING);
            Map<String, String> mapD = aVar.d();
            String str2 = mapD != null ? mapD.get("term_id") : null;
            Map<String, String> mapD2 = aVar.d();
            e00.a aVarA = cVar.a(str, str2, mapD2 != null ? mapD2.get("type") : null, null, aVar.e(), true, false);
            for (Map.Entry<String, String> entry : aVarA.a().entrySet()) {
                linkedHashMapS.put(entry.getKey(), entry.getValue());
            }
            setB = aVarA.b();
        } else {
            linkedHashMapS.put("isSelected", "true");
            Map<String, String> mapD3 = aVar.d();
            String str3 = mapD3 != null ? mapD3.get("term_id") : null;
            Map<String, String> mapD4 = aVar.d();
            e00.a aVarA2 = cVar.a(str, str3, mapD4 != null ? mapD4.get("type") : null, null, aVar.e(), false, false);
            for (Map.Entry<String, String> entry2 : aVarA2.a().entrySet()) {
                linkedHashMapS.put(entry2.getKey(), entry2.getValue());
            }
            setB = aVarA2.b();
        }
        String str4 = (String) linkedHashMapS.get("attr");
        if (str4 != null) {
            String str5 = map.get("attr");
            boolean z2 = !z;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1246285297")) {
                strN = (String) iSurgeon2.surgeon$dispatch("1246285297", new Object[]{this, str5, str4, Boolean.valueOf(z2)});
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (str5 != null) {
                    List listM = w.M(str5, new String[]{","}, 0, 6);
                    ArrayList<String> arrayList = new ArrayList();
                    for (Object obj : listM) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                    for (String str6 : arrayList) {
                        List listM2 = w.M(str6, new String[]{"-"}, 0, 6);
                        if (listM2.size() == 2) {
                            linkedHashMap.put(listM2.get(0), str6);
                        }
                    }
                }
                List listM3 = w.M(str4, new String[]{"-"}, 0, 6);
                if (listM3.size() == 2) {
                    if (z) {
                        linkedHashMap.remove(listM3.get(0));
                    } else {
                        linkedHashMap.put(listM3.get(0), str4);
                    }
                }
                Collection collectionValues = linkedHashMap.values();
                i.e(collectionValues, "currentAttrMap.values");
                strN = y.N(collectionValues, ",", (String) null, (String) null, (l) null, 62);
            }
            linkedHashMapS.put("attr", strN);
        }
        return new a(linkedHashMapS, setB);
    }
}
