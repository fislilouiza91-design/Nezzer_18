package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class AHEAbsEventHandler implements a1, s4.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // s4.g
    public s4.d call(AHERuntimeContext aHERuntimeContext, s4.d dVar, int i10, s4.d[] dVarArr, s4.f fVar) throws AHEExprFunctionError {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435562314")) {
            return (s4.d) iSurgeon.surgeon$dispatch("-1435562314", new Object[]{this, aHERuntimeContext, dVar, Integer.valueOf(i10), dVarArr, fVar});
        }
        if (i10 < 0) {
            if (fVar.a() == null || !fVar.a().c()) {
                handleEvent(fVar.a(), null, aHERuntimeContext);
            } else {
                prepareBindEventWithArgs(null, aHERuntimeContext);
            }
            return s4.d.H();
        }
        Object[] objArr = new Object[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = s4.d.L(dVarArr[i11]);
        }
        if (fVar.a() == null || !fVar.a().c()) {
            handleEvent(fVar.a(), objArr, aHERuntimeContext);
        } else {
            prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
        return s4.d.d(null);
    }

    @Override // s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "206290751")) {
            return (String) iSurgeon.surgeon$dispatch("206290751", new Object[]{this});
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.a1
    public abstract void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext);

    @Override // com.ahe.android.hybridengine.a1
    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2030096458")) {
            iSurgeon.surgeon$dispatch("2030096458", new Object[]{this, objArr, aHERuntimeContext});
        }
    }
}
