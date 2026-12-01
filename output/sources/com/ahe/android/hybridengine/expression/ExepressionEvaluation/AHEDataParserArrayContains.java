package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserArrayContains extends AHEDataParserFind {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserFind, com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2071212139") ? (String) iSurgeon.surgeon$dispatch("-2071212139", new Object[]{this}) : "array_contains";
    }
}
