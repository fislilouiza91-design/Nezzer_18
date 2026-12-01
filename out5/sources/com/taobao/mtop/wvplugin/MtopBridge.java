package com.taobao.mtop.wvplugin;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.braintreepayments.api.c3;
import com.taobao.orange.OConstant;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.taobao.tao.powermsg.common.Constant;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.f;
import mtopsdk.network.domain.NetworkStats;
import org.json.JSONArray;
import org.json.JSONObject;
import zx1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class MtopBridge {
    private static final String CODE = "code";
    private static final String MODULE = "mtopsdk";
    private static final String MONITOR_POINT = "jsStats";
    private static final int NOTIFY_RESULT = 500;
    private static final String RET = "ret";
    private static final String RETCODE = "retCode";
    private static final String TAG = "mtopsdk.MtopBridge";
    private static AtomicBoolean registerFlag = new AtomicBoolean(false);
    private static ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.taobao.mtop.wvplugin.MtopBridge.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 500 && (message.obj instanceof MtopResult)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.b(MtopBridge.TAG, null, "call result, retString: " + ((MtopResult) message.obj).toString());
                }
                MtopWVPlugin mtopWVPlugin = (MtopWVPlugin) MtopBridge.this.wvPluginRef.get();
                if (mtopWVPlugin != null) {
                    try {
                        mtopWVPlugin.wvCallback((MtopResult) message.obj);
                    } catch (Exception e) {
                        TBSdkLog.e(MtopBridge.TAG, null, "execute  plugin.wvCallback error.", e);
                    }
                }
            }
        }
    };
    private WeakReference<MtopWVPlugin> wvPluginRef;

    public class MtopBridgeListener implements IRemoteBaseListener {
        private Map<String, Object> jsParamMap;
        private WVCallBackContext wvCallBackContext;

        public MtopBridgeListener(WVCallBackContext wVCallBackContext, Map<String, Object> map) {
            this.wvCallBackContext = wVCallBackContext;
            this.jsParamMap = map;
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onError(int i, MtopResponse mtopResponse, Object obj) {
            MtopBridge mtopBridge = MtopBridge.this;
            mtopBridge.dispatchToMainThread(mtopBridge.parseResult(this.wvCallBackContext, mtopResponse, this.jsParamMap));
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
            MtopBridge mtopBridge = MtopBridge.this;
            mtopBridge.dispatchToMainThread(mtopBridge.parseResult(this.wvCallBackContext, mtopResponse, this.jsParamMap));
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
        public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
            MtopBridge mtopBridge = MtopBridge.this;
            mtopBridge.dispatchToMainThread(mtopBridge.parseResult(this.wvCallBackContext, mtopResponse, this.jsParamMap));
        }
    }

    public MtopBridge(MtopWVPlugin mtopWVPlugin) {
        this.wvPluginRef = null;
        this.wvPluginRef = new WeakReference<>(mtopWVPlugin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchToMainThread(MtopResult mtopResult) {
        if (mtopResult == null) {
            return;
        }
        this.mHandler.obtainMessage(500, mtopResult).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> parseJSParams(FrontEndParams frontEndParams) {
        HashMap map;
        boolean zOptBoolean;
        if (frontEndParams == null || c3.c(frontEndParams.jsParam)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(frontEndParams.jsParam);
            map = new HashMap();
            try {
                map.put("api", jSONObject.getString("api"));
                map.put(MtopJSBridge.MtopJSParam.V, jSONObject.optString(MtopJSBridge.MtopJSParam.V, "*"));
                map.put("data", jSONObject.optJSONObject("param"));
                map.put("accountSite", jSONObject.optString("accountSite", ""));
                if (jSONObject.isNull("needLogin")) {
                    zOptBoolean = jSONObject.optInt("ecode", 0) != 0;
                } else {
                    zOptBoolean = jSONObject.optBoolean("needLogin");
                }
                String strOptString = jSONObject.optString("sessionOption");
                map.put("needLogin", Boolean.valueOf(zOptBoolean));
                map.put("sessionOption", strOptString);
                String strOptString2 = "GET";
                if (!jSONObject.isNull("method")) {
                    strOptString2 = jSONObject.optString("method");
                } else if (jSONObject.optInt(MtopConnection.REQ_MODE_POST, 0) != 0) {
                    strOptString2 = "POST";
                }
                map.put("method", strOptString2);
                map.put(MtopJSBridge.MtopJSParam.DATA_TYPE, !jSONObject.isNull(MtopJSBridge.MtopJSParam.DATA_TYPE) ? jSONObject.optString(MtopJSBridge.MtopJSParam.DATA_TYPE) : jSONObject.optString("type"));
                map.put(MtopJSBridge.MtopJSParam.SEC_TYPE, Integer.valueOf(!jSONObject.isNull(MtopJSBridge.MtopJSParam.SEC_TYPE) ? jSONObject.optInt(MtopJSBridge.MtopJSParam.SEC_TYPE) : jSONObject.optInt("isSec", 0)));
                boolean zIsNull = jSONObject.isNull("timeout");
                int i = Constant.SubscribeMode.MODE_NORMAL;
                int iOptInt = !zIsNull ? jSONObject.optInt("timeout", Constant.SubscribeMode.MODE_NORMAL) : jSONObject.optInt("timer", Constant.SubscribeMode.MODE_NORMAL);
                if (iOptInt >= 0) {
                    i = 60000;
                    if (iOptInt <= 60000) {
                        i = iOptInt;
                    }
                }
                map.put("timeout", Integer.valueOf(i));
                map.put(MtopJSBridge.MtopJSParam.EXT_HEADERS, jSONObject.optJSONObject(MtopJSBridge.MtopJSParam.EXT_HEADERS));
                map.put(MtopJSBridge.MtopJSParam.IGNORE_PREFETCH, jSONObject.optJSONObject(MtopJSBridge.MtopJSParam.IGNORE_PREFETCH));
                map.put(MtopJSBridge.MtopJSParam.USER_AGENT, frontEndParams.userAgent);
                map.put(MtopJSBridge.MtopJSParam.TTID, jSONObject.optString(MtopJSBridge.MtopJSParam.TTID));
                map.put(MtopJSBridge.MtopJSParam.PAGE_URL, frontEndParams.pageUrl);
                map.put(MtopJSBridge.MtopJSParam.EXT_QUERYS, jSONObject.optJSONObject(MtopJSBridge.MtopJSParam.EXT_QUERYS));
                map.put(MtopJSBridge.MtopJSParam.MP_HOST, jSONObject.optString(MtopJSBridge.MtopJSParam.MP_HOST));
                map.put(MtopJSBridge.MtopJSParam.USER_INFO, jSONObject.optString(MtopJSBridge.MtopJSParam.USER_INFO));
                map.put(MtopJSBridge.MtopJSParam.X_UA, frontEndParams.userAgent);
                if (!jSONObject.isNull(MtopJSBridge.MtopJSParam.ALLOW_SWITCH_TO_POST)) {
                    map.put(MtopJSBridge.MtopJSParam.ALLOW_SWITCH_TO_POST, jSONObject.opt(MtopJSBridge.MtopJSParam.ALLOW_SWITCH_TO_POST));
                }
                return map;
            } catch (Throwable th) {
                th = th;
                TBSdkLog.e(TAG, null, "parseJSParams error.params =" + frontEndParams.jsParam, th);
                return map;
            }
        } catch (Throwable th2) {
            th = th2;
            map = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MtopResult parseResult(WVCallBackContext wVCallBackContext, MtopResponse mtopResponse, Map<String, Object> map) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        if (wVCallBackContext == null) {
            TBSdkLog.d(TAG, null, "[parseResult]WVCallBackContext is null, webview may be destroyed , mtopJsParamsMap:" + map);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = map != null ? (String) map.get("api") : "";
        String str2 = map != null ? (String) map.get(MtopJSBridge.MtopJSParam.V) : "";
        MtopResult mtopResult = new MtopResult(wVCallBackContext);
        if (mtopResponse == null) {
            TBSdkLog.d(TAG, null, "[parseResult]MP_TIME_OUT. mtopJsParamsMap:" + map);
            commitMtopJSStat(str, str2, "-1", MtopWVPlugin.TIME_OUT, null);
            mtopResult.addData("code", "-1");
            mtopResult.addData("ret", new JSONArray().put(MtopWVPlugin.TIME_OUT));
            return mtopResult;
        }
        String strValueOf = String.valueOf(mtopResponse.getResponseCode());
        mtopResult.addData("code", strValueOf);
        if (mtopResponse.isSessionInvalid()) {
            commitMtopJSStat(str, str2, strValueOf, MtopWVPlugin.ERR_SID_INVALID, mtopResponse.getRetCode());
            mtopResult.addData("ret", new JSONArray().put(MtopWVPlugin.ERR_SID_INVALID));
            return mtopResult;
        }
        mtopResult.addData("ret", new JSONArray().put(MtopWVPlugin.FAIL));
        try {
            try {
                if (mtopResponse.getBytedata() != null) {
                    JSONObject jSONObject = new JSONObject(new String(mtopResponse.getBytedata(), OConstant.UTF_8));
                    mtopResult.setData(jSONObject);
                    jSONObject.put("code", strValueOf);
                    jSONObject.put("isFromCache", mtopResponse.getSource() != MtopResponse.ResponseSource.NETWORK_REQUEST ? "1" : "0");
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject.put("stat", jSONObject2);
                        f mtopStat = mtopResponse.getMtopStat();
                        long j5 = 0;
                        if (mtopStat != null) {
                            NetworkStats networkStats = mtopStat.Z0;
                            if (networkStats != null) {
                                long j6 = networkStats.oneWayTime_ANet;
                                long j7 = networkStats.recvSize;
                                j4 = j6;
                                j5 = j7;
                            } else {
                                j4 = 0;
                            }
                            j = jCurrentTimeMillis;
                            try {
                                long j8 = mtopStat.c;
                                z = mtopStat.K1;
                                long j9 = j4;
                                j3 = j8;
                                j2 = j5;
                                j5 = j9;
                            } catch (Exception e) {
                                e = e;
                                TBSdkLog.d(TAG, null, "[parseResult] parse network stats error" + e.toString());
                            }
                        } else {
                            j = jCurrentTimeMillis;
                            z = false;
                            j2 = 0;
                            j3 = 0;
                        }
                        jSONObject2.put("oneWayTime", j5);
                        jSONObject2.put("recDataSize", j2);
                        jSONObject2.put("mTopTotalTime", j3);
                        jSONObject2.put("isPrefetch", z);
                    } catch (Exception e2) {
                        e = e2;
                        j = jCurrentTimeMillis;
                    }
                    commitMtopJSStat(str, str2, strValueOf, mtopResponse.getRetCode(), mtopResponse.getRetCode());
                } else {
                    j = jCurrentTimeMillis;
                    mtopResult.addData(RETCODE, mtopResponse.getRetCode());
                    commitMtopJSStat(str, str2, strValueOf, MtopWVPlugin.FAIL, mtopResponse.getRetCode());
                }
                if (mtopResponse.isApiSuccess()) {
                    mtopResult.setSuccess(true);
                }
            } catch (Exception unused) {
                if (TBSdkLog.a) {
                    TBSdkLog.d(TAG, null, "[parseResult] mtop response parse fail, content: " + mtopResponse);
                }
            }
        } catch (Exception unused2) {
            j = jCurrentTimeMillis;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b(TAG, null, "parseResult cost time(ms):" + (System.currentTimeMillis() - j));
        }
        return mtopResult;
    }

    public void commitMtopJSStat(String str, String str2, String str3, String str4, String str5) {
        try {
            e eVar = Mtop.instance("INNER", (Context) null).d.r;
            if (eVar == null) {
                return;
            }
            if (registerFlag.compareAndSet(false, true)) {
                HashSet hashSet = new HashSet();
                hashSet.add("api");
                hashSet.add(MtopJSBridge.MtopJSParam.V);
                hashSet.add("ret");
                hashSet.add("code");
                hashSet.add(RETCODE);
                eVar.b(MODULE, MONITOR_POINT, hashSet, null);
            }
            HashMap map = new HashMap();
            map.put("api", str);
            map.put(MtopJSBridge.MtopJSParam.V, str2);
            map.put("ret", str4);
            map.put("code", str3);
            map.put(RETCODE, str5);
            eVar.a(MODULE, MONITOR_POINT, map, null);
        } catch (Throwable th) {
            TBSdkLog.e(TAG, null, "commitMtopJSStat error.", th);
        }
    }

    public void sendRequest(final WVCallBackContext wVCallBackContext, final String str) {
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b(TAG, null, "MtopBridge JSParams: " + str);
        }
        final FrontEndParams frontEndParams = new FrontEndParams(str);
        MtopWVPlugin mtopWVPlugin = this.wvPluginRef.get();
        if (mtopWVPlugin != null) {
            frontEndParams.userAgent = mtopWVPlugin.getUserAgent();
            frontEndParams.pageUrl = mtopWVPlugin.getCurrentUrl();
        }
        scheduledExecutorService.submit(new Runnable() { // from class: com.taobao.mtop.wvplugin.MtopBridge.2
            @Override // java.lang.Runnable
            public void run() {
                Map jSParams;
                try {
                    jSParams = MtopBridge.this.parseJSParams(frontEndParams);
                    try {
                        if (jSParams != null) {
                            MtopJSBridge.sendMtopRequest(jSParams, MtopBridge.this.new MtopBridgeListener(wVCallBackContext, jSParams));
                            return;
                        }
                        TBSdkLog.d(MtopBridge.TAG, null, "MtopBridge parseJSParams failed. params:" + str);
                        MtopBridge.this.commitMtopJSStat(null, null, "MtopBridge parseJSParams failed.", MtopWVPlugin.PARAM_ERR, null);
                        MtopResult mtopResult = new MtopResult(wVCallBackContext);
                        mtopResult.addData("ret", new JSONArray().put(MtopWVPlugin.PARAM_ERR));
                        mtopResult.addData("code", "MtopBridge parseJSParams failed.");
                        MtopBridge.this.dispatchToMainThread(mtopResult);
                    } catch (Exception e) {
                        e = e;
                        TBSdkLog.e(MtopBridge.TAG, null, "MtopJSBridge sendMtopRequest failed.params:" + str, e);
                        MtopBridge.this.commitMtopJSStat(jSParams != null ? (String) jSParams.get("api") : null, jSParams != null ? (String) jSParams.get(MtopJSBridge.MtopJSParam.V) : null, "MtopJSBridge sendMtopRequest failed.", MtopWVPlugin.FAIL, null);
                        MtopResult mtopResult2 = new MtopResult(wVCallBackContext);
                        mtopResult2.addData("ret", new JSONArray().put(MtopWVPlugin.FAIL));
                        mtopResult2.addData("code", "MtopJSBridge sendMtopRequest failed.");
                        MtopBridge.this.dispatchToMainThread(mtopResult2);
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSParams = null;
                }
            }
        });
    }

    public void setWvPluginRef(MtopWVPlugin mtopWVPlugin) {
        this.wvPluginRef = new WeakReference<>(mtopWVPlugin);
    }
}
