package q5;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserTemplateData;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(AHERuntimeContext aHERuntimeContext, JSONObject jSONObject, String str) {
        o4.g gVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157322157")) {
            return (String) iSurgeon.surgeon$dispatch("-1157322157", new Object[]{aHERuntimeContext, str, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        int intValue = jSONObject2.getIntValue("t");
        if (intValue == 0) {
            return jSONObject2.getString("v");
        }
        if (1 == intValue) {
            long jLongValue = jSONObject2.getLong("v").longValue();
            AHELongSparseArray<o4.g> recentRootCodeMap = AHEDataParserTemplateData.getRecentRootCodeMap(aHERuntimeContext.b0());
            if (recentRootCodeMap != null && (gVar = recentRootCodeMap.get(jLongValue)) != null) {
                String strValueOf = String.valueOf(gVar.b(null, aHERuntimeContext));
                b5.a.a("AHESlotLoaderUtil evaluateValue 的结果为: ".concat(strValueOf));
                return strValueOf;
            }
        }
        return null;
    }

    public static JSONObject b(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71516583")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-71516583", new Object[]{jSONArray});
        }
        if (jSONArray == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            String string = jSONObject2.getJSONObject("pTplName").getString("v");
            String string2 = jSONObject2.getJSONObject("bindSlot").getString("v");
            JSONObject jSONObject3 = jSONObject.getJSONObject(string);
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
                jSONObject.put(string, (Object) jSONObject3);
            }
            if (!jSONObject3.containsKey(string2)) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject3.put(string2, (Object) jSONObject4);
                for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                    if (!entry.getKey().equals("pTplName") && !entry.getKey().equals("bindSlot")) {
                        jSONObject4.put(entry.getKey(), ((JSONObject) entry.getValue()).clone());
                    }
                }
            }
        }
        return jSONObject;
    }
}
