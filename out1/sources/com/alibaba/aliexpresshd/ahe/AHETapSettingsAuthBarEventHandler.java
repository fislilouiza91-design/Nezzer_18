package com.alibaba.aliexpresshd.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHETapSettingsAuthBarEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_TAPSETTINGSAUTHBAR = -3205685455880992945L;
    public static final String AHE_EVENT_TAP_SETTINGS_AUTHBAR = "tapSettingsAuthBar";
    public static final int AHE_EVENT_TAP_SETTINGS_AUTHBAR_ID = 1000;

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        JSONObject jSONObjectT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1502017874")) {
            iSurgeon.surgeon$dispatch("-1502017874", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length == 0 || aHERuntimeContext == null || (jSONObjectT = aHERuntimeContext.t()) == null) {
            return;
        }
        jSONObjectT.put("nextActionType", objArr[0]);
        EventCenter.b().d(EventBean.build(EventType.build(AHE_EVENT_TAP_SETTINGS_AUTHBAR, 1000), jSONObjectT.containsKey("deliveryScene") ? jSONObjectT.getString("deliveryScene") : CodeInputView.EMPTY_TEXT));
        IPushService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class);
        if (serviceInstance != null) {
            serviceInstance.reportSubscribeClick(jSONObjectT);
        }
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-977362668")) {
            iSurgeon.surgeon$dispatch("-977362668", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
