package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserAeMergeDic.AHE_PARSER_AEMERGEDIC)
public class AHEDataParserAeMergeDic extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_AEMERGEDIC = -2769365127186634800L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371248094")) {
            return iSurgeon.surgeon$dispatch("371248094", new Object[]{this, objArr, aHERuntimeContext});
        }
        JSONObject jSONObject = null;
        if (objArr != null && objArr.length >= 2) {
            if (objArr[0] == null && objArr[1] == null) {
                return null;
            }
            jSONObject = new JSONObject();
            Object obj = objArr[0];
            if (obj != null && (obj instanceof JSONObject)) {
                jSONObject.putAll((JSONObject) obj);
            }
            Object obj2 = objArr[1];
            if (obj2 != null && (obj2 instanceof JSONObject)) {
                jSONObject.putAll((JSONObject) obj2);
            }
        }
        return jSONObject;
    }
}
