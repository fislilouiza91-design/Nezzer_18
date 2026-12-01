package com.uc.webview.export.extension;

import com.uc.webview.base.IExtender;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class DnsService {
    private static final String TAG = "DnsService";

    @Api
    public static class IDomainResolver implements IExtender {
        @Override // com.uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public String[] resolve(String str, Map<String, String> map) {
            return null;
        }
    }

    public static void clearCache(String str) {
        try {
            Sdk2CoreHost.impl().clearDnsCache(str);
        } catch (Throwable th) {
            Log.w(TAG, "clearCache falied", th);
        }
    }

    public static void setDoaminResolver(IDomainResolver iDomainResolver) {
        try {
            Sdk2CoreHost.impl().invoke(485851940, new Object[]{iDomainResolver});
        } catch (Throwable unused) {
        }
    }

    public static void updateCache(String[] strArr) {
        try {
            Sdk2CoreHost.impl().updateDnsCache(strArr);
        } catch (Throwable th) {
            Log.w(TAG, "updateCache failed", th);
        }
    }
}
