package com.aliexpress.component.ahe.dataparser;

import android.text.TextUtils;
import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import vf0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserAeABTest.DX_PARSER_AEABTEST)
public class AHEDataParserAeABTest extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_AEABTEST = 1155633484967886577L;

    public static Object aheEvalWitchArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Variation variation;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149219322")) {
            return iSurgeon.surgeon$dispatch("-149219322", new Object[]{objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0 || objArr.length < 4) {
            return null;
        }
        String string = objArr[0].toString();
        String string2 = objArr[1].toString();
        String string3 = objArr[2].toString();
        String string4 = objArr[3].toString();
        VariationSet variationSetB = c.d().b(string, string2);
        return (variationSetB == null || (variation = variationSetB.getVariation(string3)) == null || TextUtils.isEmpty(variation.getValueAsString(string4))) ? string4 : variation.getValueAsString(string4);
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "903781233") ? iSurgeon.surgeon$dispatch("903781233", new Object[]{this, objArr, aHERuntimeContext}) : aheEvalWitchArgs(objArr, aHERuntimeContext);
    }
}
