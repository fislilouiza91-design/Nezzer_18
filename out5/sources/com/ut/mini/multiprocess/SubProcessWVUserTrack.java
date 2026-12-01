package com.ut.mini.multiprocess;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.taobao.process.interaction.common.PRProxy;
import com.ut.mini.UTAnalytics;
import com.ut.mini.internal.UTTeamWork;
import com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SubProcessWVUserTrack extends WVApiPlugin {
    private IUTSubProcessProxy subProcessProxy = (IUTSubProcessProxy) PRProxy.get(IUTSubProcessProxy.class);

    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("toUT".equals(str)) {
            toUT(str2, wVCallBackContext);
            return true;
        }
        if ("toUT2".equalsIgnoreCase(str)) {
            toUT2(str2, wVCallBackContext);
            return true;
        }
        if ("turnOnUTRealtimeDebug".equals(str)) {
            turnOnUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOffUTRealtimeDebug".equals(str)) {
            turnOffUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOnRealtimeDebug".equals(str)) {
            turnOnUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOffRealtimeDebug".equals(str)) {
            turnOffUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("selfCheck".equals(str)) {
            return true;
        }
        if (!"skipPage".equals(str)) {
            return false;
        }
        try {
            UTAnalytics.getInstance().getDefaultTracker().skipPage(((WVApiPlugin) this).mContext);
        } catch (Throwable unused) {
        }
        return true;
    }

    public final void toUT(String str, WVCallBackContext wVCallBackContext) {
        Context context = ((WVApiPlugin) this).mContext;
        if (context != null) {
            this.subProcessProxy.toUT(context.hashCode(), str);
        }
        wVCallBackContext.success();
    }

    public void toUT2(String str, WVCallBackContext wVCallBackContext) {
        Context context = ((WVApiPlugin) this).mContext;
        if (context != null) {
            this.subProcessProxy.toUT2(context.hashCode(), str);
        }
        wVCallBackContext.success();
    }

    public final void turnOffUTRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        try {
            UTTeamWork.getInstance().turnOffRealTimeDebug();
        } catch (JSONException unused) {
            wVCallBackContext.error();
        }
        wVCallBackContext.success();
    }

    public final void turnOnUTRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject object = JSON.parseObject(str);
                Set<String> setKeySet = object.keySet();
                HashMap map = new HashMap();
                if (setKeySet != null && setKeySet.size() > 0) {
                    for (String str2 : setKeySet) {
                        map.put(str2, object.get(str2).toString());
                    }
                    UTTeamWork.getInstance().turnOnRealTimeDebug(map);
                }
            } catch (JSONException unused) {
                wVCallBackContext.error();
            }
        }
        wVCallBackContext.success();
    }
}
