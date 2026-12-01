package wz;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.aifilter.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import ky.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:22:0x005f A[Catch: Exception -> 0x008e, PHI: r2
      0x005f: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v9 java.lang.String) binds: [B:8:0x002a, B:20:0x005c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x008e, blocks: (B:7:0x0024, B:9:0x002c, B:10:0x0034, B:12:0x003a, B:16:0x004f, B:18:0x0053, B:22:0x005f, B:25:0x0071), top: B:29:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[Catch: Exception -> 0x008e, TRY_LEAVE, TryCatch #0 {Exception -> 0x008e, blocks: (B:7:0x0024, B:9:0x002c, B:10:0x0034, B:12:0x003a, B:16:0x004f, B:18:0x0053, B:22:0x005f, B:25:0x0071), top: B:29:0x0024 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0071, please report this as an issue */
    @Nullable
    public final Pair<String, String> a(@NotNull String str, @NotNull Map<String, String> map) {
        JSONObject jSONObject;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478192808")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1478192808", new Object[]{this, str, map});
        }
        i.f(map, "querySearchMap");
        try {
            String str2 = map.get(str);
            if (str2 == null) {
                Iterator<T> it = map.entrySet().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!t.m((String) ((Map.Entry) next).getKey(), str, true));
                Map.Entry entry = (Map.Entry) next;
                str2 = entry != null ? (String) entry.getValue() : null;
                if (str2 != null) {
                    jSONObject = JSON.parseObject(c.a(str2)).getJSONObject("algoParams");
                    if (jSONObject == null) {
                        return new Pair<>(str + ':' + jSONObject, "carousels");
                    }
                }
            } else {
                jSONObject = JSON.parseObject(c.a(str2)).getJSONObject("algoParams");
                if (jSONObject == null) {
                    return new Pair<>(str + ':' + jSONObject, "carousels");
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @NotNull
    public final List<wx.a> b(@NotNull LinkedHashMap<String, wx.a> linkedHashMap, @Nullable e eVar) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464991531")) {
            return (List) iSurgeon.surgeon$dispatch("464991531", new Object[]{this, linkedHashMap, eVar});
        }
        i.f(linkedHashMap, "floorModels");
        if (eVar == null) {
            Collection<wx.a> collectionValues = linkedHashMap.values();
            i.e(collectionValues, "floorModels.values");
            return y.i0(collectionValues);
        }
        Collection<wx.a> collectionValues2 = linkedHashMap.values();
        i.e(collectionValues2, "floorModels.values");
        Collection<wx.a> collection = collectionValues2;
        ArrayList arrayList = new ArrayList(s.m(collection));
        for (wx.a aVar : collection) {
            if (aVar instanceof e) {
                aVar = eVar;
                z = true;
            }
            arrayList.add(aVar);
        }
        return z ? arrayList : y.W(arrayList, eVar);
    }
}
