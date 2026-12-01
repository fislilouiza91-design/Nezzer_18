package com.ahe.android.hybridengine.expression.eventhandler;

import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.n;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@EventHandler(id = AHEJSCallEventHandler.AHE_EVENT_JSCALL)
public class AHEJSCallEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_JSCALL = 7155184813056735L;

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        AHERootView aHERootViewT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1344948663")) {
            iSurgeon.surgeon$dispatch("1344948663", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext.F() == null && (aHERootViewT = aHERuntimeContext.T()) != null) {
            AHETemplateItem aHETemplateItem = aHERootViewT.getAHETemplateItem();
            g gVarV = aHERuntimeContext.v();
            if (gVarV != null) {
                aHERootViewT.initJSWrapperContext(aHETemplateItem, gVarV.d(), aHERuntimeContext);
            }
        }
        n nVarF = aHERuntimeContext.F();
        if (nVarF == null) {
            return;
        }
        Object obj = objArr[0];
        Object[] objArr2 = null;
        String str = obj instanceof String ? (String) obj : null;
        if (objArr.length > 1) {
            objArr2 = new Object[objArr.length - 1];
            System.arraycopy(objArr, 1, objArr2, 0, objArr.length - 1);
        }
        nVarF.attachAHEEngineRuntimeContext(aHERuntimeContext);
        nVarF.callJSGlobalFunction(str, objArr2);
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "677971371")) {
            iSurgeon.surgeon$dispatch("677971371", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
