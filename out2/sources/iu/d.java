package iu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.i0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final Map a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1564938685")) {
            return (Map) iSurgeon.surgeon$dispatch("-1564938685", new Object[]{str});
        }
        return (str == null || str.length() == 0) ? i0.e() : com.alibaba.global.payment.cards.d.a("traceId", str);
    }

    public static final String b(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544056231")) {
            return (String) iSurgeon.surgeon$dispatch("-544056231", new Object[]{businessResult});
        }
        Object obj = businessResult != null ? businessResult.get("StatisticData") : null;
        ec.l lVar = obj instanceof ec.l ? (ec.l) obj : null;
        if (lVar != null) {
            return lVar.n;
        }
        return null;
    }

    public static final void c(va0.a aVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990196408")) {
            iSurgeon.surgeon$dispatch("-1990196408", new Object[]{aVar, map});
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            aVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public static final void d(h hVar, LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181292021")) {
            iSurgeon.surgeon$dispatch("-181292021", new Object[]{hVar, linkedHashMap});
            return;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            hVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
