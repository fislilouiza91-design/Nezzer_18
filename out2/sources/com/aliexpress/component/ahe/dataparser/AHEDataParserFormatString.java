package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserFormatString.DX_PARSER_FORMATSTRING)
public class AHEDataParserFormatString extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_FORMATSTRING = 8475880035616283404L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1743824480")) {
            return iSurgeon.surgeon$dispatch("-1743824480", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length >= 7) {
            try {
                String string = objArr[0].toString();
                int i = Integer.parseInt(objArr[2].toString());
                String string2 = InitSecurityBridge.BLANK_STRING;
                if (string.length() > i) {
                    string2 = objArr[4].toString();
                    string = string.substring(0, Integer.parseInt(objArr[3].toString()));
                }
                StringBuilder sb = new StringBuilder();
                for (int length = string.length() - 1; length >= 0; length--) {
                    sb.insert(0, string.charAt(length));
                    int length2 = string.length() - length;
                    if (length2 != string.length() && length2 % 3 == 0) {
                        sb.insert(0, objArr[1]);
                    }
                }
                sb.insert(0, objArr[5]);
                sb.append(string2);
                sb.append(objArr[6]);
                return sb.toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
