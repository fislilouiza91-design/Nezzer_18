package com.uc.webview.internal.stats;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static String a(ArrayList arrayList) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("lt", "ev");
        jSONObject.put("ct", "corepv");
        HashMap map = new HashMap();
        v.a.getClass();
        z.a(map);
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ev_ac", mVar.a);
            for (Map.Entry entry2 : mVar.b.entrySet()) {
                jSONObject2.put((String) entry2.getKey(), entry2.getValue());
            }
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("items", jSONArray);
        jSONObject.put("stat_size", String.valueOf(jSONObject.toString().length()));
        return jSONObject.toString();
    }
}
