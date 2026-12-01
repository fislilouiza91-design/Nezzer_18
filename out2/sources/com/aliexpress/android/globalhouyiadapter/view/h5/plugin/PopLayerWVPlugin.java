package com.aliexpress.android.globalhouyiadapter.view.h5.plugin;

import aj1.j;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Build;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import b40.b;
import c40.l;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.i;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerWebView;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import l2.a;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import t30.f;
import x30.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PopLayerWVPlugin extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final WeakReference<PopLayerWebView> mPopLayerWebView;

    public PopLayerWVPlugin(PopLayerWebView popLayerWebView) {
        this.mPopLayerWebView = new WeakReference<>(popLayerWebView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean jsUpdateMetaConfig(WVCallBackContext wVCallBackContext, String str, PopLayerWebView popLayerWebView) throws JSONException {
        int i;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913224479")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-913224479", new Object[]{this, wVCallBackContext, str, popLayerWebView})).booleanValue();
        }
        f.f("PopLayerWVPlugin.jsUpdateMetaConfig.params{%s}", str);
        JSONObject jSONObject = new JSONObject(str);
        h webView = popLayerWebView.getWebView();
        String strOptString = jSONObject.optString("modalThreshold");
        if (TextUtils.isEmpty(strOptString)) {
            i = 0;
        } else {
            try {
                double d = Double.parseDouble(strOptString);
                popLayerWebView.setPenetrateAlpha((int) (255.0d * d));
                webView.fireEvent("PopLayer.Configure.modalThresholdChange", new JSONObject().put("modalThreshold", d).toString());
                i = 1;
            } catch (Throwable th) {
                l.b("PopLayerWVPlugin_jsUpdateMetaConfig_modalThreshold", th);
                f.h("PopLayerWVPlugin.jsUpdateMetaConfig{modalThreshold}.error", th);
                i = 0;
            }
        }
        String strOptString2 = jSONObject.optString("embed");
        if (!TextUtils.isEmpty(strOptString2)) {
            boolean z2 = ("false".equalsIgnoreCase(strOptString2) || "0".equals(strOptString2)) ? false : true;
            ((k) popLayerWebView.getPopRequest()).w().embed = z2;
            webView.fireEvent("PopLayer.Configure.".concat(z2 ? "embed" : "unembed"), InitSecurityBridge.BLANK_STRING);
            i++;
        }
        String strOptString3 = jSONObject.optString("showCloseBtn");
        if (!TextUtils.isEmpty(strOptString3)) {
            if (!"false".equalsIgnoreCase(strOptString3) && !"0".equals(strOptString3)) {
                z = true;
            }
            popLayerWebView.showCloseButton(z);
            webView.fireEvent("PopLayer.Configure.".concat(z ? "closeBtnShow" : "closeBtnRemove"), InitSecurityBridge.BLANK_STRING);
            i++;
        }
        if (i > 0) {
            wVCallBackContext.success();
        } else {
            try {
                webView.fireEvent("PopLayer.Configure.Error", new JSONObject().put("name", "unknownKey").put("message", "Unsupported configure name !").put("code", -1).toString());
            } catch (Throwable th2) {
                l.b("PopLayerWVPlugin_jsUpdateMetaConfig_fireEvent", th2);
                f.h("PopLayerWVPlugin.jsUpdateMetaConfig.error", th2);
            }
            wVCallBackContext.error();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$execute$0(String str) {
        try {
            Intent intent = new Intent("ae_web_poplayer_dismiss");
            intent.putExtra("trackUuid", str);
            a.b(PopLayer.m().c()).d(intent);
            f.f("PopLayerWVPlugin.jsClose.", new Object[0]);
        } catch (Throwable th) {
            l.b("PopLayerWVPlugin.jsClose.fail", th);
            f.h("PopLayerWVPlugin.jsClose.fail.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [com.aliexpress.android.globalhouyi.layermanager.PopRequest] */
    /* JADX WARN: Type inference failed for: r19v7 */
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        HashMap map;
        Long lPeekExposeTime;
        String str3;
        Map map2;
        Map map3;
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279226191")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1279226191", new Object[]{this, str, str2, wVCallBackContext})).booleanValue();
        }
        try {
            PopLayerWebView popLayerWebView = this.mPopLayerWebView.get();
            String uuid = popLayerWebView != null ? popLayerWebView.getUUID() : InitSecurityBridge.BLANK_STRING;
            BaseConfigItem baseConfigItemV = k.v(popLayerWebView != null ? popLayerWebView.getPopRequest() : 0);
            f.g("webJSBridge", uuid, "PopLayerWVPlugin.receive action=%s params=%s", str, str2);
            if (popLayerWebView != null && popLayerWebView.getWebView() != null) {
                if ("close".equals(str)) {
                    popLayerWebView.close();
                    try {
                        k kVar = (k) popLayerWebView.getPopRequest();
                        Long lConsumeExposeTime = AEBasePopLayerView.consumeExposeTime(uuid);
                        if (kVar != null && lConsumeExposeTime != null && lConsumeExposeTime.longValue() > 0) {
                            HashMap map4 = new HashMap();
                            map4.put("exposeTime", lConsumeExposeTime);
                            map4.put("clickTime", Long.valueOf(PopLayer.m().f()));
                            e.h("close", map4, kVar);
                        }
                    } catch (Throwable th) {
                        l.b("PopLayerWVPlugin_reportClose", th);
                        f.h("PopLayerWVPlugin.reportClose.error", th);
                    }
                    t30.k.p(new i(uuid, 4));
                    f.f("PopLayerWVPlugin.jsClose.success", new Object[0]);
                    wVCallBackContext.success();
                    HashMap map5 = new HashMap();
                    map5.put("webviewJsBridgeInvoke", str);
                    map5.put("uuid", uuid);
                    l30.e.a().c("webJSBridge", popLayerWebView.getPopRequest() != null ? ((k) popLayerWebView.getPopRequest()).d() : InitSecurityBridge.BLANK_STRING, baseConfigItemV, map5);
                    return true;
                }
                if ("navToUrl".equals(str)) {
                    f.f("PopLayerWVPlugin.jsNavToUrl?params=%s", str2);
                    popLayerWebView.navToUrl(((JSONObject) new JSONTokener(str2).nextValue()).getString(DialogData.ActionBtn.ACTION_URL));
                    wVCallBackContext.success();
                    return true;
                }
                if ("setHardwareAccelerationEnable".equals(str)) {
                    boolean zOptBoolean = ((JSONObject) new JSONTokener(str2).nextValue()).optBoolean("enable", false);
                    android.taobao.windvane.webview.i.a();
                    popLayerWebView.setHardwareAccleration(zOptBoolean);
                    wVCallBackContext.success();
                    f.g("webJSBridge", uuid, "PopLayerWVPlugin.jsSetHardwareAccelerationEnable?enable=%s isWindvaneEnable=%s", Boolean.valueOf(zOptBoolean), Boolean.TRUE);
                    return true;
                }
                if ("increaseReadTimes".equals(str)) {
                    if (((k) popLayerWebView.getPopRequest()) == null) {
                        wVCallBackContext.error("request is null");
                        return false;
                    }
                    popLayerWebView.increaseReadTimes();
                    wVCallBackContext.success();
                    b.c(baseConfigItemV, "PopLayerWVPlugin#increaseReadTimes");
                    f.g("webJSBridge", uuid, "PopLayerWVPlugin.jsIncreaseReadTimes.success", new Object[0]);
                    HashMap map6 = new HashMap();
                    map6.put("webviewJsBridgeInvoke", str);
                    map6.put("uuid", uuid);
                    l30.e.a().c("webJSBridge", popLayerWebView.getPopRequest() != null ? ((k) popLayerWebView.getPopRequest()).d() : InitSecurityBridge.BLANK_STRING, baseConfigItemV, map6);
                    return true;
                }
                if ("setModalThreshold".equals(str)) {
                    double d = ((JSONObject) new JSONTokener(str2).nextValue()).getDouble("modalThreshold");
                    popLayerWebView.setPenetrateAlpha((int) (255.0d * d));
                    wVCallBackContext.success();
                    f.g("webJSBridge", uuid, "PopLayerWVPlugin.jsSetModalThreshold.success?modalThreshold=%s", Double.valueOf(d));
                    return true;
                }
                if ("display".equals(str)) {
                    popLayerWebView.displayMe();
                    f.f("PopLayerWVPlugin.jsDisplay.success", new Object[0]);
                    wVCallBackContext.success();
                    HashMap map7 = new HashMap();
                    map7.put("webviewJsBridgeInvoke", str);
                    map7.put("uuid", uuid);
                    b40.f.f(null, "AEPopLayerDisplay", map7);
                    l30.e.a().c("webJSBridge", popLayerWebView.getPopRequest() != null ? ((k) popLayerWebView.getPopRequest()).d() : InitSecurityBridge.BLANK_STRING, baseConfigItemV, map7);
                    return true;
                }
                if ("info".equals(str)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("model", Build.MODEL);
                    String string = jSONObject.toString();
                    f.f("PopLayerWVPlugin.jsInfo?jsonObj=%s", string);
                    wVCallBackContext.success(string);
                    return true;
                }
                if ("selectAndOperate".equals(str)) {
                    f.f("PopLayerWVPlugin.jsSelectAndOperate.params{%s}", str2);
                    popLayerWebView.selectAndOperate((JSONObject) new JSONTokener(str2).nextValue());
                    wVCallBackContext.success();
                    return true;
                }
                if ("setAlphaMode".equals(str)) {
                    wVCallBackContext.success();
                    return true;
                }
                if ("isSoundOff".equals(str)) {
                    AudioManager audioManager = (AudioManager) popLayerWebView.getContext().getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(0);
                    int streamVolume2 = audioManager.getStreamVolume(1);
                    int streamVolume3 = audioManager.getStreamVolume(2);
                    int streamVolume4 = audioManager.getStreamVolume(3);
                    int streamVolume5 = audioManager.getStreamVolume(4);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("predictiveSoundOff", streamVolume2 == 0 || streamVolume3 == 0 || streamVolume4 == 0).put("voice", streamVolume).put("system", streamVolume2).put("ring", streamVolume3).put("music", streamVolume4).put("alarm", streamVolume5);
                    wVCallBackContext.success(jSONObject2.toString());
                    return true;
                }
                if ("updateMetaConfig".equals(str)) {
                    return jsUpdateMetaConfig(wVCallBackContext, str2, popLayerWebView);
                }
                if ("getTriggerEventInfo".equals(str)) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("uri", ((k) popLayerWebView.getPopRequest()).y().uri);
                    jSONObject3.put("param", ((k) popLayerWebView.getPopRequest()).y().param);
                    String string2 = jSONObject3.toString();
                    wVCallBackContext.success(string2);
                    f.g("webJSBridge", uuid, "PopLayerWVPlugin.jsGetTriggerEventInfo.success?nativeInfo=%s", string2);
                    return true;
                }
                if ("getPopLayerVersion".equals(str)) {
                    String str5 = "\"PopLayer/" + PopLayer.m().p() + "\"";
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version", str5);
                    wVCallBackContext.success(jSONObject4.toString());
                    f.g("webJSBridge", uuid, "PopLayerWVPlugin.jsPopLayerVersion.success?version=%s", str5);
                    return true;
                }
                if ("enableRealTimeTouchMode".equals(str)) {
                    boolean zOptBoolean2 = ((JSONObject) new JSONTokener(str2).nextValue()).optBoolean("realTimeTouchMode", true);
                    popLayerWebView.setUseCacheMark(!zOptBoolean2);
                    wVCallBackContext.success();
                    f.g("webJSBridge", uuid, "PopLayerWVPlugin.jsEnableRealTimeTouchMode.success?realTimeTouchMode=%s", Boolean.valueOf(zOptBoolean2));
                    return true;
                }
                if ("getSpmB".equals(str)) {
                    ke.e eVarF = kb0.a.c().f();
                    String page = (!(eVarF instanceof ke.e) || eVarF.getPage() == null) ? InitSecurityBridge.BLANK_STRING : eVarF.getPage();
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("spmB", page);
                    wVCallBackContext.success(jSONObject5.toString());
                    f.g("webJSBridge", uuid, "PopLayerWVPlugin.spmB.success?spmB=%s", page);
                    return true;
                }
                if ("aeNativeTrack".equals(str)) {
                    JSONArray jSONArray = JSON.parseObject(str2).getJSONArray("args");
                    if (jSONArray == null || jSONArray.size() <= 0) {
                        wVCallBackContext.error();
                        return false;
                    }
                    String string3 = jSONArray.get(0).toString();
                    String string4 = jSONArray.get(1).toString();
                    String string5 = jSONArray.get(2).toString();
                    try {
                        map3 = (Map) JSON.parseObject(JSON.toJSONString(jSONArray.get(3)), HashMap.class);
                        try {
                            str4 = (String) map3.get("spm-cnt");
                            try {
                                for (String str6 : map3.keySet()) {
                                    Object obj = map3.get(str6);
                                    if (obj != null && !(obj instanceof String)) {
                                        map3.put(str6, String.valueOf(map3.get(str6)));
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                str3 = str4;
                                map2 = map3;
                                l.a("PopLayerWVPlugin_JSAeUTEventHandlerError", e);
                                map3 = map2;
                                str4 = str3;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            map2 = map3;
                            str3 = InitSecurityBridge.BLANK_STRING;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str3 = InitSecurityBridge.BLANK_STRING;
                        map2 = null;
                    }
                    if (map3 == null) {
                        map3 = new HashMap();
                    }
                    if (!map3.containsKey("popTrackTag")) {
                        map3.put("popTrackTag", "true");
                    }
                    if (!TextUtils.isEmpty(string3)) {
                        if (string3.equals("2101")) {
                            j.b(string4, string5, str4, map3);
                        } else if (string3.equals("19999")) {
                            j.e(string5, map3);
                        } else if (string3.equals("2201")) {
                            if (TextUtils.isEmpty(string4)) {
                                j.h("Houyi", string5, str4, map3);
                            } else {
                                j.h(string4, string5, str4, map3);
                            }
                        }
                    }
                } else {
                    if ("preRenderTargetUrlByH5".equals(str)) {
                        f.f("PopLayerWVPlugin.preRenderTargetUrlByH5?params=%s", str2);
                        JSONObject jSONObject6 = (JSONObject) new JSONTokener(str2).nextValue();
                        c40.j.a.e(jSONObject6.getString("targetUrl"), jSONObject6.getString("uuid"));
                        wVCallBackContext.success();
                        return true;
                    }
                    if (!"reportEvent".equals(str)) {
                        wVCallBackContext.error();
                        return false;
                    }
                    try {
                        k kVar2 = (k) popLayerWebView.getPopRequest();
                        if (kVar2 == null) {
                            e.n("reportEvent", "layerNotFound", false);
                            wVCallBackContext.error();
                            return false;
                        }
                        JSONObject jSONObject7 = TextUtils.isEmpty(str2) ? new JSONObject() : new JSONObject(str2);
                        String strOptString = jSONObject7.optString("eventTag", null);
                        if (TextUtils.isEmpty(strOptString)) {
                            e.n("reportEvent", "eventTagEmpty", false);
                            wVCallBackContext.error();
                            return false;
                        }
                        String strOptString2 = jSONObject7.optString(LoginRefererHolder.EXT_PARAM, null);
                        JSONObject jSONObjectOptJSONObject = jSONObject7.optJSONObject("eventInfo");
                        if (jSONObjectOptJSONObject != null) {
                            map = new HashMap();
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                map.put(next, jSONObjectOptJSONObject.opt(next));
                                baseConfigItemV = baseConfigItemV;
                            }
                        } else {
                            map = null;
                        }
                        BaseConfigItem baseConfigItem = baseConfigItemV;
                        if (map == null) {
                            map = new HashMap();
                        }
                        if (!map.containsKey("exposeTime") && (lPeekExposeTime = AEBasePopLayerView.peekExposeTime(uuid)) != null && lPeekExposeTime.longValue() > 0) {
                            map.put("exposeTime", lPeekExposeTime);
                        }
                        if (!map.containsKey("clickTime")) {
                            map.put("clickTime", Long.valueOf(PopLayer.m().f()));
                        }
                        e.i(strOptString, map, kVar2, strOptString2);
                        e.n("reportEvent", null, true);
                        wVCallBackContext.success();
                        HashMap map8 = new HashMap();
                        map8.put("webviewJsBridgeInvoke", str);
                        map8.put("uuid", uuid);
                        map8.put("eventTag", strOptString);
                        l30.e.a().c("webJSBridge", kVar2.d(), baseConfigItem, map8);
                        return true;
                    } catch (Throwable th2) {
                        e.n("reportEvent", "exception", false);
                        l.b("PopLayerWVPlugin_reportEvent", th2);
                        f.h("PopLayerWVPlugin.reportEvent.error", th2);
                        wVCallBackContext.error();
                    }
                }
                return true;
                f.h(th.toString(), th);
                l.b("PopLayerWVPlugin_execute", th);
                wVCallBackContext.error();
                return false;
            }
            return false;
        } catch (Throwable th3) {
            f.h(th3.toString(), th3);
            l.b("PopLayerWVPlugin_execute", th3);
            wVCallBackContext.error();
            return false;
        }
    }
}
