package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEStrToJsonDataParser.DX_PARSER_STRTOJSON)
public class AHEStrToJsonDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_STRTOJSON = -7400105098019613249L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754859226")) {
            return iSurgeon.surgeon$dispatch("-754859226", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                try {
                    Object obj2 = JSON.parse((String) obj);
                    if (objArr.length == 1) {
                        return obj2;
                    }
                    if (obj2 instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) obj2;
                        Object obj3 = null;
                        for (int i = 1; i < objArr.length; i++) {
                            Object obj4 = objArr[i];
                            if (!(obj4 instanceof String)) {
                                break;
                            }
                            obj3 = jSONObject.get(obj4);
                            if (!(obj3 instanceof JSONObject)) {
                                break;
                            }
                            jSONObject = (JSONObject) obj3;
                        }
                        return obj3;
                    }
                } catch (Exception e) {
                    l.d("DXStrToJsonDataParser", e, new Object[0]);
                }
            }
        }
        return null;
    }
}
