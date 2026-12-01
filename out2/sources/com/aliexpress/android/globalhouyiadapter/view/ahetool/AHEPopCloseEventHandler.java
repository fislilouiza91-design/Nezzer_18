package com.aliexpress.android.globalhouyiadapter.view.ahetool;

import b40.f;
import c40.h;
import c40.l;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView;
import java.util.HashMap;
import p4.c;
import x30.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEPopCloseEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_POPLAYERCLOSE = -8441139169475211409L;
    private static final String METHOD = "popClose";
    private static final String TAG = "AHEPopCloseEventHandler";

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948424560")) {
            iSurgeon.surgeon$dispatch("1948424560", new Object[]{this, cVar, objArr, aHERuntimeContext});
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
            k kVarH = h.h(string);
            if (kVarH == null) {
                e.m(METHOD, "layerNotFound", false);
                return;
            }
            PopLayer.m().R(kVarH);
            f.f(kVarH, TrackConst.EVENT_POPLAYER_CLOSE_CLICK, null);
            if (objArr != null && objArr.length >= 1 && "true".equals(objArr[0]) && g40.h.c(kVarH) == 2) {
                kVarH.n();
            }
            try {
                Long lConsumeExposeTime = AEBasePopLayerView.consumeExposeTime(string);
                if (lConsumeExposeTime != null && lConsumeExposeTime.longValue() > 0) {
                    HashMap map = new HashMap();
                    map.put("exposeTime", lConsumeExposeTime);
                    map.put("clickTime", Long.valueOf(System.currentTimeMillis()));
                    e.h("close", map, kVarH);
                }
            } catch (Exception e) {
                l.a("AHEPopCloseEventHandler_reportClose", e);
            }
            e.m(METHOD, null, true);
        } catch (Exception e2) {
            e.m(METHOD, "exception", false);
            l.a(TAG, e2);
            LogUtil.d(TAG, "onClosePoplayer", e2);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116646290")) {
            iSurgeon.surgeon$dispatch("1116646290", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
