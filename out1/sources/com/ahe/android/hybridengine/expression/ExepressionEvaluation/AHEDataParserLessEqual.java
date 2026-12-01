package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import w4.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserLessEqual extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_LESSEQUAL = -3782449189476988232L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1535798569") ? iSurgeon.surgeon$dispatch("1535798569", new Object[]{this, objArr, aHERuntimeContext}) : b.a(4, objArr);
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-172399336") ? (String) iSurgeon.surgeon$dispatch("-172399336", new Object[]{this}) : "lessEqual";
    }
}
