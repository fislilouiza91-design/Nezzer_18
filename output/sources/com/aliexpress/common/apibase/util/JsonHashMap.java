package com.aliexpress.common.apibase.util;

import android.taobao.windvane.jsbridge.api.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import java.util.HashMap;
import java.util.Map;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class JsonHashMap<T, T1> extends HashMap<T, T1> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public String hashMapToJson(HashMap<?, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153235")) {
            return (String) iSurgeon.surgeon$dispatch("1153235", new Object[]{this, map});
        }
        String string = "{";
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            StringBuilder sbA = b.a(string);
            sbA.append(entry.getKey());
            sbA.append(Constants.Symbol.COLON);
            StringBuilder sbA2 = b.a(sbA.toString());
            sbA2.append(entry.getValue());
            sbA2.append(",");
            string = sbA2.toString();
        }
        return d.b(string.substring(0, string.lastIndexOf(",")), "}");
    }

    @Override // java.util.AbstractMap
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "122746617") ? (String) iSurgeon.surgeon$dispatch("122746617", new Object[]{this}) : hashMapToJson(this);
    }
}
