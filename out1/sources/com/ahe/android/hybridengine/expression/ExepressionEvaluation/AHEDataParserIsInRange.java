package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserIsInRange extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_ISINRANGE = -6132441385507988087L;

    private float convertToFloat(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-218541890")) {
            return ((Float) iSurgeon.surgeon$dispatch("-218541890", new Object[]{this, obj})).floatValue();
        }
        if (obj == null) {
            return Float.MIN_VALUE;
        }
        String strValueOf = String.valueOf(obj);
        if (s.a(strValueOf)) {
            return Float.parseFloat(strValueOf);
        }
        return Float.MIN_VALUE;
    }

    private boolean isParamValid(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899984611")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1899984611", new Object[]{this, Float.valueOf(f10)})).booleanValue();
        }
        return f10 != Float.MIN_VALUE;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681458282")) {
            return iSurgeon.surgeon$dispatch("-1681458282", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length < 3) {
            return Boolean.FALSE;
        }
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object obj3 = objArr[2];
        float fConvertToFloat = convertToFloat(obj);
        float fConvertToFloat2 = convertToFloat(obj2);
        float fConvertToFloat3 = convertToFloat(obj3);
        if (isParamValid(fConvertToFloat) && isParamValid(fConvertToFloat2) && isParamValid(fConvertToFloat3)) {
            return Boolean.valueOf(fConvertToFloat >= fConvertToFloat2 && fConvertToFloat <= fConvertToFloat3);
        }
        return Boolean.FALSE;
    }
}
