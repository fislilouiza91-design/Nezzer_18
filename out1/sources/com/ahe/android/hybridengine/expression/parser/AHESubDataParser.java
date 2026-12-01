package com.ahe.android.hybridengine.expression.parser;

import b5.a;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHESubDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String DELIMITER = " .[]";

    private Object getValue(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1124859355")) {
            return iSurgeon.surgeon$dispatch("1124859355", new Object[]{this, obj, str});
        }
        if (obj != null && str != null) {
            if (obj instanceof JSONObject) {
                return ((JSONObject) obj).get(str);
            }
            if (obj instanceof JSONArray) {
                try {
                    return ((JSONArray) obj).get(Integer.parseInt(str));
                } catch (Exception unused) {
                    a.p("AHEExpressionParser list index is not number");
                }
            }
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-274715294")) {
            return iSurgeon.surgeon$dispatch("-274715294", new Object[]{this, objArr, aHERuntimeContext});
        }
        Object objX = aHERuntimeContext.X();
        if (objArr != null && objArr.length != 0) {
            if (objArr.length > 1) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer((String) obj, DELIMITER, false);
            while (stringTokenizer.hasMoreTokens()) {
                objX = getValue(objX, stringTokenizer.nextToken());
            }
        }
        return objX;
    }
}
