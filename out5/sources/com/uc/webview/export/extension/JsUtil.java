package com.uc.webview.export.extension;

import android.webkit.ValueCallback;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public final class JsUtil {
    private static final String TAG = "JsUtil";

    public static void setV8OOMSnapshotCallback(ValueCallback<Map<String, Object>> valueCallback) {
        try {
            Sdk2CoreHost.impl().invoke(24466354, new Object[]{valueCallback});
        } catch (Throwable th) {
            Log.w(TAG, "setV8OOMSnapshotCallback falied", th);
        }
    }
}
