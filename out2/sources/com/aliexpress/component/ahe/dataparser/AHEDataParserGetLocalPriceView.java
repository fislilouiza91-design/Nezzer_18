package com.aliexpress.component.ahe.dataparser;

import com.ahe.android.annotation.DataParser;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.common.util.CurrencyConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@DataParser(id = AHEDataParserGetLocalPriceView.DX_PARSER_GETLOCALPRICEVIEW)
public class AHEDataParserGetLocalPriceView extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_PARSER_GETLOCALPRICEVIEW = 48319697295479242L;

    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527717581")) {
            return iSurgeon.surgeon$dispatch("-1527717581", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr == null || objArr.length == 0 || objArr.length > 1) {
            return null;
        }
        Object obj = objArr[0];
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        Amount amount = (Amount) JSON.toJavaObject((JSONObject) obj, Amount.class);
        return amount != null ? CurrencyConstants.getLocalPriceView(amount) : InitSecurityBridge.BLANK_STRING;
    }
}
