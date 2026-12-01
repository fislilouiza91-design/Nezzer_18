package da;

import ca.h;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.aliexpress.android.search.core.net.datasource.net.ResultException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public c() {
        ba.a aVar = new ba.a();
        aVar.f4504a = null;
        this.f12898a = aVar;
        aVar.b(new ca.e());
    }

    @Override // da.b
    public final h c(Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-517442392")) {
            return (h) iSurgeon.surgeon$dispatch("-517442392", new Object[]{this, map});
        }
        h hVar = new h();
        hVar.f4505a = e(map);
        HashMap map2 = new HashMap();
        hVar.f4506b = map2;
        map2.putAll(map);
        h.b bVar = new h.b();
        hVar.f4507c = bVar;
        bVar.f4697a = true;
        return hVar;
    }

    @Override // da.b
    public final JSONObject d(ba.d dVar, ba.b bVar, ia.b bVar2) {
        String errorMsg;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069449226")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2069449226", new Object[]{this, dVar, bVar, bVar2});
        }
        try {
            System.currentTimeMillis();
            jSONObject = bVar.b(ba.d.c(dVar));
            System.currentTimeMillis();
        } catch (ResultException e10) {
            JSONObject jSONObject2 = new JSONObject();
            if (e10.getError() != null) {
                errorMsg = e10.getError().getErrorMsg();
                if (e10.getError().isNetError()) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("netMsg", (Object) e10);
                    jSONObject3.put("netCode", (Object) Integer.valueOf(e10.getError().getErrorCode()));
                    jSONObject3.put("netMtopCode", (Object) e10.getError().getMtopCode());
                    jSONObject2.put("extraError", (Object) jSONObject3);
                } else if (!e10.getError().getExtraError().isEmpty()) {
                    jSONObject2.put("extraError", (Object) e10.getError().getExtraError());
                }
            } else {
                errorMsg = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
            }
            jSONObject2.put("requestErrorMsg", (Object) errorMsg);
            jSONObject = jSONObject2;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f(dVar, jSONObject);
        return jSONObject;
    }

    public abstract h.a e(Map<String, String> map);

    public void f(ba.d dVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17456564")) {
            iSurgeon.surgeon$dispatch("17456564", new Object[]{this, dVar, jSONObject});
        }
    }
}
