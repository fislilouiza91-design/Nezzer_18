package de0;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.utils.x;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538657137")) {
            iSurgeon.surgeon$dispatch("538657137", new Object[]{jSONObject});
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("result");
        if (jSONArray == null || jSONArray.size() == 0) {
            return;
        }
        Object obj = jSONArray.get(0);
        JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("mods")) == null) {
            return;
        }
        jSONObject2.put("listItems", new JSONArray());
    }

    public static int b(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443646042")) {
            return ((Integer) iSurgeon.surgeon$dispatch("443646042", new Object[]{jSONObject})).intValue();
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray("result");
        if (jSONArray2 == null || jSONArray2.size() == 0) {
            return 0;
        }
        Object obj = jSONArray2.get(0);
        JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("mods")) == null || (jSONArray = jSONObject2.getJSONArray("listItems")) == null) {
            return 0;
        }
        return jSONArray.size();
    }

    public static AHETemplateItem c(JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817314634")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("1817314634", new Object[]{jSONObject});
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("result");
            if (jSONArray != null && jSONArray.size() != 0) {
                Object obj = jSONArray.get(0);
                JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject3 == null) {
                    return null;
                }
                JSONObject jSONObject4 = jSONObject3.getJSONObject("mods");
                JSONArray jSONArray2 = jSONObject3.getJSONArray("templates");
                if (jSONObject4 == null || jSONArray2 == null || (jSONObject2 = jSONObject4.getJSONObject("storeRec")) == null) {
                    return null;
                }
                jSONObject4.remove("storeRec");
                String string = jSONObject2.getString("tItemType");
                if (x.c(string)) {
                    return null;
                }
                for (int i = 0; i < jSONArray2.size(); i++) {
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(i);
                    if (jSONObject5.get("templateName").equals(string)) {
                        AHETemplateItem aHETemplateItem = new AHETemplateItem();
                        aHETemplateItem.name = string;
                        aHETemplateItem.templateUrl = jSONObject5.getString(DialogData.ActionBtn.ACTION_URL);
                        aHETemplateItem.version = jSONObject5.getLong("version").longValue();
                        return aHETemplateItem;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static void d(JSONObject jSONObject, int i, int i2) {
        JSONArray jSONArray;
        JSONObject jSONObject2;
        JSONArray jSONArray2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77496976")) {
            iSurgeon.surgeon$dispatch("77496976", new Object[]{jSONObject, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (i > i2 || (jSONArray = jSONObject.getJSONArray("result")) == null || jSONArray.size() == 0) {
            return;
        }
        Object obj = jSONArray.get(0);
        JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("mods")) == null || (jSONArray2 = jSONObject2.getJSONArray("listItems")) == null || i >= jSONArray2.size()) {
            return;
        }
        List listSubList = jSONArray2.subList(i, Math.min(i2, jSONArray2.size()));
        JSONArray jSONArray3 = new JSONArray();
        jSONArray3.addAll(listSubList);
        jSONObject2.put("listItems", jSONArray3);
    }
}
