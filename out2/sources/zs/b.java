package zs;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final Map a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125210121")) {
            return (Map) iSurgeon.surgeon$dispatch("-1125210121", new Object[]{jSONObject});
        }
        HashMap map = new HashMap();
        Set<String> setKeySet = jSONObject.keySet();
        i.e(setKeySet, "this.keys");
        for (String str : setKeySet) {
            if (jSONObject.get(str) instanceof String) {
                i.e(str, "it");
                Object obj = jSONObject.get(str);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                map.put(str, (String) obj);
            }
        }
        return map;
    }
}
