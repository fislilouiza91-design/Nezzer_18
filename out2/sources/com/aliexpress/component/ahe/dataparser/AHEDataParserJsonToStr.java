package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserJsonToStr.DX_PARSER_JSONTOSTR)
public class AHEDataParserJsonToStr extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_JSONTOSTR = -2551082496972243265L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980444670")) {
            return iSurgeon.surgeon$dispatch("1980444670", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            if (objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof JSONObject) {
                    return ((JSONObject) obj).toJSONString();
                }
                if (obj instanceof JSONArray) {
                    return ((JSONArray) obj).toJSONString();
                }
            } else if (objArr.length == 2) {
                Object obj2 = objArr[0];
                if (obj2 instanceof JSONArray) {
                    int size = ((JSONArray) obj2).size();
                    String string = objArr[1].toString();
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < size; i++) {
                        if (i != 0) {
                            sb.append(string);
                        }
                        sb.append(((JSONArray) objArr[0]).get(i).toString());
                    }
                    return sb.toString();
                }
            }
        }
        return null;
    }
}
