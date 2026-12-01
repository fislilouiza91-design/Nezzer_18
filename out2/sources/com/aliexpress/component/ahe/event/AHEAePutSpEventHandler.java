package com.aliexpress.component.ahe.event;

import android.text.TextUtils;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAePutSpEventHandler.DX_EVENT_AEPUTSP)
public class AHEAePutSpEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AEPUTSP = 4654800150879121737L;

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140637618")) {
            iSurgeon.surgeon$dispatch("2140637618", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (cVar == null || objArr == null || objArr.length < 2 || aHERuntimeContext == null || pb0.a.a(aHERuntimeContext) == null) {
            return;
        }
        String strConcat = (String) objArr[0];
        String str = (String) objArr[1];
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strConcat)) {
            return;
        }
        if (!strConcat.startsWith("dx_sp_")) {
            strConcat = "dx_sp_".concat(strConcat);
        }
        if (str.equals(com.aidc.immortal.a.a.getSharedPreferences("dx_sp_key", 0).getString(strConcat, InitSecurityBridge.BLANK_STRING))) {
            return;
        }
        com.aidc.immortal.a.a.getSharedPreferences("dx_sp_key", 0).edit().putString(strConcat, str).apply();
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343174512")) {
            iSurgeon.surgeon$dispatch("-1343174512", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
