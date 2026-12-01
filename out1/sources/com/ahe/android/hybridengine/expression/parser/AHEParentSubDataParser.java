package com.ahe.android.hybridengine.expression.parser;

import b5.a;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEParentSubDataParser extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_PARENTSUBDATA = -1943779674642760869L;
    private static final String DELIMITER = " .[]";

    private Object getParentData(AHERuntimeContext aHERuntimeContext) {
        AHEWidgetNode aHEWidgetNodeB0;
        AHEWidgetNode parentWidget;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274022084")) {
            return iSurgeon.surgeon$dispatch("-1274022084", new Object[]{this, aHERuntimeContext});
        }
        if (aHERuntimeContext == null || (aHEWidgetNodeB0 = aHERuntimeContext.b0()) == null || (parentWidget = aHEWidgetNodeB0.getParentWidget()) == null) {
            return null;
        }
        AHELayout aHELayout = (AHELayout) parentWidget;
        return aHELayout.isHandleListData() ? aHELayout.getAHERuntimeContext().X() : getParentData(aHELayout.getAHERuntimeContext());
    }

    private Object getValue(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691313297")) {
            return iSurgeon.surgeon$dispatch("1691313297", new Object[]{this, obj, str});
        }
        if (obj != null && str != null) {
            if (obj instanceof JSONObject) {
                return ((JSONObject) obj).get(str);
            }
            if (obj instanceof JSONArray) {
                try {
                    return ((JSONArray) obj).get(Integer.parseInt(str));
                } catch (Exception unused) {
                    a.p("AHEExpressionParser list index is not number");
                }
            }
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-194700564")) {
            return iSurgeon.surgeon$dispatch("-194700564", new Object[]{this, objArr, aHERuntimeContext});
        }
        Object parentData = getParentData(aHERuntimeContext);
        if (parentData == null) {
            return null;
        }
        if (objArr != null && objArr.length != 0) {
            if (objArr.length > 1) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer((String) obj, DELIMITER, false);
            while (stringTokenizer.hasMoreTokens()) {
                parentData = getValue(parentData, stringTokenizer.nextToken());
            }
        }
        return parentData;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-930765707") ? (String) iSurgeon.surgeon$dispatch("-930765707", new Object[]{this}) : "parentSubdata";
    }
}
