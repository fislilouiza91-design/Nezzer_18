package com.uc.webview.internal.android;

import android.webkit.ValueCallback;
import android.webkit.WebStorage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ValueCallback f49385a;

    public v(ValueCallback valueCallback) {
        this.f49385a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Map map = (Map) obj;
        ValueCallback valueCallback = this.f49385a;
        if (valueCallback != null) {
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                WebStorage.Origin origin = (WebStorage.Origin) entry.getValue();
                map2.put(entry.getKey(), new com.uc.webview.export.WebStorage.Origin(origin.getOrigin(), origin.getQuota(), origin.getUsage()));
            }
            valueCallback.onReceiveValue(map2);
        }
    }
}
