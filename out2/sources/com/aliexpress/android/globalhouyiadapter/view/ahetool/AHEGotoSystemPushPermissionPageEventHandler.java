package com.aliexpress.android.globalhouyiadapter.view.ahetool;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.push.service.IPushService;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEGotoSystemPushPermissionPageEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_GOTOSYSTEMPUSHPERMISSIONPAGE = -455752169628541280L;

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635579629")) {
            iSurgeon.surgeon$dispatch("1635579629", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        IPushService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class);
        if (serviceInstance != null) {
            serviceInstance.gotoSystemPushSettingPage(aHERuntimeContext.q());
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1250744779")) {
            iSurgeon.surgeon$dispatch("-1250744779", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
