package ma;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static long a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1213995054")) {
            return ((Long) iSurgeon.surgeon$dispatch("1213995054", new Object[]{jSONObject})).longValue();
        }
        Long l10 = jSONObject.getLong("productId");
        if (l10 != null) {
            return l10.longValue();
        }
        return 0L;
    }
}
