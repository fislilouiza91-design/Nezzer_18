package com.ahe.android.hybridengine.expression.ExepressionEvaluation;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.ahe.android.hybridengine.videoc.AHEVideoControlConfig;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;
import n4.a;
import w5.c;
import y5.g;
import y5.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDataParserVideoControlConfig extends AHEAbsDataParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_PARSER_VIDEOCONTROLCONFIG = -7801350391660369312L;
    public static final String LOOP_PLAY = "isLoop";
    public static final String MAX_PLATING_VIDEO = "maxParallelCount";
    public static final String PLAY_DELAY = "timeFactor";
    public static final String PLAY_ORDER = "playOrder";
    public static final String VIEW_AREA_PERCENT = "spaceFactor";
    public static final String WIDGET_CLASS = "widgetClass";

    private Comparator<c> playOrderToSorter(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211460512")) {
            return (Comparator) iSurgeon.surgeon$dispatch("211460512", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 == 0) {
            return new g();
        }
        return i10 == 1 ? new h() : new g();
    }

    @Override // com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser, v4.a
    public Object evalWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233991116")) {
            return iSurgeon.surgeon$dispatch("233991116", new Object[]{this, objArr, aHERuntimeContext});
        }
        if (objArr != null && objArr.length != 0 && objArr.length == 1) {
            Object obj = objArr[0];
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.containsKey(WIDGET_CLASS)) {
                    AHEVideoControlConfig<c> aHEVideoControlConfigH = AHEVideoControlConfig.h();
                    if (jSONObject.containsKey(VIEW_AREA_PERCENT)) {
                        aHEVideoControlConfigH.g(jSONObject.getFloatValue(VIEW_AREA_PERCENT));
                    }
                    if (jSONObject.containsKey(MAX_PLATING_VIDEO)) {
                        aHEVideoControlConfigH.b(jSONObject.getIntValue(MAX_PLATING_VIDEO));
                    }
                    if (jSONObject.containsKey(PLAY_DELAY)) {
                        aHEVideoControlConfigH.c(jSONObject.getLongValue(PLAY_DELAY));
                    }
                    if (jSONObject.containsKey(LOOP_PLAY)) {
                        aHEVideoControlConfigH.a(jSONObject.getBooleanValue(LOOP_PLAY));
                    }
                    if (jSONObject.containsKey(PLAY_ORDER)) {
                        aHEVideoControlConfigH.f(playOrderToSorter(jSONObject.getIntValue(PLAY_ORDER)));
                    }
                    aHEVideoControlConfigH.d();
                    try {
                        Object obj2 = jSONObject.get(WIDGET_CLASS);
                        JSONArray jSONArray = new JSONArray();
                        if (obj2 instanceof String) {
                            jSONArray.add(obj2);
                        }
                        if (obj2 instanceof JSONArray) {
                            jSONArray.addAll((JSONArray) obj2);
                        }
                        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                            Class<?> cls = Class.forName(jSONArray.getString(i10));
                            if (AHEWidgetNode.class.isAssignableFrom(cls)) {
                                aHEVideoControlConfigH.e(cls);
                            }
                        }
                        return aHEVideoControlConfigH;
                    } catch (Exception e10) {
                        a.b(e10);
                    }
                }
            }
        }
        return null;
    }
}
