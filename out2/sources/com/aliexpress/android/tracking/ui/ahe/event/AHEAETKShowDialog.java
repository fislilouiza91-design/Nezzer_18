package com.aliexpress.android.tracking.ui.ahe.event;

import android.app.Activity;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.ui.render.TrackingRenderContext;
import com.aliexpress.android.tracking.ui.render.b;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAETKShowDialog extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AHEAETKSHOWDIALOG = -3979496205186671516L;
    private final a listener;

    public interface a {
    }

    public AHEAETKShowDialog(a aVar) {
        this.listener = aVar;
    }

    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775052633")) {
            iSurgeon.surgeon$dispatch("-1775052633", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (this.listener == null || aHERuntimeContext == null || objArr == null || objArr.length == 0 || !(aHERuntimeContext.q() instanceof Activity) || !(objArr[0] instanceof JSONObject)) {
            return;
        }
        try {
            TrackingRenderContext.c((TrackingRenderContext) ((b) this.listener).b, (Activity) aHERuntimeContext.q(), (JSONObject) objArr[0], objArr.length > 1 ? objArr[1] : null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459924155")) {
            iSurgeon.surgeon$dispatch("1459924155", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
