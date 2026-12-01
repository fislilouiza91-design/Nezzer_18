package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import n4.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserToStr extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_TOSTR = 19624365692481L;
    private static final String DEFAULT_VALUE = "";

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        long jLongValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921287570")) {
            return iSurgeon.surgeon$dispatch("-1921287570", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null) {
            try {
                if (objArr.length != 0 && objArr.length <= 2) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        return obj;
                    }
                    if (objArr.length != 1 && !(obj instanceof Integer) && !(obj instanceof Long)) {
                        if (!(obj instanceof Number)) {
                            return obj instanceof JSONObject ? ((JSONObject) obj).toJSONString() : "";
                        }
                        Object obj2 = objArr[1];
                        if (obj2 instanceof Number) {
                            jLongValue = ((Number) obj2).longValue();
                        } else {
                            try {
                                jLongValue = Double.valueOf(obj2.toString()).longValue();
                            } catch (Throwable th2) {
                                a.b(th2);
                                jLongValue = 0;
                            }
                        }
                        if (jLongValue < 0) {
                            return obj.toString();
                        }
                        return String.format("%." + jLongValue + "f", Double.valueOf(((Number) obj).doubleValue()));
                    }
                    return obj.toString();
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1249710669") ? (String) iSurgeon.surgeon$dispatch("-1249710669", new Object[]{this}) : "toStr";
    }
}
