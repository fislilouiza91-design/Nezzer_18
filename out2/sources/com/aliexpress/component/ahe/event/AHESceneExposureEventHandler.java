package com.aliexpress.component.ahe.event;

import android.text.TextUtils;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHESceneExposureEventHandler.DX_EVENT_SCENEEXPOSURE)
public class AHESceneExposureEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_SCENEEXPOSURE = 234892094205747062L;
    public static final long MIN_ARG_LENGTH = 3;

    private String findUniqueTrackId(Object[] objArr) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771872098")) {
            return (String) iSurgeon.surgeon$dispatch("1771872098", new Object[]{this, objArr});
        }
        if (objArr != null && objArr.length >= 3) {
            for (int i2 = 0; i2 < objArr.length; i2++) {
                if ("uniqueTrackId".equals(String.valueOf(objArr[i2]))) {
                    if (i2 <= 0 || (i = i2 + 1) >= objArr.length) {
                        break;
                        break;
                    }
                    return String.valueOf(objArr[i]);
                }
            }
        }
        return InitSecurityBridge.BLANK_STRING;
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-661510105")) {
            iSurgeon.surgeon$dispatch("-661510105", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext.t() == null || aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) == null || !(aHERuntimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) instanceof JSONObject)) {
            return;
        }
        kb0.c cVarA = (!(aHERuntimeContext.a0() instanceof a) || ((a) aHERuntimeContext.a0()).a() == null) ? null : ((a) aHERuntimeContext.a0()).a();
        if (cVarA == null || objArr == null || objArr.length < 3) {
            return;
        }
        String str = (aHERuntimeContext.K() == null || !(aHERuntimeContext.K().getTag(2131362113) instanceof String)) ? InitSecurityBridge.BLANK_STRING : (String) aHERuntimeContext.K().getTag(2131362113);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        boolean zEquals = bool.equals(aHERuntimeContext.t().getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS).get("isFromCache"));
        boolean z = bool.equals(objArr[0]) || "true".equals(objArr[0]);
        String strValueOf = String.valueOf(objArr[2]);
        String strValueOf2 = String.valueOf(objArr[1]);
        int iB = h.b(aHERuntimeContext);
        String strFindUniqueTrackId = findUniqueTrackId(objArr);
        if (TextUtils.isEmpty(strFindUniqueTrackId)) {
            strFindUniqueTrackId = str;
        }
        cVarA.c(iB, strValueOf, strValueOf2, strFindUniqueTrackId, h.a(aHERuntimeContext.K(), str, objArr, ((a) aHERuntimeContext.a0()).d(), zEquals, 3), z);
    }
}
