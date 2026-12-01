package com.taobao.zcache;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.zcache.api.ZCacheAPI;
import com.taobao.zcache.core.IZCacheCore;
import com.taobao.zcache.core.PackUpdateCallback;
import com.taobao.zcache.core.Tasks;
import com.taobao.zcache.core.UpdateManager;
import com.taobao.zcache.core.ZCacheCoreManager;
import com.taobao.zcache.network.DownloadTask;
import com.ugc.aaf.base.net.error.NetError;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ZCache {
    private static final String ConfigGroupName = "ZCache";
    static final int ManualStartUpdate = 1;
    private static Context context;
    private static final ZCacheService _service = new ZCacheService();
    private static boolean initialized = false;

    @Deprecated
    public static void clean() {
        String string;
        try {
            throw new Exception();
        } catch (Exception e) {
            StackTraceElement[] stackTrace = e.getStackTrace();
            if (stackTrace.length > 1) {
                string = stackTrace[1].toString();
                if (stackTrace.length > 2) {
                    StringBuilder sbB = v.b(string, "\n");
                    sbB.append(stackTrace[2].toString());
                    string = sbB.toString();
                }
            } else {
                string = "Unknown";
            }
            clear(string);
        }
    }

    public static void cleanup() {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            ZCacheCoreManager.logLastError("ZCache/Task").event("cleanup").done();
        } else if (ZCacheCoreManager.isMainProcess()) {
            iZCacheCoreCore.cleanup();
        } else {
            RVLLog.build(RVLLevel.Error, "ZCache/Task").event("cleanup").error(NetError.CODE_SERVER_RESULT_ERROR, "sub process cleanup disabled").done();
        }
    }

    public static void clear(@NonNull String str) {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            ZCacheCoreManager.logLastError("ZCache/Task").event("clear").append(TLogEventConst.PARAM_UPLOAD_REASON, str).done();
        } else if (ZCacheCoreManager.isMainProcess()) {
            iZCacheCoreCore.clear(str);
        } else {
            RVLLog.build(RVLLevel.Error, "ZCache/Task").event("clear").error(NetError.CODE_SERVER_RESULT_ERROR, "sub process clear disabled").append(TLogEventConst.PARAM_UPLOAD_REASON, str).done();
        }
    }

    public static void clearResource(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore != null) {
            iZCacheCoreCore.clearResource(str, str2, str3);
        }
    }

    public static String getACacheRootPath(@NonNull String str, @Nullable String str2) {
        IZCacheCore iZCacheCoreCore;
        if (str == null || (iZCacheCoreCore = ZCacheCoreManager.core()) == null) {
            return null;
        }
        return iZCacheCoreCore.getACacheRootPath(str, str2);
    }

    public static long getAccessAPI() {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            return 0L;
        }
        return iZCacheCoreCore.getAccessAPI();
    }

    public static Context getContext() {
        return context;
    }

    @Deprecated
    public static IZCacheLibraryLoader getLibraryLoader() {
        return null;
    }

    @Deprecated
    public static IZCacheNetworkService getNetworkService() {
        return null;
    }

    public static ResourceResponse getResource(@NonNull ResourceRequest resourceRequest) {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        return iZCacheCoreCore == null ? ResourceResponse.getErrorResponse(ZCacheCoreManager.lastError()) : iZCacheCoreCore.getResource(resourceRequest);
    }

    private static Error getSubProcessUpdateDisabledError() {
        return new Error(NetError.CODE_SERVER_RESULT_ERROR, "sub process update disabled");
    }

    public static void installPreload() {
        installPreload("preload_packageapp.zip");
    }

    @Deprecated
    public static boolean isPackInstalled(@NonNull String str) {
        IZCacheCore iZCacheCoreCore;
        if (str == null || (iZCacheCoreCore = ZCacheCoreManager.core()) == null) {
            return false;
        }
        return iZCacheCoreCore.isInstalled(new PackRequest(str));
    }

    @Deprecated
    public static boolean isResourceInstalled(@NonNull String str) {
        IZCacheCore iZCacheCoreCore;
        if (str == null || (iZCacheCoreCore = ZCacheCoreManager.core()) == null) {
            return false;
        }
        return iZCacheCoreCore.isResourceInstalled(new ResourceRequest(str));
    }

    public static void prefetch(@NonNull final List<String> list, @NonNull final String str) {
        if (list == null || list.size() == 0) {
            return;
        }
        if (ZCacheCoreManager.core() != null) {
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.ZCache.3
                @Override // java.lang.Runnable
                public void run() {
                    ZCacheCoreManager.core().prefetch(list, str);
                }
            });
            return;
        }
        RVLBuilder rVLBuilderAppend = ZCacheCoreManager.logLastError("ZCache/Prefetch").event("trigger").append("origin", str);
        JSONObject jSONObject = new JSONObject();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            rVLBuilderAppend.append(it.next(), jSONObject);
        }
        rVLBuilderAppend.done();
    }

    private static void registerAPI(boolean z) {
        if (z) {
            try {
                WVPluginManager.registerPlugin(ConfigGroupName, ZCacheAPI.class);
            } catch (Exception | NoClassDefFoundError unused) {
            }
        }
    }

    public static void registerAccept(String str, String str2, String str3) {
        ZCacheCoreManager.registerAccept(str, str2, str3);
    }

    @Deprecated
    public static void registerClientService(@NonNull IZCacheClientService iZCacheClientService) {
        _service.registerClientService(iZCacheClientService);
    }

    @Deprecated
    public static void registerLibraryLoader(@NonNull IZCacheLibraryLoader iZCacheLibraryLoader) {
        _service.registerLibraryLoader(iZCacheLibraryLoader);
    }

    @Deprecated
    public static void registerNetworkService(@NonNull IZCacheNetworkService iZCacheNetworkService) {
        _service.registerNetworkService(iZCacheNetworkService);
    }

    private static void registerOrangeListener() {
        try {
            OrangeConfig.getInstance().registerListener(new String[]{ConfigGroupName}, new OConfigListener() { // from class: com.taobao.zcache.ZCache.2
                @Override // com.taobao.orange.OConfigListener
                public void onConfigUpdate(String str, Map<String, String> map) {
                    if (ZCache.ConfigGroupName.equals(str)) {
                        String str2 = OrangeConfig.getInstance().getConfigs(ZCache.ConfigGroupName).get("useCustomBizId");
                        DownloadTask.useCustomBizId = str2 != null && "1".contentEquals(str2);
                    }
                }
            }, true);
        } catch (NoClassDefFoundError unused) {
        }
    }

    @Deprecated
    public static void registerPushService(@NonNull IZCachePushService iZCachePushService) {
        _service.registerPushService(iZCachePushService);
    }

    public static void registerUpdateListener(ZCacheUpdateFinishedCallback zCacheUpdateFinishedCallback, boolean z) {
        UpdateManager.registerUpdateListener(zCacheUpdateFinishedCallback, z);
    }

    public static void removeACache(@NonNull String str, @Nullable String str2) {
        IZCacheCore iZCacheCoreCore;
        if (str == null || (iZCacheCoreCore = ZCacheCoreManager.core()) == null || !ZCacheCoreManager.isMainProcess()) {
            return;
        }
        iZCacheCoreCore.removePack(new PackRequest(str, str2));
    }

    public static ZCacheService service() {
        return _service;
    }

    public static void setConfig(@NonNull ZCacheConfig zCacheConfig) {
        ZCacheCoreManager.setConfig(zCacheConfig);
    }

    public static void setContext(@NonNull Context context2) {
        if (context2 == null) {
            return;
        }
        if (context2 instanceof Activity) {
            new AndroidRuntimeException("Cannot use context which instance of Activity").printStackTrace();
            return;
        }
        context = context2;
        RVLLog.setup(context2);
        ZCacheCoreManager.setContext(context);
    }

    public static void setEnv(@NonNull Environment environment) {
        if (environment != null) {
            ZCacheCoreManager.setEnv(environment);
        }
    }

    public static void setLocale(@Nullable String str) {
        ZCacheCoreManager.setLocale(str);
    }

    @Deprecated
    public static void setPackMinSeq(@NonNull String str, long j) {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore != null) {
            iZCacheCoreCore.setPackMinSeq(str, j, "Native");
        }
    }

    public static void setup(Context context2, String str, String str2) {
        setup(context2, str, str2, 0);
    }

    public static void startUpdate() {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore != null) {
            iZCacheCoreCore.startUpdate();
        }
    }

    @Deprecated
    public static void startUpdateQueue() {
    }

    public static void syncSubProcessConfig() {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore != null) {
            iZCacheCoreCore.syncSubProcessConfig();
        }
    }

    public static void unregisterUpdateListener(ZCacheUpdateFinishedCallback zCacheUpdateFinishedCallback) {
        UpdateManager.unregisterUpdateListener(zCacheUpdateFinishedCallback);
    }

    public static void updatePack(@NonNull PackRequest packRequest, @Nullable PackUpdateResultCallback packUpdateResultCallback) {
        updatePack(packRequest, packUpdateResultCallback, (PackUpdateProgressCallback) null);
    }

    public static void installPreload(@NonNull String str) {
        if (ZCacheCoreManager.isMainProcess()) {
            IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
            if (iZCacheCoreCore == null) {
                ZCacheCoreManager.logLastError("ZCache/Preload").event("install").append("file", str).done();
            } else {
                iZCacheCoreCore.installPreload(str);
            }
        }
    }

    public static void registerUpdateListener(@NonNull String str, @NonNull PackUpdateFinishedCallback packUpdateFinishedCallback) {
        if (str == null || packUpdateFinishedCallback == null) {
            return;
        }
        UpdateManager.registerUpdateListener(str, packUpdateFinishedCallback);
    }

    public static void setup(Context context2, String str, String str2, int i) {
        if (context2 != null) {
            setContext(context2);
        }
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            ZCacheCoreManager.logLastError("ZCache/Setup").event("setup").done();
            return;
        }
        if (initialized) {
            return;
        }
        initialized = true;
        if (!ZCacheCoreManager.isMainProcess()) {
            iZCacheCoreCore.setupSubProcess();
            registerAPI(false);
            return;
        }
        ZCacheCoreManager.beforeSetup();
        registerOrangeListener();
        iZCacheCoreCore.setup(str, str2, i);
        registerAPI(true);
        Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.ZCache.1
            @Override // java.lang.Runnable
            public void run() {
                ZCache.installPreload();
            }
        });
    }

    public static void unregisterUpdateListener(@NonNull String str, @NonNull PackUpdateFinishedCallback packUpdateFinishedCallback) {
        if (str == null || packUpdateFinishedCallback == null) {
            return;
        }
        UpdateManager.unregisterUpdateListener(str, packUpdateFinishedCallback);
    }

    public static void updatePack(@NonNull final PackRequest packRequest, @Nullable final PackUpdateResultCallback packUpdateResultCallback, @Nullable final PackUpdateProgressCallback packUpdateProgressCallback) {
        if (packRequest == null || TextUtils.isEmpty(packRequest.getName())) {
            if (packUpdateResultCallback != null) {
                packUpdateResultCallback.finish(null, new PackUpdateResult(null, false, new Error(1001, "packName is null or empty")));
                return;
            }
            return;
        }
        String name = packRequest.getName();
        final IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            ZCacheCoreManager.logLastError("ZCache/UpdatePack").event("finished").append(OfficialTabModelKey.NAME, name).done();
            if (packUpdateResultCallback != null) {
                packUpdateResultCallback.finish(name, new PackUpdateResult(name, false, ZCacheCoreManager.lastError()));
                return;
            }
            return;
        }
        if (ZCacheCoreManager.isMainProcess()) {
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.ZCache.4
                @Override // java.lang.Runnable
                public void run() {
                    PackUpdateCallback packUpdateCallback;
                    if (packUpdateResultCallback != null) {
                        packUpdateCallback = new PackUpdateCallback();
                        packUpdateCallback.resultCallback = packUpdateResultCallback;
                    } else {
                        packUpdateCallback = null;
                    }
                    iZCacheCoreCore.updatePack(packRequest, packUpdateCallback, packUpdateProgressCallback);
                }
            });
        } else if (packUpdateResultCallback != null) {
            packUpdateResultCallback.finish(name, new PackUpdateResult(name, false, getSubProcessUpdateDisabledError()));
        }
    }

    @Deprecated
    public static boolean isPackInstalled(@NonNull PackRequest packRequest) {
        if (packRequest == null) {
            return false;
        }
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            packRequest.setError(ZCacheCoreManager.lastError());
            return false;
        }
        return iZCacheCoreCore.isInstalled(packRequest);
    }

    @Deprecated
    public static boolean isResourceInstalled(@NonNull ResourceRequest resourceRequest) {
        IZCacheCore iZCacheCoreCore;
        if (resourceRequest == null || (iZCacheCoreCore = ZCacheCoreManager.core()) == null) {
            return false;
        }
        return iZCacheCoreCore.isResourceInstalled(resourceRequest);
    }

    public static void getResource(@NonNull final ResourceRequest resourceRequest, @NonNull final ResourceResponseCallback resourceResponseCallback) {
        if (resourceResponseCallback == null) {
            return;
        }
        final IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            resourceResponseCallback.finish(ResourceResponse.getErrorResponse(ZCacheCoreManager.lastError()));
        } else {
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.ZCache.5
                @Override // java.lang.Runnable
                public void run() {
                    iZCacheCoreCore.getResource(resourceRequest, resourceResponseCallback);
                }
            });
        }
    }

    @Deprecated
    public static void prefetch(@NonNull List<String> list) {
        String string;
        try {
            throw new Exception();
        } catch (Exception e) {
            StackTraceElement[] stackTrace = e.getStackTrace();
            if (stackTrace.length > 1) {
                string = stackTrace[1].toString();
                if (stackTrace.length > 2) {
                    StringBuilder sbB = v.b(string, "\n");
                    sbB.append(stackTrace[2].toString());
                    string = sbB.toString();
                }
            } else {
                string = "Unknown";
            }
            prefetch(list, string);
        }
    }

    @Deprecated
    public static void updatePack(@NonNull PackRequest packRequest, @Nullable PackUpdateFinishedCallback packUpdateFinishedCallback) {
        updatePack(packRequest, packUpdateFinishedCallback, (PackUpdateProgressCallback) null);
    }

    @Deprecated
    public static void updatePack(@NonNull final PackRequest packRequest, @Nullable final PackUpdateFinishedCallback packUpdateFinishedCallback, @Nullable final PackUpdateProgressCallback packUpdateProgressCallback) {
        if (packRequest == null || TextUtils.isEmpty(packRequest.getName())) {
            if (packUpdateFinishedCallback != null) {
                packUpdateFinishedCallback.finish(null, new Error(1001, "packName is null or empty"));
                return;
            }
            return;
        }
        String name = packRequest.getName();
        final IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            ZCacheCoreManager.logLastError("ZCache/UpdatePack").event("finished").append(OfficialTabModelKey.NAME, name).done();
            if (packUpdateFinishedCallback != null) {
                packUpdateFinishedCallback.finish(name, ZCacheCoreManager.lastError());
                return;
            }
            return;
        }
        if (ZCacheCoreManager.isMainProcess()) {
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.ZCache.6
                @Override // java.lang.Runnable
                public void run() {
                    PackUpdateCallback packUpdateCallback;
                    if (packUpdateFinishedCallback != null) {
                        packUpdateCallback = new PackUpdateCallback();
                        packUpdateCallback.finishedCallback = packUpdateFinishedCallback;
                    } else {
                        packUpdateCallback = null;
                    }
                    iZCacheCoreCore.updatePack(packRequest, packUpdateCallback, packUpdateProgressCallback);
                }
            });
        } else if (packUpdateFinishedCallback != null) {
            packUpdateFinishedCallback.finish(name, getSubProcessUpdateDisabledError());
        }
    }
}
