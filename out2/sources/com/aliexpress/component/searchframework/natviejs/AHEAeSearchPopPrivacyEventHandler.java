package com.aliexpress.component.searchframework.natviejs;

import b.b;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.widget.AHEWidgetRefreshOption;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.module.settings.service.ISettingService;
import com.aliexpress.module.settings.service.UniversalSafetyFilterCallback;
import com.aliexpress.service.eventcenter.EventCenter;
import p4.c;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAeSearchPopPrivacyEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AESEARCHPOPPRIVACY = 3389151612771279419L;
    UniversalSafetyFilterCallback privacyCallback;

    public class a implements UniversalSafetyFilterCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHERuntimeContext a;
        public final /* synthetic */ c b;
        public final /* synthetic */ Object[] c;

        public a(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
            this.a = aHERuntimeContext;
            this.b = cVar;
            this.c = objArr;
        }

        public final void onError(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-37219885")) {
                iSurgeon.surgeon$dispatch("-37219885", new Object[]{this, str, str2});
            }
        }

        public final void onFinish(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-465663900")) {
                iSurgeon.surgeon$dispatch("-465663900", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            if (z) {
                AHERuntimeContext aHERuntimeContext = this.a;
                aHERuntimeContext.t().put("hideDsaMask", Boolean.TRUE);
                AHEAeSearchPopPrivacyEventHandler aHEAeSearchPopPrivacyEventHandler = AHEAeSearchPopPrivacyEventHandler.this;
                aHEAeSearchPopPrivacyEventHandler.update(aHERuntimeContext);
                aHEAeSearchPopPrivacyEventHandler.click(this.b, this.c, aHERuntimeContext);
                b.b("PopPrivacyRefreshEvent", 100, EventCenter.b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void click(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1021671887")) {
            iSurgeon.surgeon$dispatch("-1021671887", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else {
            new AHEHTapEventHandler().handleEvent(cVar, objArr, aHERuntimeContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void update(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339265966")) {
            iSurgeon.surgeon$dispatch("-1339265966", new Object[]{this, aHERuntimeContext});
        } else {
            aHERuntimeContext.v().e().c0();
            aHERuntimeContext.v().e().Q(aHERuntimeContext.b0().queryRootWidgetNode(), new AHEWidgetRefreshOption.a().c().d().b().a());
        }
    }

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        JSONObject jSONObject;
        Exception e;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1385399547")) {
            iSurgeon.surgeon$dispatch("1385399547", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length < 1) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof String) {
            String str = (String) obj;
            int length = objArr.length;
            int i2 = length - 1;
            Object[] objArr2 = new Object[i2];
            while (i < i2) {
                int i3 = i + 1;
                objArr2[i] = objArr[i3];
                i = i3;
            }
            if (str.equals("true")) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                Object obj2 = objArr2[length - 2];
                if (obj2 instanceof JSONObject) {
                    jSONObject = (JSONObject) obj2;
                    try {
                        jSONObject.put("country", e.q().g());
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                    jSONObject2 = jSONObject;
                }
            } catch (Exception e3) {
                jSONObject = jSONObject2;
                e = e3;
            }
            this.privacyCallback = new a(cVar, objArr2, aHERuntimeContext);
            com.alibaba.droid.ripper.c.getServiceInstance(ISettingService.class).showUniversalSafetyFilter(jSONObject2, this.privacyCallback);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249909991")) {
            iSurgeon.surgeon$dispatch("1249909991", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
