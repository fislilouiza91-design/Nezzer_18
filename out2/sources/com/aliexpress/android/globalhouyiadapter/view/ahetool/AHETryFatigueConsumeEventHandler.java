package com.aliexpress.android.globalhouyiadapter.view.ahetool;

import c40.h;
import c40.l;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import p4.c;
import x30.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHETryFatigueConsumeEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_TRYFATIGUECONSUME = 2748009588861244175L;
    private static final String METHOD = "tryFatigueConsume";
    private static final String TAG = "AHETryFatigueConsumeEventHandler";

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812847079")) {
            iSurgeon.surgeon$dispatch("-812847079", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        try {
            if (aHERuntimeContext == null) {
                e.m(METHOD, "runtimeContextNull", false);
                return;
            }
            JSONObject jSONObjectT = aHERuntimeContext.t();
            if (jSONObjectT == null) {
                e.m(METHOD, "dataNull", false);
                return;
            }
            String string = jSONObjectT.getString("uuid");
            if (string == null) {
                e.m(METHOD, "uuidNull", false);
                return;
            }
            k kVarC = h.c(string);
            if (kVarC == null) {
                e.m(METHOD, "layerNotFound", false);
                return;
            }
            if (g40.h.c(kVarC) == 2) {
                kVarC.n();
            }
            e.m(METHOD, null, true);
        } catch (Exception e) {
            e.m(METHOD, "exception", false);
            l.a(TAG, e);
            LogUtil.d(TAG, METHOD, e);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-985562999")) {
            iSurgeon.surgeon$dispatch("-985562999", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
