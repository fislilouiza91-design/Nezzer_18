package com.aliexpress.android.aehome.widget.dataparser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import x40.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class HomeAHEDataParserOrange extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_HOMEORANGE = 6985572847824393743L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-45955140")) {
            return iSurgeon.surgeon$dispatch("-45955140", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length < 1) {
            return Boolean.FALSE;
        }
        try {
            return Boolean.valueOf(c.a.j((String) objArr[0], "true".equals(objArr.length > 1 ? (String) objArr[1] : "false"), "true".equals(objArr.length > 2 ? (String) objArr[2] : "false")));
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }
}
