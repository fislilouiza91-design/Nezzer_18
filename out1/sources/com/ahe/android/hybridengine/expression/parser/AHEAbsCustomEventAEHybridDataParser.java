package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class AHEAbsCustomEventAEHybridDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public Object evalWithArgs(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1268150338")) {
            return iSurgeon.surgeon$dispatch("1268150338", new Object[]{this, cVar, objArr, aHERuntimeContext});
        }
        return null;
    }
}
