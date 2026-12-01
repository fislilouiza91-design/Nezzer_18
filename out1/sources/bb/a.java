package bb;

import com.alibaba.aliexpress.android.search.core.wind.NSRcmdClickResultForServerLogic;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends va0.a<NSRcmdClickResultForServerLogic> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        super("rcmdClickWithServerLogic", "mtop.relationrecommend.AliexpressRecommend.recommend", "1.0", "POST");
        putRequest("appId", "27294");
    }

    public final void b(String str, String str2, String str3, String str4, Map<String, String> map, Map<String, String> map2, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927374821")) {
            iSurgeon.surgeon$dispatch("927374821", new Object[]{this, str, str2, str3, str4, map, map2, str5});
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("shipToCountry", tg0.e.q().g());
        map3.put("locale", Env.findLocale());
        map3.put("currency", sc.a.a());
        map3.put("supportNJ", "true");
        map3.put("visitorId", ne.a.c(com.aidc.immortal.a.f6247a));
        if (j61.a.b().k()) {
            try {
                map3.put("userId", String.valueOf(j61.a.b().c().memberSeq));
            } catch (SkyNeedLoginException e10) {
                l.d("NSRcmdClickWithServerLogic", e10, new Object[0]);
            }
        }
        map3.put("scenario", str);
        map3.put("sversion", xa.e.a());
        map3.put("clientType", "android");
        map3.put("appVersion", String.valueOf(wa0.b.b()));
        if (str4 != null) {
            map3.put("jarvisExpInfo", str4);
        }
        map3.put("itemId", str2);
        if (str3 != null) {
            map3.put("jarvisItemInfo", str3);
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("abParam", (Object) "query");
            jSONObject.put("page", (Object) CodeInputView.EMPTY_TEXT);
            map3.put("jarvisItemInfo", jSONObject.toJSONString());
        }
        if (map != null) {
            for (String str6 : map.keySet()) {
                String str7 = map.get(str6);
                if (str7 != null) {
                    map3.put(str6, str7);
                }
            }
        }
        if (map2 != null) {
            for (String str8 : map2.keySet()) {
                String str9 = map2.get(str8);
                if (str9 != null) {
                    map3.put(str8, str9);
                }
            }
        }
        if (str5 != null) {
            Map<String, String> mapB = ka.c.b();
            mapB.put("prePageExposureProducts", str5);
            map3.put("extraConfig", bu.a.b(mapB));
        }
        putRequest("params", JSON.toJSONString(map3));
    }
}
