package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserFilterArrayByKey.DX_PARSER_FILTERARRAYBYKEY)
public class AHEDataParserFilterArrayByKey extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_FILTERARRAYBYKEY = -4148323190218588807L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836316255")) {
            return iSurgeon.surgeon$dispatch("-836316255", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            try {
                JSONArray jSONArray = (JSONArray) objArr[0];
                String str = (String) objArr[1];
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < jSONArray.size(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject.containsKey(str)) {
                        jSONArray2.add(jSONObject);
                    }
                }
                return jSONArray2;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
