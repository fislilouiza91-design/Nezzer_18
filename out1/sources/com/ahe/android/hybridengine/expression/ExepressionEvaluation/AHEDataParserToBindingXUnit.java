package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o6.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserToBindingXUnit extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_TOBINDINGXUNIT = 6677129169796262308L;
    private static final String AP = "ap";
    private static final String NP = "np";

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        int iC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-117323490")) {
            return iSurgeon.surgeon$dispatch("-117323490", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null) {
            try {
                if (objArr.length == 1) {
                    Object obj = objArr[0];
                    if (obj instanceof Number) {
                        return Integer.valueOf(d.b(((Number) obj).floatValue(), AHEngine.p()));
                    }
                    if (!(obj instanceof String)) {
                        return 0;
                    }
                    String str = (String) obj;
                    if (str.endsWith(AP)) {
                        iC = d.b(Float.parseFloat(str.substring(0, str.length() - 2)), AHEngine.p());
                    } else {
                        if (!str.endsWith(NP)) {
                            return Integer.valueOf(d.b(Float.valueOf(str).floatValue(), AHEngine.p()));
                        }
                        iC = d.c(AHEngine.p(), Float.parseFloat(str.substring(0, str.length() - 2)));
                    }
                    return Integer.valueOf(iC);
                }
            } catch (Throwable unused) {
                return 0;
            }
        }
        return 0;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1320918781") ? (String) iSurgeon.surgeon$dispatch("-1320918781", new Object[]{this}) : "toBindingXUnit";
    }
}
