package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.eventchain.g;
import com.ahe.android.hybridengine.eventchain.j;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKIAbilityCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserAbilityHub extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_ABILITYHUB = -8392059985777200873L;

    public class a implements AKIAbilityCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void callback(String str, AKAbilityExecuteResult aKAbilityExecuteResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-68945548")) {
                iSurgeon.surgeon$dispatch("-68945548", new Object[]{this, str, aKAbilityExecuteResult});
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        AHEngine aHEngineE;
        g gVarQ;
        AKAbilityEngine aKAbilityEngineJ;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542548741")) {
            return iSurgeon.surgeon$dispatch("1542548741", new Object[]{this, objArr, aHERuntimeContext});
        }
        JSONObject jSONObject2 = new JSONObject(0);
        com.ahe.android.hybridengine.g gVarV = aHERuntimeContext.v();
        if (gVarV != null && (aHEngineE = gVarV.e()) != null && (gVarQ = aHEngineE.q()) != null && (aKAbilityEngineJ = gVarQ.j()) != null && objArr != null && objArr.length >= 1) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                String str = (String) obj;
                if (objArr.length > 1) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof JSONObject) {
                        jSONObject = (JSONObject) obj2;
                    } else {
                        jSONObject = new JSONObject(0);
                    }
                } else {
                    jSONObject = new JSONObject(0);
                }
                JSONObject jSONObject3 = new JSONObject(2);
                jSONObject3.put("type", (Object) str);
                jSONObject3.put("params", (Object) jSONObject);
                j jVar = new j();
                jVar.setContext(aHERuntimeContext.q());
                jVar.setView(aHERuntimeContext.K());
                jVar.setAbilityEngine(aKAbilityEngineJ);
                jVar.a(aHERuntimeContext.T());
                jVar.b(aHERuntimeContext.b0());
                AKAbilityExecuteResult aKAbilityExecuteResultExecuteAbility = aKAbilityEngineJ.executeAbility(jSONObject3, jVar, new a());
                if (aKAbilityExecuteResultExecuteAbility instanceof AKAbilityFinishedResult) {
                    return aKAbilityExecuteResultExecuteAbility.getResult();
                }
            }
        }
        return jSONObject2;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-666294340") ? (String) iSurgeon.surgeon$dispatch("-666294340", new Object[]{this}) : "abilityHub";
    }
}
