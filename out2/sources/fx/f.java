package fx;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @NotNull
    public final fy.a a(@NotNull JSONObject jSONObject, @NotNull Map<String, ? extends AHETemplateItem> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1029198746")) {
            return (fy.a) iSurgeon.surgeon$dispatch("-1029198746", new Object[]{this, jSONObject, map});
        }
        i.f(map, "aheTemplateMap");
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : jSONObject.entrySet()) {
            jSONObject2.put((String) entry.getKey(), entry.getValue());
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("modsStyle");
        if (jSONObject3 != null) {
            JSONObject jSONObject4 = jSONObject2.getJSONObject("pageInfo");
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
                jSONObject2.put("pageInfo", jSONObject4);
            }
            jSONObject4.put("modsStyle", jSONObject3);
        }
        return new fy.a(jSONObject2, map, null, 28);
    }
}
