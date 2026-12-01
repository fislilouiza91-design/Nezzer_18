package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import android.text.TextUtils;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import m4.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserOrange extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_DATA_PARSER_ORANGE = 2060908603279329344L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        b bVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083447074")) {
            return iSurgeon.surgeon$dispatch("1083447074", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length < 2 || !(objArr[0] instanceof String) || !(objArr[1] instanceof String) || (bVarB = j.b()) == null) {
            return null;
        }
        String str = (String) objArr[0];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = (String) objArr[1];
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        Object obj = objArr.length >= 3 ? objArr[2] : null;
        return bVarB.getConfig(str, str2, obj != null ? obj.toString() : null);
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-373095297") ? (String) iSurgeon.surgeon$dispatch("-373095297", new Object[]{this}) : "AHEOrange";
    }
}
