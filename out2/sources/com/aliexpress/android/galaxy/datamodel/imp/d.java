package com.aliexpress.android.galaxy.datamodel.imp;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final a a;
    public final HashMap b = new HashMap();

    public d(a aVar) {
        this.a = aVar;
    }

    public final void a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440618302")) {
            iSurgeon.surgeon$dispatch("1440618302", new Object[]{this, jSONObject});
            return;
        }
        q20.a.b("parseQueryAndUpdateData");
        a aVar = this.a;
        if (aVar == null || jSONObject == null) {
            return;
        }
        b bVarK = aVar.k();
        if (bVarK == null) {
            bVarK = new b(aVar.o);
            aVar.D(bVarK);
        }
        if (!jSONObject.containsKey(ManifestProperty.FetchType.CONFIG)) {
            jSONObject = jSONObject.getJSONObject(AHEWrapperView.DATA);
        }
        bVarK.e(aVar, jSONObject);
        String protocolVersion = aVar.getProtocolVersion();
        HashMap map = this.b;
        map.put("protocolVersion", protocolVersion);
        if (jSONObject == null) {
            map.put("needReload", Boolean.TRUE);
            return;
        }
        String string = Boolean.FALSE.toString();
        if (aVar.getGlobal() != null) {
            string = aVar.getGlobal().getString("needReload");
        }
        map.put("needReload", Boolean.valueOf(Boolean.TRUE.toString().equalsIgnoreCase(string)));
        q20.a.a("parseQueryAndUpdateData");
    }

    public final void b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1549358045")) {
            iSurgeon.surgeon$dispatch("1549358045", new Object[]{this, jSONObject});
            return;
        }
        a aVar = this.a;
        w20.d.a(aVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2059615127")) {
            iSurgeon2.surgeon$dispatch("2059615127", new Object[]{this, jSONObject});
            return;
        }
        q20.a.b("ParseResponse");
        if (aVar == null || jSONObject == null) {
            return;
        }
        b bVarK = aVar.k();
        if (bVarK == null) {
            bVarK = new b(aVar.o);
            aVar.D(bVarK);
        }
        if (!jSONObject.containsKey(ManifestProperty.FetchType.CONFIG)) {
            jSONObject = jSONObject.getJSONObject(AHEWrapperView.DATA);
        }
        bVarK.d(aVar, jSONObject);
        String protocolVersion = aVar.getProtocolVersion();
        HashMap map = this.b;
        map.put("protocolVersion", protocolVersion);
        if (jSONObject == null) {
            map.put("needReload", Boolean.TRUE);
            return;
        }
        Boolean bool = Boolean.TRUE;
        String string = bool.toString();
        if (aVar.getGlobal() != null) {
            string = aVar.getGlobal().getString("needReload");
        }
        map.put("needReload", Boolean.valueOf(bool.toString().equalsIgnoreCase(string)));
        q20.a.a("ParseResponse");
    }
}
