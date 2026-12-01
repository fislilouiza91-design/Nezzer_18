package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserArrayGet extends AHEDataParserGet {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserGet, com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323875570") ? (String) iSurgeon.surgeon$dispatch("-1323875570", new Object[]{this}) : "array_get";
    }
}
