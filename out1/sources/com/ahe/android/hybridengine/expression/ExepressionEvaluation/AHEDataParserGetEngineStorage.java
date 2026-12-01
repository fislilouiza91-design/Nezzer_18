package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.eventchain.g;
import com.ahe.android.hybridengine.expression.parser.AHEExpressionParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKAbilityEngine;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserGetEngineStorage extends AHEExpressionParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-859943180") ? (String) iSurgeon.surgeon$dispatch("-859943180", new Object[]{this}) : "getEngineStorage";
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEExpressionParser
    public Object getData(AHERuntimeContext aHERuntimeContext) {
        AHEngine aHEngineE;
        g gVarQ;
        AKAbilityEngine aKAbilityEngineJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1481175699")) {
            return iSurgeon.surgeon$dispatch("1481175699", new Object[]{this, aHERuntimeContext});
        }
        com.ahe.android.hybridengine.g gVarV = aHERuntimeContext.v();
        if (gVarV == null || (aHEngineE = gVarV.e()) == null || (gVarQ = aHEngineE.q()) == null || (aKAbilityEngineJ = gVarQ.j()) == null) {
            return null;
        }
        return aKAbilityEngineJ.getEngineStorage();
    }
}
