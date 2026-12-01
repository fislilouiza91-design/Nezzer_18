package com.aliexpress.android.globalhouyiadapter.view.ahetool;

import android.content.Context;
import android.content.Intent;
import c40.l;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.aidc.immortal.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.view.HouyiCountryPickerActivity;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHERiseShipToPanelEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_RISESHIPTOPANEL = 1993970178929047561L;

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-466250299")) {
            iSurgeon.surgeon$dispatch("-466250299", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext == null) {
            return;
        }
        try {
            Intent intent = new Intent((Context) a.a, (Class<?>) HouyiCountryPickerActivity.class);
            intent.addFlags(268435456);
            a.a.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            l.a("AHERiseShipToPanelEventHandler", e);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325845411")) {
            iSurgeon.surgeon$dispatch("-325845411", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
