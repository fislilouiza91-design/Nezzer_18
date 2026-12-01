package com.ahe.android.hybridengine.expression.eventhandler;

import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@EventHandler(id = AHEDeclareLazyEventHandler.AHE_EVENT_DECLARE_LAZY)
public class AHEDeclareLazyEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_DECLARE_LAZY = 4716990027594828574L;

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        AHERootView aHERootViewT;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038585796")) {
            iSurgeon.surgeon$dispatch("2038585796", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length == 0 || aHERuntimeContext == null || (aHERootViewT = aHERuntimeContext.T()) == null) {
            return;
        }
        while (i10 < objArr.length) {
            String str = (String) objArr[i10];
            int i11 = i10 + 1;
            if (i11 >= objArr.length) {
                i10 = i11;
            } else {
                aHERootViewT.declareLazy(str, objArr[i11]);
                i10 += 2;
            }
        }
    }
}
