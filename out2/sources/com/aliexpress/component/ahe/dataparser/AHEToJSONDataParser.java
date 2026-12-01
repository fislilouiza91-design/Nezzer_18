package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEToJSONDataParser.AHE_PARSER_TOJSON)
public class AHEToJSONDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_TOJSON = 10223885030080995L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29166341")) {
            return iSurgeon.surgeon$dispatch("29166341", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0 || (obj = objArr[0]) == null) {
            return null;
        }
        try {
            return obj instanceof String ? JSON.parse((String) obj) : JSON.parseObject(JSON.toJSONString(obj));
        } catch (Exception e) {
            l.d("AHEStrToJsonDataParser", e, new Object[0]);
            return null;
        }
    }
}
