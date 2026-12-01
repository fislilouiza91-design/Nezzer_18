package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import s4.d;
import s4.f;
import s4.g;
import v4.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class AHEAbsDataParser implements a, g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // s4.g
    public d call(AHERuntimeContext aHERuntimeContext, d dVar, int i10, d[] dVarArr, f fVar) throws AHEExprFunctionError {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703882820")) {
            return (d) iSurgeon.surgeon$dispatch("703882820", new Object[]{this, aHERuntimeContext, dVar, Integer.valueOf(i10), dVarArr, fVar});
        }
        if (i10 < 0) {
            return d.d(evalWithArgs(null, aHERuntimeContext));
        }
        Object[] objArr = new Object[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = d.L(dVarArr[i11]);
        }
        return d.d(evalWithArgs(objArr, aHERuntimeContext));
    }

    @Override // v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519214832")) {
            return iSurgeon.surgeon$dispatch("1519214832", new Object[]{this, objArr, aHERuntimeContext});
        }
        return null;
    }

    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189485041")) {
            return (String) iSurgeon.surgeon$dispatch("189485041", new Object[]{this});
        }
        return null;
    }
}
