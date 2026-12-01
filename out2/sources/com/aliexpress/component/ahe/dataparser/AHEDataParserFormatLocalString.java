package com.aliexpress.component.ahe.dataparser;

import androidx.core.os.l;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserFormatLocalString.DX_PARSER_FORMATLOCALSTRING)
public class AHEDataParserFormatLocalString extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_FORMATLOCALSTRING = 6436464268945883388L;

    public static String formatWithString(String str, Object[] objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1831550460")) {
            return (String) iSurgeon.surgeon$dispatch("1831550460", new Object[]{str, objArr});
        }
        for (int i = 0; i < objArr.length; i++) {
            if (objArr[i] != null) {
                str = str.replace(l.c(i, "$(", ")"), objArr[i].toString());
            }
        }
        return str;
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238175015")) {
            return iSurgeon.surgeon$dispatch("238175015", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                return formatWithString((String) obj, Arrays.copyOfRange(objArr, 1, objArr.length));
            }
        }
        return null;
    }
}
