package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserRecyclerDataIndex extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_RECYCLERDATAINDEX = -1158194156417975076L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696791355")) {
            return iSurgeon.surgeon$dispatch("1696791355", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (aHERuntimeContext == null || aHERuntimeContext.b0() == null) {
            return -1;
        }
        AHEWidgetNode aHEWidgetNodeB0 = aHERuntimeContext.b0();
        AHEWidgetNode parentWidget = aHEWidgetNodeB0;
        while (parentWidget.getParentWidget() != null) {
            parentWidget = parentWidget.getParentWidget();
            if (parentWidget instanceof AHERecyclerLayout) {
                return Integer.valueOf(((AHERecyclerLayout) parentWidget).getDataIndex(aHEWidgetNodeB0));
            }
        }
        return -1;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1074968006") ? (String) iSurgeon.surgeon$dispatch("1074968006", new Object[]{this}) : "recyclerDataIndex";
    }
}
