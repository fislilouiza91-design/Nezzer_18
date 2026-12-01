package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsFastReturnAEHybridDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.n;
import o4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserIf extends AHEAbsFastReturnAEHybridDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsFastReturnAEHybridDataParser
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext, n.a aVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-901461557")) {
            return iSurgeon.surgeon$dispatch("-901461557", new Object[]{this, objArr, aHERuntimeContext, aVar, Integer.valueOf(i10)});
        }
        if (i10 == 0) {
            aVar.f15002a = !o.d(objArr[0]);
            return null;
        }
        aVar.f15002a = true;
        if (i10 == 1) {
            return objArr[1];
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "262464878") ? (String) iSurgeon.surgeon$dispatch("262464878", new Object[]{this}) : "if";
    }
}
