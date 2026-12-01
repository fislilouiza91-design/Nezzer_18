package com.aliexpress.component.ahe.dataparser;

import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserAeSplitByChar.DX_PARSER_AESPLITBYCHAR)
public class AHEDataParserAeSplitByChar extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_AESPLITBYCHAR = -1674389540888388072L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313350793")) {
            return iSurgeon.surgeon$dispatch("1313350793", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0 || objArr.length < 3) {
            return null;
        }
        String string = objArr[0].toString();
        String string2 = objArr[1].toString();
        String string3 = objArr[2].toString();
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            try {
                return string.split(string2)[Integer.parseInt(string3)];
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
