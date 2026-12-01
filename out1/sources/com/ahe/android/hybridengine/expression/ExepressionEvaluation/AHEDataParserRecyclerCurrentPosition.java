package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserRecyclerCurrentPosition extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_DATA_PARSER_RECYCLER_CURRENT_POSITION = -4732527849534416472L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        AHEWidgetNode expandWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1243061825")) {
            return iSurgeon.surgeon$dispatch("1243061825", new Object[]{this, objArr, aHERuntimeContext});
        }
        int scrollPosition = -1;
        if (objArr == null || objArr.length < 2 || aHERuntimeContext == null) {
            return -1;
        }
        Object obj = objArr[1];
        if (obj instanceof String) {
            String str = (String) obj;
            AHERootView aHERootViewT = aHERuntimeContext.T();
            if (aHERootViewT != null && (expandWidgetNode = aHERootViewT.getExpandWidgetNode()) != null) {
                AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = expandWidgetNode.queryWidgetNodeByUserId(str);
                if (aHEWidgetNodeQueryWidgetNodeByUserId instanceof AHERecyclerLayout) {
                    scrollPosition = ((AHERecyclerLayout) aHEWidgetNodeQueryWidgetNodeByUserId).getScrollPosition();
                }
            }
        }
        return Integer.valueOf(scrollPosition);
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "655408384") ? (String) iSurgeon.surgeon$dispatch("655408384", new Object[]{this}) : "recyclerCurrentPosition";
    }
}
