package hw;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f a;

    public e(@NotNull f fVar) {
        this.a = fVar;
    }

    public final iw.c a(String str) {
        AHETemplateItem aHETemplateItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345347538")) {
            return (iw.c) iSurgeon.surgeon$dispatch("-1345347538", new Object[]{this, str});
        }
        JSONObject object = JSON.parseObject(str);
        JSONObject jSONObject = object.getJSONObject("templateItem");
        if (jSONObject != null) {
            aHETemplateItem = new AHETemplateItem();
            String string = jSONObject.getString("name");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            aHETemplateItem.name = string;
            aHETemplateItem.version = jSONObject.getLongValue("version");
            String string2 = jSONObject.getString("templateUrl");
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            aHETemplateItem.templateUrl = string2;
        } else {
            aHETemplateItem = null;
        }
        AHETemplateItem aHETemplateItem2 = aHETemplateItem;
        JSONObject jSONObject2 = object.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        JSONObject jSONObject3 = jSONObject2;
        JSONObject jSONObject4 = object.getJSONObject("extension");
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        HashMap map = new HashMap((Map) jSONObject4);
        boolean booleanValue = object.getBooleanValue("isFromCache");
        String string3 = object.getString("tagId");
        return new iw.c(aHETemplateItem2, jSONObject3, map, booleanValue, string3 == null ? InitSecurityBridge.BLANK_STRING : string3, 480);
    }

    @Nullable
    public final iw.c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767965089")) {
            return (iw.c) iSurgeon.surgeon$dispatch("1767965089", new Object[]{this});
        }
        String strA = this.a.a();
        if (strA == null || w.E(strA)) {
            return null;
        }
        try {
            return a(strA);
        } catch (Throwable th) {
            if (!vw.e.a.f()) {
                return null;
            }
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[SearchBarRepository] load failed: " + th.getClass().getSimpleName() + ": " + th.getMessage());
            System.out.println((Object) sb.toString());
            return null;
        }
    }

    public final void c(@NotNull iw.c cVar) {
        String jSONString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "247848144")) {
            iSurgeon.surgeon$dispatch("247848144", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "slice");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "889736817")) {
            jSONString = (String) iSurgeon2.surgeon$dispatch("889736817", new Object[]{this, cVar});
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, cVar.b());
            jSONObject.put("extension", cVar.c());
            jSONObject.put("isFromCache", Boolean.valueOf(cVar.j()));
            jSONObject.put("tagId", cVar.h());
            AHETemplateItem aHETemplateItemI = cVar.i();
            if (aHETemplateItemI != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", aHETemplateItemI.name);
                jSONObject2.put("version", Long.valueOf(aHETemplateItemI.version));
                jSONObject2.put("templateUrl", aHETemplateItemI.templateUrl);
                jSONObject.put("templateItem", jSONObject2);
            }
            jSONString = jSONObject.toJSONString();
            i.e(jSONString, "root.toJSONString()");
        }
        this.a.b(jSONString);
    }
}
