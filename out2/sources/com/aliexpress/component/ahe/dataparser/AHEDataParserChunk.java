package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserChunk.DX_PARSER_CHUNK)
public class AHEDataParserChunk extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_CHUNK = 17173172722398L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        List list;
        int size;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028263839")) {
            return iSurgeon.surgeon$dispatch("1028263839", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[0];
        if (!(obj instanceof List) || (size = (list = (List) obj).size()) <= 0) {
            return null;
        }
        if (objArr.length > 1) {
            Object obj2 = objArr[1];
            if ((obj2 instanceof String) || (obj2 instanceof Integer)) {
                try {
                    size = obj2 instanceof String ? Integer.parseInt((String) obj2) : ((Integer) obj2).intValue();
                } catch (Exception e) {
                    l.d("DXDataParserSubList", e, new Object[0]);
                }
            }
        }
        if (size >= list.size()) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.add(new JSONArray(list));
            return jSONArray;
        }
        JSONArray[] jSONArrayArr = new JSONArray[(int) Math.ceil(list.size() / size)];
        Arrays.fill(jSONArrayArr, (Object) null);
        for (int i = 0; i < list.size(); i++) {
            int i2 = i / size;
            if (jSONArrayArr[i2] == null) {
                jSONArrayArr[i2] = new JSONArray(size);
            }
            jSONArrayArr[i2].add(list.get(i));
        }
        JSONArray jSONArray2 = new JSONArray();
        Collections.addAll(jSONArray2, jSONArrayArr);
        return jSONArray2;
    }
}
