package com.taobao.zcache;

import androidx.annotation.Nullable;
import com.taobao.zcache.model.ZCacheResourceResponse;
import com.taobao.zcachecorewrapper.IZCacheCore;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class ZCacheManager {
    private static ZCacheManager INSTANCE;

    private ZCacheManager() {
    }

    public static ZCacheManager instance() {
        if (INSTANCE == null) {
            synchronized (ZCacheManager.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new ZCacheManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return INSTANCE;
    }

    @Deprecated
    public String getMiniAppFilePath(String str, String str2) {
        return ZCache.getACacheRootPath(str, str2);
    }

    @Deprecated
    public String getSeesionID() {
        return "";
    }

    @Deprecated
    public ZCacheResourceResponse getZCacheResource(String str) {
        return getZCacheResource(str, new HashMap());
    }

    @Deprecated
    public void initApps(Set<String> set) {
    }

    @Deprecated
    public void installPreload(String str) {
        ZCache.installPreload(str);
    }

    @Deprecated
    public void invokeZCacheDev(String str, String str2, Object obj) {
    }

    @Deprecated
    public boolean isAppInstall(String str) {
        return ZCache.isPackInstalled(new PackRequest(str));
    }

    @Deprecated
    public boolean isResourceInstalled(String str) {
        return ZCache.isResourceInstalled(str);
    }

    @Deprecated
    public void onBackground() {
    }

    @Deprecated
    public void onForeground() {
    }

    @Deprecated
    public void receiveZConfigUpdateMessage(List<String> list, long j12) {
    }

    @Deprecated
    public void removeAZCache(String str) {
        ZCache.removeACache(str, null);
    }

    @Deprecated
    public void removeAllZCache() {
        ZCache.clean();
    }

    @Deprecated
    public void startUpdateQueue() {
    }

    @Deprecated
    public void syncSubProcessConfig() {
        ZCache.syncSubProcessConfig();
    }

    @Deprecated
    public void update(Set<String> set, int i12) {
    }

    @Deprecated
    public void updatePack(String str, String str2, int i12, final IZCacheCore.UpdateCallback updateCallback) {
        ZCache.updatePack(new PackRequest(str, str2), new PackUpdateFinishedCallback() { // from class: com.taobao.zcache.ZCacheManager.1
            @Override // com.taobao.zcache.PackUpdateFinishedCallback
            public void finish(String str3, Error error) {
                IZCacheCore.UpdateCallback updateCallback2 = updateCallback;
                if (updateCallback2 != null) {
                    updateCallback2.finish(str3, new com.taobao.zcachecorewrapper.model.Error(error));
                }
            }
        });
    }

    @Deprecated
    public ZCacheResourceResponse getZCacheResource(String str, @Nullable Map<String, String> map) {
        ResourceResponse resource = ZCache.getResource(new ResourceRequest(str, map));
        ZCacheResourceResponse zCacheResourceResponse = new ZCacheResourceResponse();
        if (resource == null) {
            zCacheResourceResponse.isSuccess = false;
            zCacheResourceResponse.status = 0;
            zCacheResourceResponse.zcacheInfo = ZCacheResourceResponse.ZCACHE_NO_RESPONSE;
            return zCacheResourceResponse;
        }
        Map<String, String> header = resource.getHeader();
        zCacheResourceResponse.headers = header;
        if (header == null || !header.containsKey("X-ZCache-Info")) {
            zCacheResourceResponse.zcacheInfo = ZCacheResourceResponse.ZCACHE_NO_HEADER;
        } else {
            zCacheResourceResponse.zcacheInfo = zCacheResourceResponse.headers.get("X-ZCache-Info");
        }
        if (resource.getError() != null) {
            zCacheResourceResponse.isSuccess = false;
            zCacheResourceResponse.status = 1;
            return zCacheResourceResponse;
        }
        zCacheResourceResponse.inputStream = new ByteArrayInputStream(resource.getData());
        zCacheResourceResponse.isSuccess = true;
        zCacheResourceResponse.status = 2;
        return zCacheResourceResponse;
    }
}
