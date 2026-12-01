package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.service.utils.x;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserGetLanguage.DX_PARSER_GETLANGUAGE)
public class AHEDataParserGetLanguage extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_GETLANGUAGE = 1641399890883300463L;

    public static Locale getAppLocale() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1468713976") ? (Locale) iSurgeon.surgeon$dispatch("-1468713976", new Object[0]) : new Locale(LanguageUtil.getAppLanguage().split("_")[0]);
    }

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1854772130")) {
            return iSurgeon.surgeon$dispatch("-1854772130", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0) {
            String strValueOf = String.valueOf(objArr[0]);
            if (x.f(strValueOf)) {
                return new Locale(strValueOf).getDisplayLanguage(getAppLocale());
            }
        }
        return null;
    }
}
