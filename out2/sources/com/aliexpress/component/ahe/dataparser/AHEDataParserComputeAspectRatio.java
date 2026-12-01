package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserComputeAspectRatio.DX_PARSER_COMPUTEASPECTRATIO)
public class AHEDataParserComputeAspectRatio extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_COMPUTEASPECTRATIO = 1553767659451593582L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172796244")) {
            return iSurgeon.surgeon$dispatch("-1172796244", new Object[]{this, objArr, aHERuntimeContext});
        }
        double dIntValue = 1.0d;
        if (objArr == null || objArr.length == 0) {
            return Double.valueOf(1.0d);
        }
        if (objArr.length < 2) {
            return Double.valueOf(1.0d);
        }
        try {
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                dIntValue = ((double) ((Integer) obj).intValue()) / ((double) ((Integer) obj2).intValue());
                return Double.valueOf(dIntValue);
            }
            return Double.valueOf(1.0d);
        } catch (Exception unused) {
        }
    }
}
