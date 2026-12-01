package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import android.text.TextUtils;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHECanIUseDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String AHE_API_TYPE = "api";
    public static final String AHE_ELEMENT_TYPE = "element";
    public static final long AHE_PARSER_CANIUSE = 4728577787786703471L;

    public static Object aheEvalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "695350228")) {
            return iSurgeon.surgeon$dispatch("695350228", new Object[]{objArr, aHERuntimeContext});
        }
        if (objArr == null || aHERuntimeContext == null || objArr.length == 0) {
            return Boolean.FALSE;
        }
        if (objArr.length != 3) {
            return Boolean.FALSE;
        }
        try {
            String string = objArr[0].toString();
            String string2 = objArr[1].toString();
            long j10 = Long.parseLong(objArr[2].toString());
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && j10 != 0) {
                if (AHE_API_TYPE.equals(string)) {
                    if (aHERuntimeContext.B(j10) != null) {
                        return Boolean.TRUE;
                    }
                    if (aHERuntimeContext.z() != null && aHERuntimeContext.z().get(j10) != null) {
                        return Boolean.TRUE;
                    }
                    if (aHERuntimeContext.P() != null && aHERuntimeContext.P().get(j10) != null) {
                        return Boolean.TRUE;
                    }
                    if (aHERuntimeContext.O() != null && aHERuntimeContext.O().get(j10) != null) {
                        return Boolean.TRUE;
                    }
                } else if (AHE_ELEMENT_TYPE.equals(string)) {
                    if (aHERuntimeContext.d0() != null && aHERuntimeContext.d0().get(j10) != null) {
                        return Boolean.TRUE;
                    }
                    if (aHERuntimeContext.c0() != null && aHERuntimeContext.c0().get(j10) != null) {
                        return Boolean.TRUE;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return Boolean.FALSE;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-39342108") ? iSurgeon.surgeon$dispatch("-39342108", new Object[]{this, objArr, aHERuntimeContext}) : aheEvalWithArgs(objArr, aHERuntimeContext);
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1191211907") ? (String) iSurgeon.surgeon$dispatch("-1191211907", new Object[]{this}) : "canIUse";
    }
}
