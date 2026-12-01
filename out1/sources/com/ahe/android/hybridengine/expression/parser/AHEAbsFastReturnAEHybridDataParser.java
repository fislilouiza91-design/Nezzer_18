package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class AHEAbsFastReturnAEHybridDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext, n.a aVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510946074")) {
            return iSurgeon.surgeon$dispatch("510946074", new Object[]{this, objArr, aHERuntimeContext, aVar, Integer.valueOf(i10)});
        }
        return null;
    }
}
