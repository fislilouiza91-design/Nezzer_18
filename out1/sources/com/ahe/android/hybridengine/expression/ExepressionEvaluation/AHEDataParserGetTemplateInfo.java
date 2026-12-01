package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import a50.a;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserGetTemplateInfo extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_GETTEMPLATEINFO = -4081992190257812457L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        AHETemplateItem aHETemplateItemK;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280711654")) {
            return iSurgeon.surgeon$dispatch("280711654", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (aHERuntimeContext == null || (aHETemplateItemK = aHERuntimeContext.k()) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(WVPluginManager.KEY_NAME, (Object) aHETemplateItemK.name);
        jSONObject.put("version", (Object) a.d(new StringBuilder(), aHETemplateItemK.version, CodeInputView.EMPTY_TEXT));
        jSONObject.put("url", (Object) aHETemplateItemK.templateUrl);
        return (objArr == null || objArr.length != 1) ? jSONObject : jSONObject.get(String.valueOf(objArr[0]));
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "826704699") ? (String) iSurgeon.surgeon$dispatch("826704699", new Object[]{this}) : "getTemplateInfo";
    }
}
