package android.taobao.windvane.standardmodal;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.h;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVStandardEventCenter extends WVApiPlugin {
    public static void postNotificationToJS(h hVar, String str, String str2) {
        WVCallBackContext.fireEvent(hVar, str, str2);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"postNotificationToNative".equals(str)) {
            return false;
        }
        postNotificationToNative(str2, wVCallBackContext);
        return true;
    }

    public void postNotificationToNative(String str, WVCallBackContext wVCallBackContext) {
        d.c().e(3005, null, null, str, wVCallBackContext);
        wVCallBackContext.success();
    }

    public static void postNotificationToJS(String str, String str2) {
        d.c().e(3006, null, null, str, str2);
    }
}
