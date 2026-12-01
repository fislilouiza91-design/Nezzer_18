package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserArray_traverse.DX_PARSER_ARRAY_TRAVERSE)
public class AHEDataParserArray_traverse extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_ARRAY_TRAVERSE = -5457888150843747592L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719913072")) {
            return iSurgeon.surgeon$dispatch("1719913072", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0 && objArr.length == 3) {
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            if ((obj instanceof JSONArray) && (obj2 instanceof String) && (obj3 instanceof String)) {
                List list = (List) obj;
                for (int i = 0; i < list.size(); i++) {
                    Object obj4 = list.get(i);
                    if (obj4 instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) obj4;
                        if (jSONObject.containsKey(obj2) && ((String) obj3).equalsIgnoreCase(jSONObject.getString((String) obj2))) {
                            return obj4;
                        }
                    }
                }
            }
        }
        return null;
    }
}
