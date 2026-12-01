package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserIsRtl extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean isRtl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "785288416")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("785288416", new Object[0])).booleanValue();
        }
        return AHEngine.p().getResources().getConfiguration().getLayoutDirection() == 1;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "206672260") ? iSurgeon.surgeon$dispatch("206672260", new Object[]{this, objArr, aHERuntimeContext}) : Boolean.valueOf(isRtl());
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-347486499") ? (String) iSurgeon.surgeon$dispatch("-347486499", new Object[]{this}) : "isRTL";
    }
}
