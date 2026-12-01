package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserAHEVersionGreaterThanOrEqualTo extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_AHEVERSION_GREATERTHANOREQUALTO = 87712825513562832L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1183561093")) {
            return iSurgeon.surgeon$dispatch("1183561093", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length != 1) {
            return Boolean.FALSE;
        }
        if (!(objArr[0] instanceof String)) {
            return Boolean.FALSE;
        }
        String[] strArrSplit = "0.0.1".split("\\.");
        String[] strArrSplit2 = ((String) objArr[0]).split("\\.");
        if (strArrSplit.length == 4 && strArrSplit2.length == 4) {
            for (int i10 = 0; i10 < 4; i10++) {
                String str = strArrSplit[i10];
                String str2 = strArrSplit2[i10];
                if (i10 == 3) {
                    try {
                        if (str.contains("-")) {
                            str = str.split("-")[0];
                        }
                        if (str2.contains("-")) {
                            str2 = str2.split("-")[0];
                        }
                    } catch (Exception unused) {
                        return Boolean.FALSE;
                    }
                }
                int i11 = Integer.parseInt(str);
                int i12 = Integer.parseInt(str2);
                if (i12 > i11) {
                    return Boolean.TRUE;
                }
                if (i12 < i11) {
                    return Boolean.FALSE;
                }
                if (i10 == 3) {
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-614461636") ? (String) iSurgeon.surgeon$dispatch("-614461636", new Object[]{this}) : "AHEVersion_GreaterThanOrEqualTo";
    }
}
