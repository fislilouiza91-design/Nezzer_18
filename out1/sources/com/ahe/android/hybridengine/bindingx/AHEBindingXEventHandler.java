package com.ahe.android.hybridengine.bindingx;

import android.text.TextUtils;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.a;
import java.util.HashMap;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@EventHandler(id = AHEBindingXEventHandler.AHE_EVENT_BINDINGX)
public class AHEBindingXEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_BINDINGX = 1454898448112604731L;

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1448310625") ? (String) iSurgeon.surgeon$dispatch("1448310625", new Object[]{this}) : "bindingX";
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683443798")) {
            iSurgeon.surgeon$dispatch("683443798", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        AHERootView aHERootViewT = aHERuntimeContext.T();
        if (aHERootViewT == null || objArr == null || objArr.length == 0) {
            return;
        }
        AHEWidgetNode aHEWidgetNodeB0 = aHERuntimeContext.b0();
        JSONObject jSONObjectA = a.a("type", "BNAHE");
        JSONObject jSONObject = new JSONObject();
        processArgs(jSONObject, objArr);
        jSONObject.put("widget", (Object) aHEWidgetNodeB0);
        jSONObjectA.put("params", (Object) jSONObject);
        if (aHERuntimeContext.v() != null) {
            aHERuntimeContext.v().f(aHERootViewT, jSONObjectA);
        }
    }

    public void processArgs(JSONObject jSONObject, Object[] objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85209643")) {
            iSurgeon.surgeon$dispatch("-85209643", new Object[]{this, jSONObject, objArr});
            return;
        }
        if (objArr == null || jSONObject == null) {
            return;
        }
        int length = objArr.length;
        if (objArr.length >= 2) {
            JSONArray jSONArray = new JSONArray();
            Object obj = objArr[0];
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((String) obj)) {
                    jSONArray.add(objArr[0]);
                }
            } else if (obj instanceof JSONArray) {
                jSONArray.addAll((JSONArray) obj);
            } else if (obj != null) {
                jSONArray.add(obj);
            }
            jSONObject.put("spec", (Object) jSONArray);
            String str = (String) objArr[1];
            if ("start".equalsIgnoreCase(str)) {
                jSONObject.put("action", "start");
            } else if ("stop".equalsIgnoreCase(str)) {
                jSONObject.put("action", "stop");
            }
        }
        HashMap map = null;
        for (int i10 = 2; i10 < length; i10 += 2) {
            if (map == null) {
                map = new HashMap();
            }
            int i11 = i10 + 1;
            if (i11 >= length) {
                break;
            }
            map.put((String) objArr[i10], objArr[i11]);
        }
        if (map != null) {
            jSONObject.put("args", (Object) map);
        }
    }
}
