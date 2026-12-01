package com.ahe.android.hybridengine.expression.eventhandler;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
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
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@EventHandler(id = AHERefreshDataEventHandler.AHE_EVENT_AHE_REFRESH_DATA)
public class AHERefreshDataEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AHE_REFRESH_DATA = -3528588780991304844L;
    Handler mainHandler = null;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object[] f5115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AHERuntimeContext f5116b;

        public a(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
            this.f5115a = objArr;
            this.f5116b = aHERuntimeContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1494102875")) {
                iSurgeon.surgeon$dispatch("1494102875", new Object[]{this});
                return;
            }
            Object obj = this.f5115a[0];
            if (obj instanceof JSONObject) {
                AHERefreshDataEventHandler.setData((JSONObject) obj, this.f5116b);
            }
        }
    }

    public static void setData(JSONObject jSONObject, AHERuntimeContext aHERuntimeContext) {
        g gVarV;
        AHERootView aHERootViewT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298289073")) {
            iSurgeon.surgeon$dispatch("-298289073", new Object[]{jSONObject, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext == null || (gVarV = aHERuntimeContext.v()) == null) {
            return;
        }
        AHEngine aHEngineE = gVarV.e();
        if (jSONObject == null || (aHERootViewT = aHERuntimeContext.T()) == null) {
            return;
        }
        if (jSONObject == aHERuntimeContext.t()) {
            jSONObject = (JSONObject) jSONObject.clone();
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
                l2.a.b(contextQ).d(intent);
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
        if (InstrumentAPI.support(iSurgeon, "-889068355")) {
            iSurgeon.surgeon$dispatch("-889068355", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext == null || objArr == null || objArr.length == 0) {
            return;
        }
        if (this.mainHandler == null) {
            this.mainHandler = new Handler(Looper.getMainLooper());
        }
        this.mainHandler.post(new a(objArr, aHERuntimeContext));
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376079771")) {
            iSurgeon.surgeon$dispatch("-376079771", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
