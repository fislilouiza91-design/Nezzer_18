package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.s;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserTypeConversion.DX_PARSER_TYPECONVERSION)
public class AHEDataParserTypeConversion extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_TYPECONVERSION = -218647012472942602L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416358424")) {
            return iSurgeon.surgeon$dispatch("1416358424", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length < 2) {
            return null;
        }
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        if (strValueOf2.equalsIgnoreCase("double")) {
            try {
                return Double.valueOf(Double.parseDouble(strValueOf));
            } catch (Exception unused) {
                return 0;
            }
        }
        if (strValueOf2.equalsIgnoreCase("int")) {
            if (s.a(strValueOf)) {
                return Integer.valueOf(Integer.parseInt(strValueOf));
            }
            return 0;
        }
        if (strValueOf2.equalsIgnoreCase("float")) {
            if (s.a(strValueOf)) {
                return Float.valueOf(Float.parseFloat(strValueOf));
            }
            return 0;
        }
        if (strValueOf2.equalsIgnoreCase("jsonobject")) {
            if (obj instanceof HashMap) {
                JSONObject jSONObject = new JSONObject();
                HashMap map = (HashMap) obj;
                for (Object obj3 : map.keySet()) {
                    if (obj3 instanceof String) {
                        jSONObject.put((String) obj3, map.get(obj3));
                    }
                }
                return jSONObject;
            }
            if (obj instanceof String) {
                return JSON.parseObject((String) obj);
            }
        } else if (strValueOf2.equalsIgnoreCase("jsonarray")) {
            if (obj instanceof List) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.addAll((List) obj);
                return jSONArray;
            }
            if (obj instanceof String) {
                return JSON.parse((String) obj);
            }
        } else {
            if (!strValueOf2.equalsIgnoreCase("char")) {
                return strValueOf;
            }
            if (s.a(strValueOf)) {
                return String.valueOf((char) Integer.parseInt(strValueOf));
            }
        }
        return obj;
    }
}
