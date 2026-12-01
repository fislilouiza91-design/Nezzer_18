package com.taobao.zcache;

import androidx.annotation.NonNull;
import com.taobao.zcache.core.ZCacheCoreManager;
import com.taobao.zcache.network.DownloadTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ZCacheService {
    public ZCacheService registerClientService(@NonNull IZCacheClientService iZCacheClientService) {
        if (iZCacheClientService != null) {
            ZCacheCoreManager.registerClientService(iZCacheClientService);
        }
        return this;
    }

    public ZCacheService registerLibraryLoader(@NonNull IZCacheLibraryLoader iZCacheLibraryLoader) {
        if (iZCacheLibraryLoader != null) {
            ZCacheCoreManager.registerLibraryLoader(iZCacheLibraryLoader);
        }
        return this;
    }

    public ZCacheService registerNetworkService(@NonNull IZCacheNetworkService iZCacheNetworkService) {
        if (iZCacheNetworkService != null) {
            DownloadTask.registerNetworkService(iZCacheNetworkService);
        }
        return this;
    }

    public ZCacheService registerPushService(@NonNull IZCachePushService iZCachePushService) {
        if (iZCachePushService != null) {
            ZCacheCoreManager.registerPushService(iZCachePushService);
        }
        return this;
    }
}
