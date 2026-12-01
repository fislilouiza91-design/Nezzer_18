package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserResolveURI.AHE_PARSER_RESOLVE_URI)
public class AHEDataParserResolveURI extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_RESOLVE_URI = -1909728510926346116L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801072936")) {
            return iSurgeon.surgeon$dispatch("801072936", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length >= 2) {
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            if (obj != null && (obj instanceof String) && obj2 != null && (obj2 instanceof String)) {
                String str = (String) obj2;
                if ("encode".equals(str)) {
                    try {
                        return URLEncoder.encode((String) obj, "UTF-8");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if ("decode".equals(str)) {
                    try {
                        return URLDecoder.decode((String) obj, "UTF-8");
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        return null;
    }
}
