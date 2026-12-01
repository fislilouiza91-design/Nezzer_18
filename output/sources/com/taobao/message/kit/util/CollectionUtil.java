package com.taobao.message.kit.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class CollectionUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static List listCopy(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420009119")) {
            return (List) iSurgeon.surgeon$dispatch("420009119", new Object[]{list});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static <T> void listMerge(List<T> list, List<T> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899989288")) {
            iSurgeon.surgeon$dispatch("1899989288", new Object[]{list, list2});
        } else {
            list.addAll(list2);
        }
    }

    public static <K, V> Map<K, V> mapMerge(Map<K, V> map, Map<K, V> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593260381")) {
            return (Map) iSurgeon.surgeon$dispatch("-593260381", new Object[]{map, map2});
        }
        HashMap map3 = new HashMap();
        if (map != null) {
            map3.putAll(map);
        }
        if (map2 != null) {
            map3.putAll(map2);
        }
        return map3;
    }
}
