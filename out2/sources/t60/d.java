package t60;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public final Map<String, String> a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable JSONObject jSONObject, @Nullable String str5, @Nullable String str6, @Nullable String str7, boolean z, boolean z2) {
        Map<String, String> linkedHashMap;
        String jSONString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967503487")) {
            return (Map) iSurgeon.surgeon$dispatch("1967503487", new Object[]{this, str, str2, str3, str4, jSONObject, str5, str6, str7, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        if (i.a(str, "choiceTab")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1089816281")) {
                linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-1089816281", new Object[]{this, str3, str4, jSONObject, str5});
            } else {
                linkedHashMap = d1.c("siteType", "choiceTab");
                linkedHashMap.put("business", str3 == null ? InitSecurityBridge.BLANK_STRING : str3);
                linkedHashMap.put("fulfillmentservice", str4 == null ? InitSecurityBridge.BLANK_STRING : str4);
                jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
                if (jSONString == null) {
                    jSONString = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put("pdpCartParams", jSONString);
                if (str5 != null) {
                    linkedHashMap.put("carAdditionalInfo", str5);
                }
            }
        } else if (i.a(str, "AEMart")) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1467122885")) {
                linkedHashMap = (Map) iSurgeon3.surgeon$dispatch("1467122885", new Object[]{this, str3, str4, jSONObject});
            } else {
                linkedHashMap = new LinkedHashMap<>();
                linkedHashMap.put("business", str3 == null ? InitSecurityBridge.BLANK_STRING : str3);
                linkedHashMap.put("fulfillmentservice", str4 == null ? InitSecurityBridge.BLANK_STRING : str4);
                jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
                if (jSONString == null) {
                    jSONString = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put("pdpCartParams", jSONString);
            }
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1620426680")) {
                linkedHashMap = (Map) iSurgeon4.surgeon$dispatch("1620426680", new Object[]{this, str2, str3, str4, jSONObject, str5});
            } else {
                linkedHashMap = new LinkedHashMap<>();
                if (str2 != null) {
                    linkedHashMap.put("siteType", str2);
                }
                linkedHashMap.put("business", str3 == null ? InitSecurityBridge.BLANK_STRING : str3);
                linkedHashMap.put("fulfillmentservice", str4 == null ? InitSecurityBridge.BLANK_STRING : str4);
                jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
                if (jSONString == null) {
                    jSONString = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put("pdpCartParams", jSONString);
                if (str5 != null) {
                    linkedHashMap.put("carAdditionalInfo", str5);
                }
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1976369508")) {
            iSurgeon5.surgeon$dispatch("1976369508", new Object[]{this, linkedHashMap, str6, str7, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return linkedHashMap;
        }
        i.f(linkedHashMap, "map");
        linkedHashMap.put("sourceType", str6 == null ? InitSecurityBridge.BLANK_STRING : str6);
        linkedHashMap.put("sourceChannel", str7 == null ? InitSecurityBridge.BLANK_STRING : str7);
        if (z) {
            linkedHashMap.put("detailDealToast", "true");
        }
        linkedHashMap.put("addCartMutely", String.valueOf(z2));
        return linkedHashMap;
    }
}
