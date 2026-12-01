package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsFastReturnAEHybridDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.n;
import o4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserAnd extends AHEAbsFastReturnAEHybridDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsFastReturnAEHybridDataParser
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext, n.a aVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141822799")) {
            return iSurgeon.surgeon$dispatch("-1141822799", new Object[]{this, objArr, aHERuntimeContext, aVar, Integer.valueOf(i10)});
        }
        if (o.d(objArr[i10])) {
            return Boolean.TRUE;
        }
        aVar.f15002a = true;
        return Boolean.FALSE;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "801482324") ? (String) iSurgeon.surgeon$dispatch("801482324", new Object[]{this}) : "and";
    }
}
