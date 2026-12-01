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
import com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView;
import d40.a;
import java.util.HashMap;
import p4.c;
import x30.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEPopNoticeCloseEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_POPNOTICECLOSE = -3627479588236993579L;
    private static final String METHOD = "popNoticeClose";
    private static final String TAG = "AHEPopNoticeCloseEventHandler";
    private final a cb;

    public AHEPopNoticeCloseEventHandler(a aVar) {
        this.cb = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:8:0x0023, B:10:0x0029, B:15:0x0036, B:18:0x0042, B:20:0x004c), top: B:36:0x0023 }] */
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        String string;
        k kVarC;
        Long lConsumeExposeTime;
        boolean z = true;
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291832728")) {
            iSurgeon.surgeon$dispatch("-1291832728", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        String str = null;
        if (aHERuntimeContext != null) {
            try {
                JSONObject jSONObjectT = aHERuntimeContext.t();
                if (jSONObjectT != null) {
                    string = jSONObjectT.getString("uuid");
                } else {
                    string = null;
                }
                if (string != null) {
                    kVarC = h.c(string);
                    lConsumeExposeTime = AEBasePopLayerView.consumeExposeTime(string);
                    if (kVarC != null && lConsumeExposeTime != null && lConsumeExposeTime.longValue() > 0) {
                        HashMap map = new HashMap();
                        map.put("exposeTime", lConsumeExposeTime);
                        map.put("clickTime", Long.valueOf(System.currentTimeMillis()));
                        e.h("close", map, kVarC);
                    }
                }
            } catch (Exception e) {
                l.a("AHEPopNoticeCloseEventHandler_reportClose", e);
            }
        } else {
            string = null;
            if (string != null) {
                kVarC = h.c(string);
                lConsumeExposeTime = AEBasePopLayerView.consumeExposeTime(string);
                if (kVarC != null) {
                    HashMap map2 = new HashMap();
                    map2.put("exposeTime", lConsumeExposeTime);
                    map2.put("clickTime", Long.valueOf(System.currentTimeMillis()));
                    e.h("close", map2, kVarC);
                }
            }
        }
        try {
            a aVar = this.cb;
            if (aVar != null) {
                aVar.onClose();
            } else {
                str = "callbackNull";
                z = false;
            }
            z2 = z;
        } catch (Exception e2) {
            l.a(TAG, e2);
            LogUtil.d(TAG, METHOD, e2);
            str = "exception";
        }
        e.m(METHOD, str, z2);
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1992367514")) {
            iSurgeon.surgeon$dispatch("1992367514", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
