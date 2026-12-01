package com.aliexpress.android.aehome.widget.aheevent;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.aliexpress.android.search.core.pop.feedback.h;
import com.alibaba.arch.e;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.search.service.ISearchService;
import hh0.a;
import q40.b;
import x40.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAeSearchShadingExposeEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AESEARCHSHADINGEXPOSE = 6884710291954141027L;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$track$0(Object[] objArr) {
        try {
            c.getServiceInstance(ISearchService.class).exposureShaddingWord("Page_Home", (JSONObject) objArr[0]);
        } catch (Throwable unused) {
            b.a.a("asyncTrack", OrderSearchActivity.CLICK_CONTROL_SPM, InitSecurityBridge.BLANK_STRING);
        }
    }

    private void track(Object[] objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1000621021")) {
            iSurgeon.surgeon$dispatch("1000621021", new Object[]{this, objArr});
            return;
        }
        if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof JSONObject)) {
            return;
        }
        if (d.a.t()) {
            ((e) a.a()).a.execute(new h(objArr, 3));
        } else {
            c.getServiceInstance(ISearchService.class).exposureShaddingWord("Page_Home", (JSONObject) objArr[0]);
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757848951")) {
            iSurgeon.surgeon$dispatch("757848951", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else {
            track(objArr);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-463860757")) {
            iSurgeon.surgeon$dispatch("-463860757", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
