package com.ahe.android.hybridengine.expression.parser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEEventChainEventDataDataParser extends AHEExpressionParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_EVENTCHAINEVENTDATA = 5680234302234270868L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "684719516") ? (String) iSurgeon.surgeon$dispatch("684719516", new Object[]{this}) : "eventChainEventData";
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEExpressionParser
    public Object getData(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410858261")) {
            return iSurgeon.surgeon$dispatch("-410858261", new Object[]{this, aHERuntimeContext});
        }
        if (aHERuntimeContext == null || aHERuntimeContext.x() == null) {
            return null;
        }
        return aHERuntimeContext.x().c();
    }
}
