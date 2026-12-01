package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import l4.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserDataParserNotFound extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_DATAPARSERNOTFOUND = 1583580654108865350L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481474408")) {
            return iSurgeon.surgeon$dispatch("-1481474408", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length != 1) {
            return Boolean.TRUE;
        }
        Object obj = objArr[0];
        if (!(obj instanceof String)) {
            return Boolean.TRUE;
        }
        try {
            if (a.a(Long.parseLong((String) obj), aHERuntimeContext) != null) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        } catch (Exception unused) {
            return Boolean.TRUE;
        }
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-617074359") ? (String) iSurgeon.surgeon$dispatch("-617074359", new Object[]{this}) : "dataParserNotFound";
    }
}
