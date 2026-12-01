package com.aliexpress.android.globalhouyiadapter.view.ahetool.js;

import b40.b;
import b40.f;
import c40.h;
import c40.l;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView;
import java.util.HashMap;
import java.util.Map;
import x30.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "poplayer")
public class GHAPoplayerJSModule extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String DEBUG_TAG = "PopFatigue";
    private static final String TAG = "GHAPoplayerJSModule";

    @JSExport
    public void close(AHEJSContext aHEJSContext, JSONObject jSONObject, AHECallBackContext aHECallBackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691763292")) {
            iSurgeon.surgeon$dispatch("1691763292", new Object[]{this, aHEJSContext, jSONObject, aHECallBackContext});
            return;
        }
        try {
            Object attachEngineRuntimeContext = aHEJSContext.getAttachEngineRuntimeContext();
            if (!(attachEngineRuntimeContext instanceof AHERuntimeContext)) {
                e.n("close", "runtimeContextNull", false);
                return;
            }
            AHERuntimeContext aHERuntimeContext = (AHERuntimeContext) attachEngineRuntimeContext;
            if (aHERuntimeContext.t() == null) {
                e.n("close", "dataNull", false);
                return;
            }
            String string = aHERuntimeContext.t().getString("uuid");
            if (string == null) {
                e.n("close", "uuidNull", false);
                return;
            }
            k kVarH = h.h(string);
            if (kVarH == null) {
                if (PopLayer.v()) {
                    LogUtil.d(DEBUG_TAG, string.concat(" | close | request not found, skipped"), new Object[0]);
                }
                e.n("close", "layerNotFound", false);
                return;
            }
            kVarH.n();
            b.c(kVarH.w(), "GHAPoplayerJSModule#close");
            PopLayer.m().R(kVarH);
            f.f(kVarH, TrackConst.EVENT_POPLAYER_CLOSE_CLICK, null);
            try {
                Long lConsumeExposeTime = AEBasePopLayerView.consumeExposeTime(string);
                if (lConsumeExposeTime != null && lConsumeExposeTime.longValue() > 0) {
                    HashMap map = new HashMap();
                    map.put("exposeTime", lConsumeExposeTime);
                    map.put("clickTime", Long.valueOf(PopLayer.m().f()));
                    e.h("close", map, kVarH);
                }
            } catch (Throwable th) {
                l.b("GHAPoplayerJSModule_close_reportMtop", th);
            }
            if (PopLayer.v()) {
                LogUtil.d(DEBUG_TAG, string.concat(" | close | consumed=true(unconditional), removed=true, tracked=true"), new Object[0]);
            }
            e.n("close", null, true);
        } catch (Exception e) {
            e.n("close", "exception", false);
            l.a("GHAPoplayerJSModule_close", e);
            LogUtil.d(TAG, "close error", e);
        }
    }

    @JSExport
    public void popNoticeClose(AHEJSContext aHEJSContext, JSONObject jSONObject, AHECallBackContext aHECallBackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67372415")) {
            iSurgeon.surgeon$dispatch("67372415", new Object[]{this, aHEJSContext, jSONObject, aHECallBackContext});
            return;
        }
        try {
            Object attachEngineRuntimeContext = aHEJSContext.getAttachEngineRuntimeContext();
            if (!(attachEngineRuntimeContext instanceof AHERuntimeContext)) {
                e.n("popNoticeClose", "runtimeContextNull", false);
                return;
            }
            AHERuntimeContext aHERuntimeContext = (AHERuntimeContext) attachEngineRuntimeContext;
            if (aHERuntimeContext.t() == null) {
                e.n("popNoticeClose", "dataNull", false);
                return;
            }
            String string = aHERuntimeContext.t().getString("uuid");
            if (string == null) {
                e.n("popNoticeClose", "uuidNull", false);
                return;
            }
            k kVarH = h.h(string);
            if (kVarH == null) {
                if (PopLayer.v()) {
                    LogUtil.d(DEBUG_TAG, string.concat(" | popNoticeClose | request not found, skipped"), new Object[0]);
                }
                e.n("popNoticeClose", "layerNotFound", false);
                return;
            }
            int iC = g40.h.c(kVarH);
            boolean z = iC == 2;
            if (z) {
                kVarH.n();
                b.c(kVarH.w(), "GHAPoplayerJSModule#popNoticeClose");
            }
            PopLayer.m().R(kVarH);
            if (PopLayer.v()) {
                LogUtil.d(DEBUG_TAG, string + " | popNoticeClose | fatigueConsumeType=" + iC + ", consumed=" + z + ", removed=true", new Object[0]);
            }
            e.n("popNoticeClose", null, true);
        } catch (Exception e) {
            e.n("popNoticeClose", "exception", false);
            l.a("GHAPoplayerJSModule_popNoticeClose", e);
            LogUtil.d(TAG, "popNoticeClose error", e);
        }
    }

    @JSExport
    public void reportEvent(AHEJSContext aHEJSContext, JSONObject jSONObject, AHECallBackContext aHECallBackContext) {
        Long lPeekExposeTime;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87085226")) {
            iSurgeon.surgeon$dispatch("87085226", new Object[]{this, aHEJSContext, jSONObject, aHECallBackContext});
            return;
        }
        try {
            Object attachEngineRuntimeContext = aHEJSContext.getAttachEngineRuntimeContext();
            if (!(attachEngineRuntimeContext instanceof AHERuntimeContext)) {
                e.n("reportEvent", "runtimeContextNull", false);
                return;
            }
            AHERuntimeContext aHERuntimeContext = (AHERuntimeContext) attachEngineRuntimeContext;
            if (aHERuntimeContext.t() == null) {
                e.n("reportEvent", "dataNull", false);
                return;
            }
            String string = aHERuntimeContext.t().getString("uuid");
            if (string == null) {
                e.n("reportEvent", "uuidNull", false);
                return;
            }
            k kVarC = h.c(string);
            if (kVarC == null) {
                e.n("reportEvent", "layerNotFound", false);
                return;
            }
            if (jSONObject == null) {
                e.n("reportEvent", "paramsNull", false);
                return;
            }
            String string2 = jSONObject.getString("eventTag");
            if (string2 != null && string2.length() != 0) {
                String string3 = jSONObject.getString(LoginRefererHolder.EXT_PARAM);
                JSONObject jSONObject2 = jSONObject.getJSONObject("eventInfo");
                HashMap map = jSONObject2 != null ? new HashMap((Map) jSONObject2) : new HashMap();
                if (!map.containsKey("exposeTime") && (lPeekExposeTime = AEBasePopLayerView.peekExposeTime(string)) != null && lPeekExposeTime.longValue() > 0) {
                    map.put("exposeTime", lPeekExposeTime);
                }
                if (!map.containsKey("clickTime")) {
                    map.put("clickTime", Long.valueOf(PopLayer.m().f()));
                }
                e.i(string2, map, kVarC, string3);
                e.n("reportEvent", null, true);
                return;
            }
            e.n("reportEvent", "eventTagEmpty", false);
        } catch (Throwable th) {
            e.n("reportEvent", "exception", false);
            l.b("GHAPoplayerJSModule_reportEvent", th);
            LogUtil.d(TAG, "reportEvent error", th);
        }
    }

    @JSExport
    public void tryFatigueConsume(AHEJSContext aHEJSContext, JSONObject jSONObject, AHECallBackContext aHECallBackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795378892")) {
            iSurgeon.surgeon$dispatch("-795378892", new Object[]{this, aHEJSContext, jSONObject, aHECallBackContext});
            return;
        }
        try {
            Object attachEngineRuntimeContext = aHEJSContext.getAttachEngineRuntimeContext();
            if (!(attachEngineRuntimeContext instanceof AHERuntimeContext)) {
                e.n("tryFatigueConsume", "runtimeContextNull", false);
                return;
            }
            AHERuntimeContext aHERuntimeContext = (AHERuntimeContext) attachEngineRuntimeContext;
            if (aHERuntimeContext.t() == null) {
                e.n("tryFatigueConsume", "dataNull", false);
                return;
            }
            String string = aHERuntimeContext.t().getString("uuid");
            if (string == null) {
                e.n("tryFatigueConsume", "uuidNull", false);
                return;
            }
            k kVarC = h.c(string);
            if (kVarC == null) {
                if (PopLayer.v()) {
                    LogUtil.d(DEBUG_TAG, string.concat(" | tryFatigueConsume | request not found, skipped"), new Object[0]);
                }
                e.n("tryFatigueConsume", "layerNotFound", false);
                return;
            }
            int iC = g40.h.c(kVarC);
            boolean z = iC == 2;
            if (z) {
                kVarC.n();
                b.c(kVarC.w(), "GHAPoplayerJSModule#tryFatigueConsume");
            }
            if (PopLayer.v()) {
                LogUtil.d(DEBUG_TAG, string + " | tryFatigueConsume | fatigueConsumeType=" + iC + ", consumed=" + z + ", removed=false", new Object[0]);
            }
            e.n("tryFatigueConsume", null, true);
        } catch (Exception e) {
            e.n("tryFatigueConsume", "exception", false);
            l.a("GHAPoplayerJSModule_tryFatigueConsume", e);
            LogUtil.d(TAG, "tryFatigueConsume error", e);
        }
    }
}
