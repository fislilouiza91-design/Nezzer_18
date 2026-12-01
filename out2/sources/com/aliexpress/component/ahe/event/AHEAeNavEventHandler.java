package com.aliexpress.component.ahe.event;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeNavEventHandler.DX_EVENT_AENAV)
public class AHEAeNavEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AENAV = 16883484076272L;

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1741106171")) {
            iSurgeon.surgeon$dispatch("1741106171", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (cVar == null || objArr == null || objArr.length <= 0 || aHERuntimeContext == null || pb0.a.a(aHERuntimeContext) == null) {
            return;
        }
        String str = (String) objArr[0];
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context contextA = pb0.a.a(aHERuntimeContext);
        if (contextA instanceof Activity) {
            Nav.d(contextA).z(str);
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231549465")) {
            iSurgeon.surgeon$dispatch("-231549465", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
