package com.aliexpress.android.aehome.widget.dataparser;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import x40.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEDataParserFtgRead extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_FTGREAD = 4842830693126830788L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74791558")) {
            return iSurgeon.surgeon$dispatch("-74791558", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length < 4) {
            return Boolean.FALSE;
        }
        try {
            String str = (String) objArr[0];
            String str2 = (String) objArr[1];
            String str3 = (String) objArr[2];
            String str4 = (String) objArr[3];
            String str5 = str2 + "_showTime_" + str;
            String str6 = str2 + "_showCount_" + str;
            f fVar = f.d;
            if (System.currentTimeMillis() - fVar.e(str5, 0L) >= ((long) Integer.parseInt(str3)) * 3600000) {
                return Boolean.TRUE;
            }
            if (fVar.d(str6, 0) >= Integer.parseInt(str4)) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }
}
