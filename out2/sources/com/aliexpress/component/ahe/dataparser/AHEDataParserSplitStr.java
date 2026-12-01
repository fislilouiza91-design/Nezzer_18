package com.aliexpress.component.ahe.dataparser;

import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserSplitStr.DX_PARSER_SPLITSTR)
public class AHEDataParserSplitStr extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_SPLITSTR = 6469075587641551725L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788377649")) {
            return iSurgeon.surgeon$dispatch("788377649", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            try {
                if (objArr.length == 2) {
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    if ((obj instanceof String) && (obj2 instanceof String)) {
                        String str = (String) obj;
                        String str2 = (String) obj2;
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                            String[] strArrSplit = str.split(str2);
                            if (strArrSplit.length > 0) {
                                JSONArray jSONArray = new JSONArray();
                                for (String str3 : strArrSplit) {
                                    jSONArray.add(str3);
                                }
                                return jSONArray;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                l.d("DXDataParserSplitStr", th, new Object[0]);
            }
        }
        return null;
    }
}
