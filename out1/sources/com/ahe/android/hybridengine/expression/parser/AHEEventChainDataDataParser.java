package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEEventChainDataDataParser extends AHEExpressionParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_EVENTCHAINDATA = 1597069669224900237L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "798634386") ? (String) iSurgeon.surgeon$dispatch("798634386", new Object[]{this}) : "eventChainData";
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEExpressionParser
    public Object getData(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "831453877")) {
            return iSurgeon.surgeon$dispatch("831453877", new Object[]{this, aHERuntimeContext});
        }
        if (aHERuntimeContext == null || aHERuntimeContext.x() == null) {
            return null;
        }
        return aHERuntimeContext.x().b();
    }
}
