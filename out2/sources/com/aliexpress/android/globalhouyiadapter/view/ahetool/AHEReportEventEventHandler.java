package com.aliexpress.android.globalhouyiadapter.view.ahetool;

import ah1.d;
import c40.h;
import c40.l;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import i.a;
import java.util.HashMap;
import java.util.Map;
import p4.c;
import x30.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEReportEventEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_REPORTEVENT = -1078982603763749463L;
    private static final int MAX_DIAG_LEN = 1024;
    private static final String METHOD = "reportEvent";
    private static final String TAG = "AHEReportEventEventHandler";

    private static Map<String, String> buildDiagExtras(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "747311995")) {
            return (Map) iSurgeon.surgeon$dispatch("747311995", new Object[]{objArr, aHERuntimeContext});
        }
        HashMap map = new HashMap();
        try {
            map.put("args", truncate(dumpArgs(objArr)));
            map.put(AHEWrapperView.DATA, truncate(dumpData(aHERuntimeContext)));
        } catch (Throwable unused) {
        }
        return map;
    }

    private static String dumpArgs(Object[] objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212128683")) {
            return (String) iSurgeon.surgeon$dispatch("-1212128683", new Object[]{objArr});
        }
        if (objArr == null) {
            return "args=null";
        }
        StringBuilder sb = new StringBuilder("args[len=");
        sb.append(objArr.length);
        sb.append("]=[");
        for (int i = 0; i < objArr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i];
            if (obj == null) {
                sb.append("[");
                sb.append(i);
                sb.append("]=null");
            } else {
                sb.append("[");
                sb.append(i);
                sb.append("](");
                sb.append(obj.getClass().getSimpleName());
                sb.append(")");
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private static String dumpData(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270992219")) {
            return (String) iSurgeon.surgeon$dispatch("270992219", new Object[]{aHERuntimeContext});
        }
        if (aHERuntimeContext == null) {
            return "null";
        }
        try {
            JSONObject jSONObjectT = aHERuntimeContext.t();
            return jSONObjectT == null ? "null" : jSONObjectT.toJSONString();
        } catch (Throwable th) {
            return a.a(th, new StringBuilder("dumpDataError:"));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static Map<String, Object> enrichEventInfoWithTimes(Map<String, Object> map, String str) {
        Long lPeekExposeTime;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1972882442")) {
            return (Map) iSurgeon.surgeon$dispatch("1972882442", new Object[]{map, str});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        if (!map.containsKey("exposeTime") && (lPeekExposeTime = AEBasePopLayerView.peekExposeTime(str)) != null && lPeekExposeTime.longValue() > 0) {
            map.put("exposeTime", lPeekExposeTime);
        }
        if (!map.containsKey("clickTime")) {
            map.put("clickTime", Long.valueOf(PopLayer.m().f()));
        }
        return map;
    }

    private static String truncate(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744060229")) {
            return (String) iSurgeon.surgeon$dispatch("1744060229", new Object[]{str});
        }
        if (str == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        if (str.length() <= MAX_DIAG_LEN) {
            return str;
        }
        return str.substring(0, MAX_DIAG_LEN) + "...(truncated)";
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0135  */
    public void handleEvent(c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        HashMap map;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26525219")) {
            iSurgeon.surgeon$dispatch("26525219", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (PopLayer.v()) {
            LogUtil.d(TAG, "- | reportEvent | entry: " + dumpArgs(objArr) + ", data=" + dumpData(aHERuntimeContext), new Object[0]);
        }
        try {
            if (aHERuntimeContext == null) {
                if (PopLayer.v()) {
                    LogUtil.d(TAG, "- | reportEvent | fail reason=runtimeContextNull", new Object[0]);
                }
                e.l(METHOD, "runtimeContextNull", buildDiagExtras(objArr, null), false);
                return;
            }
            JSONObject jSONObjectT = aHERuntimeContext.t();
            if (jSONObjectT == null) {
                if (PopLayer.v()) {
                    LogUtil.d(TAG, "- | reportEvent | fail reason=dataNull", new Object[0]);
                }
                e.l(METHOD, "dataNull", buildDiagExtras(objArr, aHERuntimeContext), false);
                return;
            }
            String string3 = jSONObjectT.getString("uuid");
            if (string3 == null) {
                if (PopLayer.v()) {
                    LogUtil.d(TAG, "- | reportEvent | fail reason=uuidNull, data=" + jSONObjectT, new Object[0]);
                }
                e.l(METHOD, "uuidNull", buildDiagExtras(objArr, aHERuntimeContext), false);
                return;
            }
            k kVarC = h.c(string3);
            if (kVarC == null) {
                if (PopLayer.v()) {
                    LogUtil.d(TAG, string3.concat(" | reportEvent | fail reason=layerNotFound"), new Object[0]);
                }
                e.l(METHOD, "layerNotFound", buildDiagExtras(objArr, aHERuntimeContext), false);
                return;
            }
            String str = "none";
            if (objArr == null || objArr.length <= 0) {
                map = null;
                string = null;
                string2 = null;
            } else {
                Object obj = objArr[0];
                if (obj instanceof JSONObject) {
                    str = "jsonObject";
                    JSONObject jSONObject = (JSONObject) obj;
                    string = jSONObject.getString("eventTag");
                    string2 = jSONObject.getString(LoginRefererHolder.EXT_PARAM);
                    JSONObject jSONObject2 = jSONObject.getJSONObject("eventInfo");
                    if (jSONObject2 != null) {
                        map = new HashMap((Map) jSONObject2);
                    } else {
                        map = (objArr.length <= 1 || !(objArr[1] instanceof Map)) ? null : new HashMap((Map) objArr[1]);
                    }
                    if (PopLayer.v()) {
                        LogUtil.d(TAG, string3.concat(" | reportEvent | argStyle=jsonObject"), new Object[0]);
                    }
                } else {
                    map = null;
                    string = null;
                    string2 = null;
                }
            }
            if (PopLayer.v()) {
                LogUtil.d(TAG, string3 + " | reportEvent | parsed argStyle=" + str + ", eventTag=" + string + ", ext=" + string2 + ", eventInfo=" + map, new Object[0]);
            }
            if (string != null && string.length() != 0) {
                e.i(string, enrichEventInfoWithTimes(map, string3), kVarC, string2);
                e.m(METHOD, null, true);
                if (PopLayer.v()) {
                    LogUtil.d(TAG, string3 + " | reportEvent | success, eventTag=" + string, new Object[0]);
                    return;
                }
                return;
            }
            if (PopLayer.v()) {
                LogUtil.d(TAG, string3.concat(" | reportEvent | fail reason=eventTagEmpty"), new Object[0]);
            }
            Map<String, String> mapBuildDiagExtras = buildDiagExtras(objArr, aHERuntimeContext);
            mapBuildDiagExtras.put("argStyle", str);
            e.l(METHOD, "eventTagEmpty", mapBuildDiagExtras, false);
        } catch (Exception e) {
            Map<String, String> mapBuildDiagExtras2 = buildDiagExtras(objArr, aHERuntimeContext);
            mapBuildDiagExtras2.put("exceptionMsg", e.getMessage() == null ? InitSecurityBridge.BLANK_STRING : e.getMessage());
            e.l(METHOD, "exception", mapBuildDiagExtras2, false);
            l.a(TAG, e);
            if (PopLayer.v()) {
                LogUtil.d(TAG, d.a(e, new StringBuilder("- | reportEvent | exception msg=")), e);
            }
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308857153")) {
            iSurgeon.surgeon$dispatch("-1308857153", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
