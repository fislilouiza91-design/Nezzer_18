package com.ahe.android.hybridengine.expression.eventhandler;

import b5.b;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.jscore.sdk.util.DebugUtil;
import com.ahe.jscore.sdk.util.RVLogUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@EventHandler(id = AHEDebugLogEventHandler.DEBUG_LOG_EVENT)
public class AHEDebugLogEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DEBUG_LOG_EVENT = 2039222475722885169L;

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-810168787")) {
            iSurgeon.surgeon$dispatch("-810168787", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length == 0) {
            return;
        }
        try {
            String string = objArr[0].toString();
            if (b.f4471a != null && !DebugUtil.isDebuggable()) {
                b.f4471a.a(string);
            }
            RVLogUtil.printErrorLog(RVLogUtil.RVLogType.Console, string);
        } catch (Exception e10) {
            RVLogUtil.printErrorLog(RVLogUtil.RVLogType.Console, e10.getMessage());
        }
    }
}
