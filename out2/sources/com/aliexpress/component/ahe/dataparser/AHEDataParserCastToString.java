package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserCastToString.DX_PARSER_CASTTOSTRING)
public class AHEDataParserCastToString extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_CASTTOSTRING = 8122288083457164785L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61235101")) {
            return iSurgeon.surgeon$dispatch("61235101", new Object[]{this, objArr, aHERuntimeContext});
        }
        return (objArr == null || objArr.length == 0 || (obj = objArr[0]) == null) ? InitSecurityBridge.BLANK_STRING : String.valueOf(obj);
    }
}
