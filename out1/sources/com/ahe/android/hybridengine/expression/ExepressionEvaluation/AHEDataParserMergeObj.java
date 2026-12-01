package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import b5.a;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserMergeObj extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_MERGEOBJ = 4689616238216008755L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-402576175")) {
            return iSurgeon.surgeon$dispatch("-402576175", new Object[]{this, objArr, aHERuntimeContext});
        }
        JSONObject jSONObject = new JSONObject();
        if (objArr == null || objArr.length == 0) {
            a.f("AHEDataParserMergeObj", "operationList 键值对数量不符合规范");
            return null;
        }
        for (Object obj : objArr) {
            if (obj instanceof JSONObject) {
                jSONObject.putAll((JSONObject) obj);
            }
        }
        return jSONObject;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1783194736") ? (String) iSurgeon.surgeon$dispatch("1783194736", new Object[]{this}) : "mergeObj";
    }
}
