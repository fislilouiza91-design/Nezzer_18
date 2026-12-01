package com.taobao.mtop.statplugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WindVaneInterface;
import anetwork.channel.stat.NetworkStatCache;
import com.braintreepayments.api.c3;
import com.taobao.mtop.UTAdapter;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.HashMap;
import java.util.Iterator;
import mtopsdk.common.util.TBSdkLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopStatPlugin extends WVApiPlugin {
    public static final String API_SERVER_NAME = "MtopStatPlugin";
    private static final String TAG = "mtopsdk.MtopStatPlugin";

    public static void register() {
        WVPluginManager.registerPlugin(API_SERVER_NAME, MtopStatPlugin.class);
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, null, "register MtopStatPlugin succeed!");
        }
    }

    @WindVaneInterface
    public void commitUT(WVCallBackContext wVCallBackContext, String str) {
        HashMap map;
        try {
            if (TBSdkLog.a) {
                TBSdkLog.b(TAG, null, "[commitUT] params=" + str);
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("pageName");
            int i = jSONObject.getInt("eventId");
            String strOptString = jSONObject.optString(UTDataCollectorNodeColumn.ARG1);
            String strOptString2 = jSONObject.optString(UTDataCollectorNodeColumn.ARG2);
            String strOptString3 = jSONObject.optString(UTDataCollectorNodeColumn.ARG3);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(UTDataCollectorNodeColumn.ARGS);
            if (jSONObjectOptJSONObject != null) {
                HashMap map2 = new HashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String string2 = itKeys.next().toString();
                    map2.put(string2, jSONObjectOptJSONObject.optString(string2));
                }
                map = map2;
            } else {
                map = null;
            }
            UTAdapter.commit(string, i, strOptString, strOptString2, strOptString3, map);
            wVCallBackContext.success();
        } catch (JSONException e) {
            TBSdkLog.e(TAG, null, "JSON解析失败", e);
            wVCallBackContext.error("JSON解析失败");
        } catch (Exception e2) {
            TBSdkLog.e(TAG, null, "发生异常", e2);
            wVCallBackContext.error("发生异常");
        }
    }

    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (MtopConnection.REQ_MODE_GET.equals(str)) {
            getStat(wVCallBackContext, str2);
            return true;
        }
        if (!"commitUT".equals(str)) {
            return false;
        }
        commitUT(wVCallBackContext, str2);
        return true;
    }

    @WindVaneInterface
    public void getStat(WVCallBackContext wVCallBackContext, String str) {
        try {
            String string = new JSONObject(str).getString(ANetBridge.KEY_URL);
            String str2 = (String) NetworkStatCache.a.a.a.get(string);
            if (TBSdkLog.a) {
                TBSdkLog.b(TAG, null, "[getStat] url=" + string + " stat=" + str2);
            }
            if (c3.e(str)) {
                wVCallBackContext.success(str2);
            } else {
                wVCallBackContext.error(str2);
            }
        } catch (JSONException e) {
            TBSdkLog.e(TAG, null, "JSON解析失败", e);
            wVCallBackContext.error("JSON解析失败");
        } catch (Exception e2) {
            TBSdkLog.e(TAG, null, "发生异常", e2);
            wVCallBackContext.error("发生异常");
        }
    }
}
