package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserFind extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1759707127")) {
            return iSurgeon.surgeon$dispatch("1759707127", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length == 2) {
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            if (!(obj instanceof JSONArray)) {
                return null;
            }
            JSONArray jSONArray = (JSONArray) obj;
            if (obj2 instanceof Number) {
                for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                    try {
                        Object obj3 = jSONArray.get(i10);
                        if (obj3 instanceof Number) {
                            if (obj2 instanceof Long) {
                                if (Long.valueOf(((Number) obj3).longValue()).equals(obj2)) {
                                    return obj2;
                                }
                            } else if (Double.valueOf(((Number) obj3).doubleValue()).equals(obj2)) {
                                return obj2;
                            }
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
            }
            if (jSONArray.contains(obj2)) {
                return obj2;
            }
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1595291766") ? (String) iSurgeon.surgeon$dispatch("-1595291766", new Object[]{this}) : "array_find";
    }
}
