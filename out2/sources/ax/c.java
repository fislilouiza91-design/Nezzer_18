package ax;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Result;
import kotlin.g;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static b a(c cVar, JSONObject jSONObject) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1356848946")) {
            return (b) iSurgeon.surgeon$dispatch("-1356848946", new Object[]{cVar, jSONObject, false});
        }
        b bVar = new b();
        if (jSONObject != null && !jSONObject.isEmpty()) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.DATA);
                if (jSONObject2 != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1175927485")) {
                        iSurgeon2.surgeon$dispatch("-1175927485", new Object[]{cVar, jSONObject2, Boolean.FALSE});
                    } else {
                        jSONObject2.put("dxPageName", "Page_Category_MainPage");
                        jSONObject2.put("dxSpm", "a1z65.categorymp.");
                    }
                    jSONObject2.put("model", JSON.parseObject(jSONObject2.toJSONString()));
                    bVar.c(jSONObject2);
                }
                JSONObject jSONObject3 = jSONObject.getJSONObject(AHEWrapperView.TEMPLATE);
                if (jSONObject3 != null) {
                    AHETemplateItem aHETemplateItem = new AHETemplateItem();
                    aHETemplateItem.name = jSONObject3.getString("name");
                    aHETemplateItem.templateUrl = jSONObject3.getString("templateUrl");
                    Long l = jSONObject3.getLong("version");
                    aHETemplateItem.version = l == null ? 0L : l.longValue();
                    bVar.d(aHETemplateItem);
                }
                Result.constructor-impl(l.a);
                return bVar;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return bVar;
    }
}
