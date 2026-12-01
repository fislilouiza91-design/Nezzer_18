package com.uc.webview.export.extension;

import android.content.Context;
import android.webkit.ValueCallback;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.export.WebResourceResponse;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public final class StorageUtils {
    private static final String TAG = "StorageUtils";

    @Api
    public interface BlobDownloadResult {
        public static final int BAD_PATH = 1;
        public static final int INVALID_BLOB = 2;
        public static final int IO_ERROR = 3;
        public static final int SUCCESS = 5;
        public static final int TIMESTAMP_ERROR = 4;
        public static final int UNKNOWN_ERROR = 0;
    }

    @Api
    public interface CoreDownloadResult {
        public static final int CANCELLED = 2;
        public static final int DOWNLOADING = 0;
        public static final int INTERRUPTED = 3;
        public static final int SUCCESS = 1;
    }

    public static void cancelCoreDownload(int i) {
        Sdk2CoreHost.impl().invoke(55081984, new Object[]{Integer.valueOf(i), "", Boolean.TRUE, null});
    }

    @Deprecated
    public static void clearDnsCache(String str) {
        DnsService.clearCache(str);
    }

    public static void clearHttpCache(Runnable runnable) {
        try {
            Sdk2CoreHost.impl().clearHttpCache(runnable);
        } catch (Throwable th) {
            Log.w(TAG, "clearHttpCache failed", th);
        }
    }

    public static void clearPrecacheResources(String[] strArr) {
        try {
            Sdk2CoreHost.impl().clearPrecacheResources(strArr);
        } catch (Throwable th) {
            Log.w(TAG, "clearPrecacheResources failed", th);
        }
    }

    public static void computeHttpCacheSize(ValueCallback<Long> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        try {
            Sdk2CoreHost.impl().computeHttpCacheSize(valueCallback);
        } catch (Throwable th) {
            Log.w(TAG, "computeHttpCacheSize failed", th);
        }
    }

    public static void deleteWebStorageData(String str, Runnable runnable) {
        if (str == null && runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th) {
                Log.w(TAG, "deleteWebStorageData falied", th);
                return;
            }
        }
        Sdk2CoreHost.impl().deleteWebStorageData(str, runnable);
    }

    public static void downloadBlobUrl(String str, String str2, ValueCallback<Integer> valueCallback) {
        Sdk2CoreHost.impl().invoke(19306955, new Object[]{str, str2, valueCallback});
    }

    public static void getAllUsernamePassword(Context context, ValueCallback<Map<String, String>[]> valueCallback) {
        try {
            Sdk2CoreHost.impl().getAllUsernamePassword(context, valueCallback);
        } catch (Throwable th) {
            Log.w(TAG, "getAllUsernamePassword falied", th);
        }
    }

    public static void getResourceFromHttpCache(String str, ValueCallback<WebResourceResponse> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        try {
            Sdk2CoreHost.impl().getResourceFromHttpCache(str, valueCallback);
        } catch (Throwable th) {
            Log.e(TAG, "getResourceFromHttpCache failed", th);
        }
    }

    public static void precacheResources(Map<String, WebResourceResponse> map, Map<String, String> map2) {
        try {
            Sdk2CoreHost.impl().precacheResources(map, map2);
        } catch (Throwable th) {
            Log.w(TAG, "precacheResources failed", th);
        }
    }

    public static void preloadResource(String str, int i, int i2, Map<String, String> map, ValueCallback<WebResourceResponse> valueCallback) {
        try {
            Sdk2CoreHost.impl().preloadResource(str, i, i2, map, valueCallback);
        } catch (Throwable th) {
            Log.w(TAG, "preloadResource falied", th);
        }
    }

    public static void reloadFonts() {
        try {
            Sdk2CoreHost.impl().reloadFonts();
        } catch (Throwable th) {
            Log.w(TAG, "reloadFonts falied", th);
        }
    }

    public static void removeResourcesFromHttpCache(String[] strArr, Runnable runnable) {
        try {
            Sdk2CoreHost.impl().removeResourcesFromHttpCache(strArr, runnable);
        } catch (Throwable th) {
            Log.w(TAG, "removeResourcesFromHttpCache falied", th);
        }
    }

    public static void setHttpCacheMaxSize(int i, ValueCallback<Boolean> valueCallback) {
        try {
            Sdk2CoreHost.impl().setHttpCacheMaxSize(i, valueCallback);
        } catch (Throwable th) {
            Log.w(TAG, "setHttpCacheMaxSize falied", th);
        }
    }

    public static void setOfflineResourceClient(IOfflineResourceClient iOfflineResourceClient) {
        try {
            Sdk2CoreHost.impl().setOfflineResourceClient(iOfflineResourceClient);
        } catch (Throwable th) {
            Log.w(TAG, "setOfflineResourceClient falied", th);
        }
    }

    public static void startCoreDownload(int i, String str, ValueCallback<Integer> valueCallback) {
        Sdk2CoreHost.impl().invoke(55081984, new Object[]{Integer.valueOf(i), str, Boolean.FALSE, valueCallback});
    }

    @Deprecated
    public static void updateDnsCache(String[] strArr) {
        DnsService.updateCache(strArr);
    }
}
