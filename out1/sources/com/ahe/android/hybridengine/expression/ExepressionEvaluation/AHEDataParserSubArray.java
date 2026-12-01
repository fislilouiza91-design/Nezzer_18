package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import n4.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserSubArray extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_SUB_ARRAY = -6848818898485245999L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        int i10;
        List<Object> listSubList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849841993")) {
            return iSurgeon.surgeon$dispatch("-1849841993", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length == 3) {
            try {
                Object obj = objArr[0];
                if (!(obj instanceof JSONArray)) {
                    return null;
                }
                JSONArray jSONArray = (JSONArray) obj;
                try {
                    int i11 = Integer.parseInt(objArr[1].toString());
                    int i12 = Integer.parseInt(objArr[2].toString());
                    int size = jSONArray.size();
                    if (size > 0 && i11 <= size && i11 >= 0 && (i10 = i12 + i11) <= jSONArray.size() && (listSubList = jSONArray.subList(i11, i10)) != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.addAll(listSubList);
                        return jSONArray2;
                    }
                } catch (NumberFormatException unused) {
                }
                return null;
            } catch (Exception e10) {
                a.b(e10);
            }
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "88516810") ? (String) iSurgeon.surgeon$dispatch("88516810", new Object[]{this}) : "sub_array";
    }
}
