package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserIndexOfValues extends AHEDataParserIndexOf {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserIndexOf, com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-532958776") ? (String) iSurgeon.surgeon$dispatch("-532958776", new Object[]{this}) : "index_of_value";
    }

    @Override // com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserIndexOf
    public int indexOf(JSONArray jSONArray, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-937363979")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-937363979", new Object[]{this, jSONArray, obj})).intValue();
        }
        int size = jSONArray.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (jSONArray.get(i12).equals(obj)) {
                return i12;
            }
        }
        return -1;
    }
}
