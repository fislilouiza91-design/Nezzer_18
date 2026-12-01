package com.taobao.message.msgboxtree.remote;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.tree.Computed;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ComputeConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Map<String, Computed> convert(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-910574985") ? (Map) iSurgeon.surgeon$dispatch("-910574985", new Object[]{str}) : convert((Map<String, JSONObject>) JSON.parseObject(str, Map.class));
    }

    private static Computed convertComputed(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "269459044") ? (Computed) iSurgeon.surgeon$dispatch("269459044", new Object[]{jSONObject}) : (Computed) jSONObject.toJavaObject(Computed.class);
    }

    private static Map<String, Computed> convert(@Nullable Map<String, JSONObject> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066155010")) {
            return (Map) iSurgeon.surgeon$dispatch("1066155010", new Object[]{map});
        }
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry<String, JSONObject> entry : map.entrySet()) {
            map2.put(entry.getKey(), convertComputed(entry.getValue()));
        }
        return map2;
    }
}
