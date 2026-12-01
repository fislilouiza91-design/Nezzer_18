package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataGetDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_DATA_GET_PARSER = 4765750794598135617L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "768114982")) {
            return iSurgeon.surgeon$dispatch("768114982", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length >= 2) {
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            try {
                if (obj instanceof JSONObject) {
                    return ((JSONObject) obj).get(obj2.toString());
                }
                if (obj instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) obj;
                    if (obj2 instanceof String) {
                        int i10 = Integer.parseInt((String) obj2);
                        if (i10 >= 0 && i10 < jSONArray.size()) {
                            return jSONArray.get(i10);
                        }
                    } else if ((obj2 instanceof Integer) && (iIntValue = ((Integer) obj2).intValue()) >= 0 && iIntValue < jSONArray.size()) {
                        return jSONArray.get(iIntValue);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }
}
