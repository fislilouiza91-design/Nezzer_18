package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserCreateJson.DX_PARSER_CREATEJSON)
public class AHEDataParserCreateJson extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_CREATEJSON = -6870660928417569000L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254630276")) {
            return iSurgeon.surgeon$dispatch("254630276", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        try {
            Object obj = objArr[0];
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : new JSONObject();
            if (objArr.length % 2 != 1) {
                return objArr[0];
            }
            for (int i = 1; i < objArr.length; i++) {
                if (i % 2 != 0) {
                    String[] strArrSplit = objArr[i].toString().split(",");
                    JSONObject jSONObject2 = jSONObject;
                    for (int i2 = 0; i2 < strArrSplit.length - 1; i2++) {
                        if (!jSONObject2.containsKey(strArrSplit[i2])) {
                            jSONObject2.put(strArrSplit[i2], new JSONObject());
                        }
                        jSONObject2 = jSONObject2.getJSONObject(strArrSplit[i2]);
                    }
                    jSONObject2.put(strArrSplit[strArrSplit.length - 1], objArr[i + 1]);
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return objArr[0];
        }
    }
}
