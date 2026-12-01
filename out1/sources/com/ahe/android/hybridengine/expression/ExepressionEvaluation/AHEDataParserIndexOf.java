package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserIndexOf extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        int iIndexOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610147525")) {
            return iSurgeon.surgeon$dispatch("-610147525", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length != 2) {
            return null;
        }
        Object obj = objArr[0];
        if ((obj instanceof JSONArray) && (iIndexOf = indexOf((JSONArray) obj, objArr[1])) != -1) {
            return String.valueOf(iIndexOf);
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2029335098") ? (String) iSurgeon.surgeon$dispatch("-2029335098", new Object[]{this}) : "index_of";
    }

    public int indexOf(JSONArray jSONArray, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307582605")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1307582605", new Object[]{this, jSONArray, obj})).intValue();
        }
        int size = jSONArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (jSONArray.get(i10) == obj) {
                return i10;
            }
        }
        return -1;
    }
}
