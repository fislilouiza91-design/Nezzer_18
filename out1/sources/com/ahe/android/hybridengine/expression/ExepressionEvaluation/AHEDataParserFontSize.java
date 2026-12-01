package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.e;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.monitor.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o6.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserFontSize extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_SIZEBYFACTOR = 7983029549530032097L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597343776")) {
            return iSurgeon.surgeon$dispatch("1597343776", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        if (e.c() && objArr.length == 1 && objArr[0] != null) {
            return Integer.valueOf(d.m(e.b(d.i(AHEngine.p(), 0, String.valueOf(objArr[0]))), AHEngine.p()));
        }
        c cVarB = c.b();
        if (objArr.length == 1) {
            Object obj3 = objArr[0];
            if (obj3 instanceof Number) {
                return cVarB.c((Double) obj3);
            }
        }
        if (objArr.length == 2) {
            Object obj4 = objArr[0];
            if (obj4 instanceof Number) {
                Object obj5 = objArr[1];
                if (obj5 instanceof Number) {
                    return cVarB.d((Double) obj4, (Double) obj5);
                }
            }
        }
        if (objArr.length == 5) {
            Object obj6 = objArr[0];
            if (obj6 instanceof Number) {
                Object obj7 = objArr[1];
                if (obj7 instanceof Number) {
                    Object obj8 = objArr[2];
                    if (obj8 instanceof Number) {
                        Object obj9 = objArr[3];
                        if (obj9 instanceof Number) {
                            Object obj10 = objArr[4];
                            if (obj10 instanceof Number) {
                                return cVarB.e((Double) obj6, (Double) obj7, (Double) obj8, (Double) obj9, (Double) obj10);
                            }
                        }
                    }
                }
            }
        }
        if (objArr.length == 1 && (obj2 = objArr[0]) != null) {
            return cVarB.f(String.valueOf(obj2));
        }
        if (objArr.length == 2 && (obj = objArr[0]) != null && objArr[1] != null) {
            return cVarB.g(String.valueOf(obj), String.valueOf(objArr[1]));
        }
        if (objArr.length == 5) {
            return cVarB.h(String.valueOf(objArr[0]), String.valueOf(objArr[1]), String.valueOf(objArr[2]), String.valueOf(objArr[3]), String.valueOf(objArr[4]));
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-416146751") ? (String) iSurgeon.surgeon$dispatch("-416146751", new Object[]{this}) : "sizeByFactor";
    }
}
