package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsFastReturnAEHybridDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.n;
import o4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserOr extends AHEAbsFastReturnAEHybridDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsFastReturnAEHybridDataParser
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext, n.a aVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575427439")) {
            return iSurgeon.surgeon$dispatch("-575427439", new Object[]{this, objArr, aHERuntimeContext, aVar, Integer.valueOf(i10)});
        }
        if (!o.d(objArr[i10])) {
            return Boolean.FALSE;
        }
        aVar.f15002a = true;
        return Boolean.TRUE;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-746182604") ? (String) iSurgeon.surgeon$dispatch("-746182604", new Object[]{this}) : "or";
    }
}
