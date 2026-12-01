package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.aidc.immortal.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserAeGetSp.DX_PARSER_AEGETSP)
public class AHEDataParserAeGetSp extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_AEGETSP = 4654795051015426224L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982221763")) {
            return iSurgeon.surgeon$dispatch("-982221763", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length < 2) {
            return null;
        }
        String string = objArr[0].toString();
        String string2 = objArr[1].toString();
        if (!string.startsWith("dx_sp_")) {
            string = "dx_sp_".concat(string);
        }
        return a.a.getSharedPreferences("dx_sp_key", 0).getString(string, string2);
    }
}
