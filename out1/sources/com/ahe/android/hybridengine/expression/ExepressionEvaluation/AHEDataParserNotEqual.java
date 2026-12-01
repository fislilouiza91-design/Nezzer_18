package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserNotEqual extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_NOTEQUAL = 4995563293267863121L;
    public static final Object DEFAULT_VALUE = null;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301134735")) {
            return iSurgeon.surgeon$dispatch("301134735", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null) {
            try {
                if (objArr.length == 2) {
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    if (obj == null && obj2 == null) {
                        return Boolean.FALSE;
                    }
                    if (obj != null && obj2 != null) {
                        if (obj.getClass().equals(obj2.getClass())) {
                            return Boolean.valueOf(!obj.equals(obj2));
                        }
                        return ((obj instanceof Number) && (obj2 instanceof Number)) ? Boolean.valueOf(!o.a((Number) obj, (Number) obj2)) : Boolean.valueOf(!obj.equals(obj2));
                    }
                    return Boolean.TRUE;
                }
            } catch (Throwable unused) {
                return DEFAULT_VALUE;
            }
        }
        return DEFAULT_VALUE;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1628785906") ? (String) iSurgeon.surgeon$dispatch("1628785906", new Object[]{this}) : "notEqual";
    }
}
