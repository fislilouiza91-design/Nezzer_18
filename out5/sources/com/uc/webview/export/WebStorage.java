package com.uc.webview.export;

import android.webkit.ValueCallback;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.internal.android.w;
import com.uc.webview.internal.h;
import com.uc.webview.internal.interfaces.IWebStorage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class WebStorage {
    private static HashMap<Integer, WebStorage> sInstances;
    private IWebStorage mWebStorage;

    private WebStorage(IWebStorage iWebStorage) {
        this.mWebStorage = iWebStorage;
    }

    public static WebStorage getInstance() {
        h.a();
        return getInstance(h.b.get());
    }

    public void deleteAllData() {
        this.mWebStorage.deleteAllData();
    }

    public void deleteOrigin(String str) {
        this.mWebStorage.deleteOrigin(str);
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        this.mWebStorage.getOrigins(valueCallback);
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.mWebStorage.getQuotaForOrigin(str, valueCallback);
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.mWebStorage.getUsageForOrigin(str, valueCallback);
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j) {
        this.mWebStorage.setQuotaForOrigin(str, j);
    }

    public String toString() {
        return "WebStorage@" + hashCode() + "[" + this.mWebStorage + "]";
    }

    @Api
    public static class Origin {
        private String mOrigin;
        private long mQuota;
        private long mUsage;

        public Origin(String str, long j, long j2) {
            this.mOrigin = str;
            this.mQuota = j;
            this.mUsage = j2;
        }

        public String getOrigin() {
            return this.mOrigin;
        }

        public long getQuota() {
            return this.mQuota;
        }

        public long getUsage() {
            return this.mUsage;
        }

        public Origin(String str, long j) {
            this.mUsage = 0L;
            this.mOrigin = str;
            this.mQuota = j;
        }

        public Origin(String str) {
            this.mQuota = 0L;
            this.mUsage = 0L;
            this.mOrigin = str;
        }
    }

    public static WebStorage getInstance(WebView webView) {
        return getInstance(webView.getCurrentViewCoreType());
    }

    private static synchronized WebStorage getInstance(int i) throws RuntimeException {
        WebStorage webStorage;
        IWebStorage webStorage2;
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            webStorage = sInstances.get(Integer.valueOf(i));
            if (webStorage == null) {
                if (com.uc.webview.internal.c.a(i)) {
                    webStorage2 = new w();
                } else {
                    webStorage2 = com.uc.webview.internal.c.a().getWebStorage();
                }
                webStorage = new WebStorage(webStorage2);
                sInstances.put(Integer.valueOf(i), webStorage);
            }
        } catch (Throwable th) {
            throw th;
        }
        return webStorage;
    }
}
