package qu;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.service.task.task.BusinessResult;
import ec.l;
import gd0.e;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(a aVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-864948772")) {
            iSurgeon.surgeon$dispatch("-864948772", new Object[]{aVar, businessResult});
            return;
        }
        gd0.a aVarA = e.a.a();
        Object obj = businessResult != null ? businessResult.get("StatisticData") : null;
        aVarA.a("CartFilterRecommend", obj instanceof l ? (l) obj : null);
        aVar.onBusinessResult(businessResult);
    }

    public final void b(int i, @Nullable Map map, @NotNull final a aVar) {
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215176649")) {
            iSurgeon.surgeon$dispatch("215176649", new Object[]{this, Integer.valueOf(i), map, aVar});
            return;
        }
        e.a.a().p("CartFilterRecommend", false);
        b bVar = new b("mtop.aliexpress.trade.fusion.recommend", "mtop.aliexpress.trade.fusion.recommend", "1.0", NetType.POST);
        JSONObject jSONObject = new JSONObject();
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                if (entry.getValue() != null) {
                    bVar.putRequest((String) entry.getKey(), (String) entry.getValue());
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        }
        bVar.putRequest("params", JSON.toJSONString(jSONObject));
        bVar.putRequest("shipToCountry", tg0.e.q().g());
        Province provinceB = k.a().b();
        String str = provinceB != null ? provinceB.code : null;
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        bVar.putRequest("shipToProvince", str);
        City cityA = tg0.b.c().a();
        String str3 = cityA != null ? cityA.code : null;
        if (str3 != null) {
            str2 = str3;
        }
        bVar.putRequest("shipToCity", str2);
        bVar.putRequest("pageNo", String.valueOf(i));
        bVar.asyncRequest(new b61.b() { // from class: qu.c
            public final void onBusinessResult(BusinessResult businessResult) {
                d.a(aVar, businessResult);
            }
        });
    }
}
