package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import android.text.TextUtils;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import m4.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserQueryRecyclerCellIndexByUserId extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_QUERYRECYCLERCELLINDEXBYUSERID = 2161714594209669644L;

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836268918")) {
            return iSurgeon.surgeon$dispatch("-1836268918", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (aHERuntimeContext == null || aHERuntimeContext.b0() == null) {
            return -1;
        }
        if (objArr == null || objArr.length != 2) {
            return -2;
        }
        Object obj = objArr[0];
        if (obj == null) {
            return -20;
        }
        if (objArr[1] == null) {
            return -21;
        }
        String string = obj.toString();
        if (TextUtils.isEmpty(string)) {
            return -3;
        }
        AHERootView aHERootViewT = aHERuntimeContext.T();
        if (aHERootViewT == null) {
            return -4;
        }
        AHEWidgetNode expandWidgetNode = aHERootViewT.getExpandWidgetNode();
        if (expandWidgetNode == null) {
            return -5;
        }
        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = a.B(expandWidgetNode.getAHERuntimeContext()) ? expandWidgetNode.queryWidgetNodeByUserId(string) : expandWidgetNode.queryWTByUserId(string);
        if (!(aHEWidgetNodeQueryWidgetNodeByUserId instanceof AHERecyclerLayout)) {
            return -7;
        }
        String string2 = objArr[1].toString();
        if (TextUtils.isEmpty(string2)) {
            return -8;
        }
        int cellIndexByTemplateUserId = ((AHERecyclerLayout) aHEWidgetNodeQueryWidgetNodeByUserId).getCellIndexByTemplateUserId(string2);
        if (cellIndexByTemplateUserId < 0) {
            return -9;
        }
        return Integer.valueOf(cellIndexByTemplateUserId);
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "845053975") ? (String) iSurgeon.surgeon$dispatch("845053975", new Object[]{this}) : "queryRecyclerCellIndexByUserId";
    }
}
