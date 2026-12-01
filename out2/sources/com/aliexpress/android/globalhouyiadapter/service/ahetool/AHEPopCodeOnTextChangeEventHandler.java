package com.aliexpress.android.globalhouyiadapter.service.ahetool;

import android.text.Editable;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import p4.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEPopCodeOnTextChangeEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_POPCODEONTEXTCHANGE = -6124751414328188795L;

    @NonNull
    private Map<String, Object> mMemoryMap;

    public AHEPopCodeOnTextChangeEventHandler(@NonNull Map<String, Object> map) {
        this.mMemoryMap = map;
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608767335")) {
            iSurgeon.surgeon$dispatch("1608767335", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else if (cVar instanceof n) {
            Editable editableF = ((n) cVar).f();
            this.mMemoryMap.put(AHEEventConstants.MEMORY_KEY_REDEEM_CODE, editableF == null ? InitSecurityBridge.BLANK_STRING : editableF.toString());
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959735291")) {
            iSurgeon.surgeon$dispatch("959735291", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
