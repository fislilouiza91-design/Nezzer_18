package com.ahe.android.hybridengine.expression.eventhandler;

import android.content.Context;
import android.content.Intent;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import l2.a;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@EventHandler(id = AHESetDataEventHandler.AHE_EVENT_AHE_SETDATA)
public class AHESetDataEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AHE_SETDATA = 5323873969785804621L;

    public static void setData(JSONObject jSONObject, AHERuntimeContext aHERuntimeContext) {
        g gVarV;
        AHERootView aHERootViewT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949405480")) {
            iSurgeon.surgeon$dispatch("949405480", new Object[]{jSONObject, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext == null || (gVarV = aHERuntimeContext.v()) == null) {
            return;
        }
        AHEngine aHEngineE = gVarV.e();
        if (jSONObject == null || (aHERootViewT = aHERuntimeContext.T()) == null) {
            return;
        }
        aHEngineE.a0(aHERootViewT, jSONObject, new AHERenderOptions.a().j(aHERuntimeContext.a0()).f(aHERuntimeContext.l()).a());
        try {
            Intent intent = new Intent("AHEDidRerenderThroughSetDataNotificationKey");
            intent.putExtra(AHESnapshotModel.KEY_BIZ_TYPE, aHERuntimeContext.m());
            intent.putExtra("newData", jSONObject);
            intent.putExtra("position", aHERootViewT.getPosition());
            intent.putExtra("aheTemplateItem", aHERuntimeContext.k());
            Context contextQ = aHERuntimeContext.q();
            if (contextQ != null) {
                a.b(contextQ).d(intent);
            }
        } catch (Exception e10) {
            h hVar = new h(aHERuntimeContext.m());
            h.a aVar = new h.a("Engine", "Engine_Render", 30020);
            aVar.f5163e = n4.a.a(e10);
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
        }
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829904342")) {
            iSurgeon.surgeon$dispatch("1829904342", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext == null || objArr == null || objArr.length == 0) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof JSONObject) {
            setData((JSONObject) obj, aHERuntimeContext);
        }
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045369068")) {
            iSurgeon.surgeon$dispatch("1045369068", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
