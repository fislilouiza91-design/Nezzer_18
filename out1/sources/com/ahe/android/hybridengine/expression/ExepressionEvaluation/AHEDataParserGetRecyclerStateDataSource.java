package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserGetRecyclerStateDataSource extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_GETRECYCLERSTATEDATASOURCE = 5890925234203956351L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        AHERootView aHERootViewT;
        AHEWidgetNode expandWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862738737")) {
            return iSurgeon.surgeon$dispatch("-1862738737", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length >= 1 && aHERuntimeContext != null) {
            Object obj = objArr[0];
            if ((obj instanceof String) && (aHERootViewT = aHERuntimeContext.T()) != null && (expandWidgetNode = aHERootViewT.getExpandWidgetNode()) != null) {
                AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = expandWidgetNode.queryWidgetNodeByUserId((String) obj);
                if (aHEWidgetNodeQueryWidgetNodeByUserId instanceof AHERecyclerLayout) {
                    return ((AHERecyclerLayout) aHEWidgetNodeQueryWidgetNodeByUserId).getDataSource();
                }
            }
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1842207666") ? (String) iSurgeon.surgeon$dispatch("1842207666", new Object[]{this}) : "getRecyclerStateDataSource";
    }
}
