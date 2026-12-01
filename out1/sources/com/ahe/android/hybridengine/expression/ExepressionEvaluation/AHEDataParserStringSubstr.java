package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o4.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserStringSubstr extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1821186542")) {
            return iSurgeon.surgeon$dispatch("1821186542", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length > 3 || objArr.length < 2) {
            return null;
        }
        Object obj = objArr[0];
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        Object obj2 = objArr[1];
        if (!(obj2 instanceof String)) {
            return null;
        }
        int iF = o.f((String) obj2);
        if (objArr.length != 3) {
            if (1 + iF > str.length()) {
                return CodeInputView.EMPTY_TEXT;
            }
            return str.substring(iF >= 0 ? iF : 0);
        }
        Object obj3 = objArr[2];
        if (!(obj3 instanceof String)) {
            return null;
        }
        int iF2 = o.f((String) obj3);
        if (iF2 < 0 || iF + 1 > str.length()) {
            return CodeInputView.EMPTY_TEXT;
        }
        int i10 = iF >= 0 ? iF : 0;
        int i11 = iF2 + i10;
        return i11 + (-1) < str.length() ? str.substring(i10, i11) : i11 > str.length() ? str.substring(i10) : null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1394023987") ? (String) iSurgeon.surgeon$dispatch("1394023987", new Object[]{this}) : "substr";
    }
}
