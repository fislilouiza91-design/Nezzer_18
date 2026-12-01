package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.eventchain.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHELastdataParser extends AHEExpressionParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1248704887") ? (String) iSurgeon.surgeon$dispatch("1248704887", new Object[]{this}) : "lastdata";
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEExpressionParser
    public Object getData(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236580336")) {
            return iSurgeon.surgeon$dispatch("236580336", new Object[]{this, aHERuntimeContext});
        }
        f fVarX = aHERuntimeContext.x();
        if (fVarX == null) {
            return null;
        }
        return fVarX.d();
    }
}
