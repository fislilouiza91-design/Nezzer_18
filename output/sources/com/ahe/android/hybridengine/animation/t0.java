package com.ahe.android.hybridengine.animation;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t0 implements FunctionParser.b<String, List<Object>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.animation.FunctionParser.b
    public final Map a(String str, LinkedList linkedList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-997086012")) {
            return (Map) iSurgeon.surgeon$dispatch("-997086012", new Object[]{this, str, linkedList});
        }
        HashMap map = new HashMap();
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(n0.a.a((String) it.next()));
        }
        map.put(str, linkedList2);
        return map;
    }
}
