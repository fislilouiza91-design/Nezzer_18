package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.MessageFormat;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserFormatText.DX_PARSER_FORMATTEXT)
public class AHEDataParserFormatText extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_FORMATTEXT = 3088147011728700728L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49563708")) {
            return iSurgeon.surgeon$dispatch("-49563708", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            try {
                Object obj = objArr[0];
                if (obj instanceof String) {
                    String str = (String) obj;
                    int length = objArr.length;
                    if (length <= 1) {
                        return str;
                    }
                    int i = length - 1;
                    Object[] objArr2 = new Object[i];
                    int i2 = 0;
                    while (i2 < i) {
                        int i3 = i2 + 1;
                        objArr2[i2] = objArr[i3];
                        i2 = i3;
                    }
                    return MessageFormat.format(str, objArr2);
                }
            } catch (Exception unused) {
                e.i("DXDataParserFormatText format exception", new Object[0]);
            }
        }
        return null;
    }
}
