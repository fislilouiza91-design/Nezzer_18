package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import android.text.TextUtils;
import b5.a;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.expression.parser.AHEExpressionParser;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import o4.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserTemplateData extends AHEExpressionParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_TEMPLATEDATA = -1464634009013122078L;
    public static final int TYPE_CONSTANT = 0;
    public static final int TYPE_EXPR = 1;

    public static AHELongSparseArray<g> getRecentRootCodeMap(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850010794")) {
            return (AHELongSparseArray) iSurgeon.surgeon$dispatch("-850010794", new Object[]{aHEWidgetNode});
        }
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = aHEWidgetNode.queryRootWidgetNode();
        if (aHEWidgetNodeQueryRootWidgetNode == null) {
            return null;
        }
        if (aHEWidgetNodeQueryRootWidgetNode.getCodeMap() != null) {
            AHEWidgetNode parentWidget = aHEWidgetNodeQueryRootWidgetNode.getParentWidget();
            if (!(parentWidget instanceof AHETemplateWidgetNode)) {
                return aHEWidgetNodeQueryRootWidgetNode.getCodeMap();
            }
            AHETemplateWidgetNode aHETemplateWidgetNode = (AHETemplateWidgetNode) parentWidget;
            if (!aHETemplateWidgetNode.getHasSlot() && TextUtils.isEmpty(aHETemplateWidgetNode.getSlotId())) {
                return aHEWidgetNodeQueryRootWidgetNode.getCodeMap();
            }
        }
        if (aHEWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof AHETemplateWidgetNode) {
            return getRecentRootCodeMap(aHEWidgetNodeQueryRootWidgetNode.getParentWidget());
        }
        return null;
    }

    private JSONObject getTemplateData(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805875354")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-805875354", new Object[]{this, aHERuntimeContext});
        }
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode = aHERuntimeContext.b0().queryRootWidgetNode();
        if (aHEWidgetNodeQueryRootWidgetNode == null) {
            return null;
        }
        AHEWidgetNode parentWidget = aHEWidgetNodeQueryRootWidgetNode.getParentWidget();
        if (!(parentWidget instanceof AHETemplateWidgetNode)) {
            return null;
        }
        AHETemplateWidgetNode aHETemplateWidgetNode = (AHETemplateWidgetNode) parentWidget;
        JSONObject parsedTemplateData = aHETemplateWidgetNode.getParsedTemplateData();
        if (parsedTemplateData != null && !parsedTemplateData.isEmpty()) {
            return parsedTemplateData;
        }
        JSONObject jSONObject = aHETemplateWidgetNode.get_templateData();
        if (jSONObject == null) {
            return null;
        }
        JSONObject data = parseData(jSONObject, parentWidget.getAHERuntimeContext());
        aHETemplateWidgetNode.setParsedTemplateData(data);
        return data;
    }

    private JSONObject parseData(JSONObject jSONObject, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629788763")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-629788763", new Object[]{this, jSONObject, aHERuntimeContext});
        }
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof JSONObject) {
                JSONObject jSONObject3 = (JSONObject) value;
                if (1 == jSONObject3.getInteger("t").intValue()) {
                    long longValue = jSONObject3.getLongValue("v");
                    AHELongSparseArray<g> recentRootCodeMap = getRecentRootCodeMap(aHERuntimeContext.b0());
                    String key = entry.getKey();
                    if (recentRootCodeMap == null) {
                        a.c("key " + key + " mCodeMap 是null");
                    } else {
                        g gVar = recentRootCodeMap.get(longValue);
                        if (gVar == null) {
                            a.c("key " + key + " exprNode 是null");
                        } else {
                            Object objB = gVar.b(null, aHERuntimeContext);
                            if (AHEngine.y()) {
                                a.a(entry.getKey() + " templateData " + objB);
                            }
                            jSONObject2.put(entry.getKey(), objB);
                        }
                    }
                } else {
                    jSONObject2.put(entry.getKey(), jSONObject3.get("v"));
                }
            }
        }
        return jSONObject2;
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEExpressionParser, com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1915944780") ? iSurgeon.surgeon$dispatch("1915944780", new Object[]{this, objArr, aHERuntimeContext}) : super.evalWithArgs(objArr, aHERuntimeContext);
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEExpressionParser
    public Object getData(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "117485074") ? iSurgeon.surgeon$dispatch("117485074", new Object[]{this, aHERuntimeContext}) : getTemplateData(aHERuntimeContext);
    }
}
