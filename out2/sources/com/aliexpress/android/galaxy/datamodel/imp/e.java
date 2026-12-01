package com.aliexpress.android.galaxy.datamodel.imp;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final JSONObject a(a aVar, IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760850400")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("760850400", new Object[]{this, aVar, iGalaxyComponent});
        }
        if (aVar != null) {
            try {
                Map<String, GalaxyComponent> mapN = aVar.n();
                if (mapN != null) {
                    HashSet hashSet = new HashSet();
                    if (iGalaxyComponent != null) {
                        hashSet.add(iGalaxyComponent);
                    }
                    JSONArray<String> jSONArrayM = aVar.m();
                    if (jSONArrayM != null && !jSONArrayM.isEmpty()) {
                        for (String str : jSONArrayM) {
                            if (mapN.get(str) != null) {
                                hashSet.add(mapN.get(str));
                            }
                        }
                        return b(aVar, hashSet, iGalaxyComponent);
                    }
                    return b(aVar, hashSet, iGalaxyComponent);
                }
            } catch (Throwable th) {
                q20.b.b("SubmitModule", "asyncRequestData", th);
                return null;
            }
        }
        return null;
    }

    public final JSONObject b(a aVar, HashSet hashSet, IGalaxyComponent iGalaxyComponent) {
        String str;
        boolean z;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989886737")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("989886737", new Object[]{this, aVar, hashSet, iGalaxyComponent, Boolean.TRUE});
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            GalaxyComponent galaxyComponent = (GalaxyComponent) it.next();
            JSONObject jSONObjectAdjustData = galaxyComponent.adjustData();
            if (jSONObjectAdjustData != null) {
                jSONObject.put(galaxyComponent.getKey(), jSONObjectAdjustData);
            }
        }
        JSONObject jSONObjectH = aVar.h();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = aVar.e().getJSONObject("handlerParams");
        u20.a aVarD = aVar.d();
        if (aVarD != null) {
            z = aVarD.a;
            str = "PlaceOrder";
        } else {
            str = InitSecurityBridge.BLANK_STRING;
            z = false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-311772951")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-311772951", new Object[]{this, Boolean.valueOf(z), jSONObjectH})).booleanValue();
        } else if (jSONObjectH != null) {
            try {
                if (jSONObjectH.getBooleanValue("asyncCache") && !TextUtils.isEmpty(jSONObjectH.getString("cacheKey")) && z) {
                    String string = jSONObjectH.getString("asyncCacheExp");
                    long jB = sc.e.b();
                    if (jB != 0 && jB - Long.parseLong(string) <= 0) {
                        zBooleanValue = false;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        w20.c.a(str, zBooleanValue);
        if (jSONObject3 == null || !zBooleanValue) {
            jSONObject2.put("handlerParams", "{}");
        } else {
            JSONObject jSONObject4 = new JSONObject();
            String string2 = jSONObject3.getString("validate");
            boolean booleanValue = jSONObject3.getBooleanValue("enableCompress");
            String string3 = jSONObject3.getString("query");
            if (string3 != null || string2 != null) {
                if (string3 != null && !string3.isEmpty()) {
                    jSONObject4.put("query", string3);
                }
                if (string2 != null && !string2.isEmpty()) {
                    jSONObject4.put("validate", string2);
                }
                jSONObject4.put("enableCompress", Boolean.valueOf(booleanValue));
                jSONObject3 = jSONObject4;
            }
            jSONObject2.put("handlerParams", jSONObject3);
        }
        String string4 = aVar.e().getString("md5");
        if (string4 != null && !string4.isEmpty()) {
            jSONObject2.put("md5", string4);
        }
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("structure", aVar.o());
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put(AHEWrapperView.DATA, jSONObject);
        jSONObject6.put("asyncHandler", jSONObject2);
        jSONObject6.put("page", jSONObject5);
        if (jSONObjectH != null) {
            JSONObject jSONObject7 = jSONObjectH.getJSONObject("meta");
            if (jSONObject7 == null) {
                jSONObject7 = new JSONObject();
            }
            jSONObject7.remove(AHEWrapperView.TEMPLATE);
        }
        jSONObject6.put(ManifestProperty.FetchType.CONFIG, jSONObjectH);
        if (iGalaxyComponent != null) {
            jSONObject6.put("operator", iGalaxyComponent.getKey());
            boolean z2 = iGalaxyComponent instanceof GalaxyComponent;
            if (z2) {
                GalaxyComponent galaxyComponent2 = (GalaxyComponent) iGalaxyComponent;
                if (!TextUtils.isEmpty(galaxyComponent2.getTriggerEvent())) {
                    jSONObject6.put("operatorEvent", galaxyComponent2.getTriggerEvent());
                }
            }
            if (z2 && iGalaxyComponent.getExtMap().containsKey("subOperator")) {
                jSONObject6.put("subOperator", iGalaxyComponent.getExtMap().get("subOperator"));
            }
            jSONObject6.put("operatorTime", Long.valueOf(System.currentTimeMillis()));
        }
        return jSONObject6;
    }
}
