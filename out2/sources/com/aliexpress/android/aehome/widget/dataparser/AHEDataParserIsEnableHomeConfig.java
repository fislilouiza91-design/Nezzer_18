package com.aliexpress.android.aehome.widget.dataparser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import x40.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEDataParserIsEnableHomeConfig extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_ISENABLEHOMECONFIG = -484478267232583404L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15566909")) {
            return iSurgeon.surgeon$dispatch("15566909", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length < 3) {
            return Boolean.FALSE;
        }
        try {
            String str2 = (String) objArr[0];
            String str3 = (String) objArr[1];
            boolean zEquals = objArr[2].toString().equals("true");
            int iHashCode = str2.hashCode();
            if (iHashCode != -1052618729) {
                if (iHashCode == -1008851410) {
                    str = "orange";
                } else if (iHashCode == 102088) {
                    str = "gab";
                }
                str2.equals(str);
            } else if (str2.equals("native") && str3.equals("downgradePrice")) {
                return Boolean.valueOf(d.a.i());
            }
            return Boolean.valueOf(zEquals);
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }
}
