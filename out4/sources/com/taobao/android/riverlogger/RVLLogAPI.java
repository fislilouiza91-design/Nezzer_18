package com.taobao.android.riverlogger;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.android.riverlogger.inspector.ChannelManager;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RVLLogAPI {
    public static void closeRemote() {
        ChannelManager.closeRemote("user close");
    }

    public static void log(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            RVLLevel rVLLevel = RVLLevel.parse(jSONObject.opt(FirebaseAnalytics.Param.LEVEL));
            if (rVLLevel.value > RVLLog.getLogLevel().value) {
                return;
            }
            String strOptString = jSONObject.optString("event");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            RVLInfo rVLInfo = new RVLInfo(rVLLevel, str, System.currentTimeMillis());
            rVLInfo.isStructured = true;
            rVLInfo.setEvent(strOptString);
            rVLInfo.setTraceId(jSONObject.optString(ProtocolConst.KEY_ID));
            String strOptString2 = jSONObject.optString("parentId");
            if (TextUtils.isEmpty(strOptString2)) {
                rVLInfo.setParentId(str2);
            } else {
                rVLInfo.setParentId(strOptString2);
            }
            if (rVLInfo.updateErrorCode(jSONObject.opt("errorCode"))) {
                String strOptString3 = jSONObject.optString("errorMsg");
                if (!TextUtils.isEmpty(strOptString3)) {
                    rVLInfo.errorMsg = strOptString3;
                }
            }
            Object objOpt = jSONObject.opt("ext");
            if (objOpt != null) {
                JSONStringer jSONStringer = new JSONStringer();
                try {
                    jSONStringer.array();
                    jSONStringer.value(objOpt);
                    jSONStringer.endArray();
                    String string = jSONStringer.toString();
                    rVLInfo.ext = string.substring(1, string.length() - 1);
                } catch (JSONException unused) {
                }
            }
            RVLLog.log(rVLInfo);
        } catch (JSONException unused2) {
            RVLInfo rVLInfo2 = new RVLInfo(RVLLevel.Info, str, System.currentTimeMillis());
            rVLInfo2.ext = str3;
            RVLLog.log(rVLInfo2);
        }
    }

    public static void logRaw(@NonNull RVLLevel rVLLevel, @NonNull String str, double d, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        RVLInfo rVLInfo = new RVLInfo(rVLLevel, str, (long) d);
        rVLInfo.isStructured = true;
        rVLInfo.setEvent(str2);
        rVLInfo.setTraceId(str3);
        rVLInfo.setParentId(str4);
        if (rVLInfo.updateErrorCode(str5)) {
            rVLInfo.errorMsg = str6;
        }
        if (str7 != null) {
            rVLInfo.ext = str7;
        }
        RVLLog.log(rVLInfo);
    }

    public static void openPageRelatedRemote(@NonNull String str, @NonNull String str2, @Nullable RVLRemoteConnectCallback rVLRemoteConnectCallback) {
        if (!TextUtils.isEmpty(str2)) {
            ChannelManager.openRemote(str, str2, true, rVLRemoteConnectCallback);
        } else if (rVLRemoteConnectCallback != null) {
            rVLRemoteConnectCallback.finish(false, "Invalid sessionId");
        }
    }

    public static void openRemote(@NonNull String str, @NonNull String str2, @Nullable RVLRemoteConnectCallback rVLRemoteConnectCallback) {
        if (!TextUtils.isEmpty(str2)) {
            ChannelManager.openRemote(str, str2, false, rVLRemoteConnectCallback);
        } else if (rVLRemoteConnectCallback != null) {
            rVLRemoteConnectCallback.finish(false, "Invalid connectId");
        }
    }
}
