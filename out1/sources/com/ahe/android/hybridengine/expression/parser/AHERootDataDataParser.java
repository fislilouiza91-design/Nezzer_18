package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHERootDataDataParser extends AHEExpressionParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_ROOTDATA = 6173462809577930310L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1972808531") ? (String) iSurgeon.surgeon$dispatch("-1972808531", new Object[]{this}) : "rootData";
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEExpressionParser
    public Object getData(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262500986")) {
            return iSurgeon.surgeon$dispatch("1262500986", new Object[]{this, aHERuntimeContext});
        }
        if (aHERuntimeContext == null || aHERuntimeContext.T() == null) {
            return null;
        }
        return aHERuntimeContext.T().getData();
    }
}
