package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import jc.a;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserJsonArrayToStr.DX_PARSER_JSONARRAYTOSTR)
public class AHEDataParserJsonArrayToStr extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_JSONARRAYTOSTR = 584218329777484227L;
    private final String TAG = "DXDataParserJsonArrayToStr";

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-78171837")) {
            return iSurgeon.surgeon$dispatch("-78171837", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0 && objArr.length == 1) {
            Object obj = objArr[0];
            if (obj instanceof JSONArray) {
                try {
                    return ((JSONArray) obj).toJSONString();
                } catch (Exception e) {
                    StringBuilder sbA = a.a("toJSONString error, ", e);
                    sbA.append(e.toString());
                    e.i("DXDataParserJsonArrayToStr", new Object[]{sbA.toString()});
                }
            }
        }
        return null;
    }
}
