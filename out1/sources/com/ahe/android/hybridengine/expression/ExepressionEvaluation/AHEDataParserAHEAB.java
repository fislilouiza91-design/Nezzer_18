package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import b5.a;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.j;
import com.ahe.android.hybridengine.widget.s;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserAHEAB extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_AHEAB = 33582044307L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576536059")) {
            return iSurgeon.surgeon$dispatch("-1576536059", new Object[]{this, objArr, aHERuntimeContext});
        }
        JSONObject jSONObject = new JSONObject();
        if (objArr != null && objArr.length > 1) {
            objArr[0].toString();
            objArr[1].toString();
            s sVarA = j.a();
            if (sVarA != null) {
                try {
                    jSONObject.putAll(sVarA.a());
                    return jSONObject;
                } catch (Throwable th2) {
                    a.f("AHEDataParserAHEAB", i.a.a(th2, new StringBuilder("获取ABTest信息错误: \n")));
                }
            }
        }
        return jSONObject;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "684375228") ? (String) iSurgeon.surgeon$dispatch("684375228", new Object[]{this}) : "AHEAB";
    }
}
