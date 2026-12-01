package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import anet.channel.g;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVApplication extends WVApiPlugin {
    private void getAppState(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        wVResult.addData("state", g.m() ? "background" : "active");
        wVCallBackContext.success(wVResult);
    }

    private void getNotificationSettings(WVCallBackContext wVCallBackContext, String str) {
        WVResult wVResult = new WVResult();
        if (Build.VERSION.SDK_INT < 22) {
            wVResult.addData(AHEScrollableLayout.MSG_PROPERTY_status, AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN);
            wVCallBackContext.success(wVResult);
        } else if (WVUtils.isNotificationEnabled(this.mContext)) {
            wVResult.addData(AHEScrollableLayout.MSG_PROPERTY_status, "authorized");
            wVCallBackContext.success(wVResult);
        } else {
            wVResult.addData(AHEScrollableLayout.MSG_PROPERTY_status, "denied");
            wVCallBackContext.success(wVResult);
        }
    }

    private void openSettings(WVCallBackContext wVCallBackContext, String str) {
        String strOptString;
        try {
            try {
                strOptString = new JSONObject(str).optString("type", CodeInputView.EMPTY_TEXT);
            } catch (JSONException unused) {
                wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
                strOptString = null;
            }
            if (!"Notification".equals(strOptString)) {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                Context context = this.mContext;
                if (context != null) {
                    intent.setData(Uri.fromParts("package", context.getPackageName(), null));
                    this.mContext.startActivity(intent);
                    wVCallBackContext.success();
                    return;
                } else {
                    WVResult wVResult = new WVResult();
                    wVResult.addData("msg", "fail to open Application Settings");
                    wVCallBackContext.error(wVResult);
                    return;
                }
            }
            Intent intent2 = new Intent();
            intent2.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent2.putExtra("app_package", this.mContext.getPackageName());
            intent2.putExtra("app_uid", this.mContext.getApplicationInfo().uid);
            Context context2 = this.mContext;
            if (context2 != null) {
                context2.startActivity(intent2);
                wVCallBackContext.success();
            } else {
                WVResult wVResult2 = new WVResult();
                wVResult2.addData("msg", "fail to open Notification Settings");
                wVCallBackContext.error(wVResult2);
            }
        } catch (Throwable unused2) {
            wVCallBackContext.error();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("getNotificationSettings".equals(str)) {
            getNotificationSettings(wVCallBackContext, str2);
            return true;
        }
        if ("openSettings".equals(str)) {
            openSettings(wVCallBackContext, str2);
            return true;
        }
        if (!"appState".equals(str)) {
            return false;
        }
        getAppState(wVCallBackContext, str2);
        return true;
    }
}
