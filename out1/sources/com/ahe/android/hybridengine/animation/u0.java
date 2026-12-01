package com.ahe.android.hybridengine.animation;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u0<V> extends FunctionParser<String, List<V>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final List c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1753595219")) {
            return (List) iSurgeon.surgeon$dispatch("-1753595219", new Object[]{this, "cubicBezier"});
        }
        LinkedHashMap<String, V> linkedHashMapB = b();
        if (linkedHashMapB.containsKey("cubicBezier")) {
            return (List) linkedHashMapB.get("cubicBezier");
        }
        return null;
    }
}
