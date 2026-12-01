package com.aliexpress.component.ahe.dataparser;

import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserArithmetic.DX_PARSER_ARITHMETIC)
public class AHEDataParserArithmetic extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_ARITHMETIC = 6519995374469121076L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508541598")) {
            return iSurgeon.surgeon$dispatch("1508541598", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0 || objArr.length != 3) {
            return null;
        }
        String strValueOf = String.valueOf(objArr[0]);
        String strValueOf2 = String.valueOf(objArr[1]);
        String strValueOf3 = String.valueOf(objArr[2]);
        if (TextUtils.isEmpty(strValueOf) || TextUtils.isEmpty(strValueOf3) || TextUtils.isEmpty(strValueOf2)) {
            if (TextUtils.isEmpty(strValueOf) && TextUtils.isEmpty(strValueOf3) && !TextUtils.isEmpty(strValueOf2) && strValueOf2.equals("/")) {
                return 1;
            }
            return null;
        }
        try {
            int i = Integer.parseInt(strValueOf);
            int i2 = Integer.parseInt(strValueOf3);
            if (strValueOf2.equals("+")) {
                return Integer.valueOf(i + i2);
            }
            if (strValueOf2.equals("-")) {
                return Integer.valueOf(i - i2);
            }
            if (strValueOf2.equals("*")) {
                return Integer.valueOf(i * i2);
            }
            if (strValueOf2.equals("/")) {
                if (i2 == 0) {
                    return 1;
                }
                return Double.valueOf(((double) i) / ((double) i2));
            }
            return null;
        } catch (Exception unused) {
        }
    }
}
