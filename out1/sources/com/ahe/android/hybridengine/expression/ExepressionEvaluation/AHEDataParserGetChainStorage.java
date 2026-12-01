package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.eventchain.f;
import com.ahe.android.hybridengine.expression.parser.AHEExpressionParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserGetChainStorage extends AHEExpressionParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-844420755") ? (String) iSurgeon.surgeon$dispatch("-844420755", new Object[]{this}) : "getChainStorage";
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEExpressionParser
    public Object getData(AHERuntimeContext aHERuntimeContext) {
        AKAbilityRuntimeContext aKAbilityRuntimeContextA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340287418")) {
            return iSurgeon.surgeon$dispatch("340287418", new Object[]{this, aHERuntimeContext});
        }
        f fVarX = aHERuntimeContext.x();
        if (fVarX == null || (aKAbilityRuntimeContextA = fVarX.a()) == null) {
            return null;
        }
        return aKAbilityRuntimeContextA.getChainStorage();
    }
}
