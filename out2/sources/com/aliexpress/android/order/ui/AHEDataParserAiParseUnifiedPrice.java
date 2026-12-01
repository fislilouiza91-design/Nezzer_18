package com.aliexpress.android.order.ui;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEDataParserAiParseUnifiedPrice extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_AIPARSEUNIFIEDPRICE = -1324950692013176433L;
    private static final String KEY_IS_USEFUL = "isUseful";
    private static final String KEY_PARSED_PRICE_EXPRESSION = "parsedPriceExpression";
    private static final String KEY_PRICE_STRUCTURE_CONFIG = "priceStructureConfig";

    private String asNonBlankString(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577256177")) {
            return (String) iSurgeon.surgeon$dispatch("577256177", new Object[]{this, obj});
        }
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        if (str.trim().isEmpty()) {
            return null;
        }
        return str;
    }

    private Map<String, Object> failureResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229605637")) {
            return (Map) iSurgeon.surgeon$dispatch("-1229605637", new Object[]{this});
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a(KEY_PRICE_STRUCTURE_CONFIG, InitSecurityBridge.BLANK_STRING, KEY_PARSED_PRICE_EXPRESSION, InitSecurityBridge.BLANK_STRING);
        mapA.put(KEY_IS_USEFUL, Boolean.FALSE);
        return mapA;
    }

    private String passthroughExpression(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754870869")) {
            return (String) iSurgeon.surgeon$dispatch("754870869", new Object[]{this, str});
        }
        String strTrim = str.trim();
        if (strTrim.contains("|")) {
            return strTrim;
        }
        return null;
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1704842317")) {
            return iSurgeon.surgeon$dispatch("-1704842317", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length < 2) {
            return failureResult();
        }
        try {
            String strAsNonBlankString = asNonBlankString(objArr[0]);
            if (strAsNonBlankString == null) {
                return failureResult();
            }
            String strAsNonBlankString2 = asNonBlankString(objArr[1]);
            if (strAsNonBlankString2 == null) {
                return failureResult();
            }
            String str = InitSecurityBridge.BLANK_STRING;
            if (objArr.length > 2) {
                Object obj = objArr[2];
                if (obj instanceof String) {
                    str = (String) obj;
                }
            }
            JSONObject jSONObjectA = z70.c.a();
            JSONObject jSONObject = jSONObjectA == null ? null : jSONObjectA.getJSONObject(strAsNonBlankString);
            if (jSONObject == null) {
                return failureResult();
            }
            if (!new vh0.d(jSONObject, str, strAsNonBlankString2).g()) {
                return failureResult();
            }
            String strPassthroughExpression = passthroughExpression(strAsNonBlankString2);
            if (strPassthroughExpression == null) {
                return failureResult();
            }
            HashMap map = new HashMap();
            map.put(KEY_PRICE_STRUCTURE_CONFIG, jSONObject);
            map.put(KEY_PARSED_PRICE_EXPRESSION, strPassthroughExpression);
            map.put(KEY_IS_USEFUL, Boolean.TRUE);
            return map;
        } catch (Exception e) {
            com.aliexpress.service.utils.l.c("AHEPriceParser", ah1.d.a(e, new StringBuilder("parse failed: ")), new Object[0]);
            return failureResult();
        }
    }
}
