package com.taobao.zcache.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.e;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.zcache.Environment;
import com.taobao.zcache.Error;
import com.taobao.zcache.IZCacheClientService;
import com.taobao.zcache.IZCacheLibraryLoader;
import com.taobao.zcache.IZCachePushService;
import com.taobao.zcache.ZCacheConfig;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ZCacheCoreManager {
    private static AssetManager _assetManager;
    private static ZCacheConfig _defaultConfig;
    private static ZCacheCoreProxy _zcacheCore;
    private static String _zcacheFolder;
    private static IZCacheClientService clientService;
    private static IZCachePushService pushService;
    private static final Lock _lock = new ReentrantLock();
    private static final AtomicBoolean soLoaded = new AtomicBoolean(false);
    private static boolean _hasContext = false;
    private static boolean _isMainProcess = false;
    private static final ConcurrentLinkedQueue<AcceptInfo> _accepts = new ConcurrentLinkedQueue<>();
    private static Error _lastError = new Error(9994, "context is null");
    private static int _initCount = 0;
    private static IZCacheLibraryLoader libraryLoader = new DefaultLibraryLoader();
    private static final AtomicBoolean hasSetup = new AtomicBoolean();

    static {
        try {
            pushService = new OrangePushService();
        } catch (NoClassDefFoundError unused) {
        }
        try {
            clientService = new DefaultClientService();
        } catch (NoClassDefFoundError unused2) {
        }
    }

    public static void beforeSetup() {
        if (hasSetup.compareAndSet(false, true)) {
            IZCachePushService iZCachePushService = pushService;
            if (iZCachePushService != null) {
                _zcacheCore.registerPushService(iZCachePushService);
            }
            IZCacheClientService iZCacheClientService = clientService;
            if (iZCacheClientService != null) {
                iZCacheClientService.addClientEventListener(_zcacheCore);
            }
        }
    }

    public static IZCacheCore core() {
        ZCacheCoreProxy zCacheCoreProxy;
        if (_zcacheCore == null && _hasContext && _initCount <= 5) {
            boolean z = false;
            if (loadSo()) {
                Lock lock = _lock;
                if (lock.tryLock()) {
                    Error error = null;
                    if (_zcacheCore == null) {
                        ZCacheCoreProxy zCacheCoreProxy2 = new ZCacheCoreProxy(_assetManager);
                        if (ZCacheCoreProxy.setProxyNative(zCacheCoreProxy2, _assetManager, _zcacheFolder, Monitor.supportAppMonitor, ConfigService.supportOrange)) {
                            _zcacheCore = zCacheCoreProxy2;
                            z = true;
                        } else {
                            error = new Error(9995, "JNI failed: proxy is null");
                            _lastError = error;
                        }
                    }
                    lock.unlock();
                    _initCount++;
                    if (error != null) {
                        reportSetupError(error);
                    }
                }
            }
            if (z && (zCacheCoreProxy = _zcacheCore) != null) {
                ZCacheConfig zCacheConfig = _defaultConfig;
                if (zCacheConfig != null) {
                    zCacheCoreProxy.setDefaultConfig(zCacheConfig);
                }
                for (AcceptInfo acceptInfo : _accepts) {
                    _zcacheCore.registerAccept(acceptInfo.name, acceptInfo.variantName, acceptInfo.accept);
                }
            }
        }
        return _zcacheCore;
    }

    private static String getProcessName(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return e.a();
        }
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean isMainProcess() {
        return _isMainProcess;
    }

    public static Error lastError() {
        return _lastError;
    }

    public static boolean loadSo() {
        AtomicBoolean atomicBoolean = soLoaded;
        if (atomicBoolean.get()) {
            return true;
        }
        Lock lock = _lock;
        boolean z = false;
        if (lock.tryLock()) {
            if (!atomicBoolean.get()) {
                String strLoad = libraryLoader.load("zcachecore");
                boolean z2 = strLoad == null;
                if (!z2) {
                    _lastError = new Error(9993, strLoad);
                }
                z = z2;
            }
            Error error = _lastError;
            lock.unlock();
            if (!z) {
                reportSetupError(error);
            }
        }
        return z;
    }

    public static RVLBuilder logLastError(String str) {
        return RVLLog.build(RVLLevel.Error, str).error(_lastError.getCode(), _lastError.getMessage());
    }

    public static void registerAccept(String str, String str2, String str3) {
        ZCacheCoreProxy zCacheCoreProxy = _zcacheCore;
        if (zCacheCoreProxy == null) {
            _accepts.add(new AcceptInfo(str, str2, str3));
        } else {
            zCacheCoreProxy.registerAccept(str, str2, str3);
        }
    }

    public static void registerClientService(@NonNull IZCacheClientService iZCacheClientService) {
        if (hasSetup.get()) {
            return;
        }
        clientService = iZCacheClientService;
        RVLLog.build(RVLLevel.Info, "ZCache/Setup").event("registerClientService").append("type", iZCacheClientService.getClass().getName()).done();
    }

    public static void registerLibraryLoader(@NonNull IZCacheLibraryLoader iZCacheLibraryLoader) {
        libraryLoader = iZCacheLibraryLoader;
        RVLLog.build(RVLLevel.Info, "ZCache/Setup").event("registerLibraryLoader").append("type", iZCacheLibraryLoader.getClass().getName()).done();
    }

    public static void registerPushService(@NonNull IZCachePushService iZCachePushService) {
        if (hasSetup.get()) {
            return;
        }
        pushService = iZCachePushService;
        RVLLog.build(RVLLevel.Info, "ZCache/Setup").event("registerPushService").append("type", iZCachePushService.getClass().getName()).done();
    }

    public static void registerUpdateListener(String str) {
        if (loadSo()) {
            ZCacheCoreProxy.registerUpdateListenerNative(str);
        }
    }

    private static void reportSetupError(Error error) {
        RVLLog.build(RVLLevel.Error, "ZCache/Setup").event("loadSO").error(error.getCode(), error.getMessage()).done();
        HashMap map = new HashMap();
        map.put("errorCode", Integer.toString(error.getCode()));
        map.put("errorMsg", error.getMessage());
        Monitor.commitMonitor("ZCache.Init", map, new HashMap());
    }

    public static void setConfig(@NonNull ZCacheConfig zCacheConfig) {
        ZCacheCoreProxy zCacheCoreProxy = _zcacheCore;
        if (zCacheCoreProxy == null) {
            _defaultConfig = zCacheConfig;
        } else {
            zCacheCoreProxy.setDefaultConfig(zCacheConfig);
        }
    }

    public static synchronized void setContext(Context context) {
        if (context != null) {
            try {
                if (!_hasContext) {
                    String processName = getProcessName(context);
                    String packageName = context.getPackageName();
                    boolean zEquals = TextUtils.equals(processName, packageName);
                    _isMainProcess = zEquals;
                    if (!zEquals) {
                        RVLLog.build(RVLLevel.Warn, "ZCache/Setup").event("setContext").error(-1, "Current process name \"%s\" is not equal to packageName \"%s\"", new Object[]{processName, packageName}).done();
                    }
                    _assetManager = context.getAssets();
                    String absolutePath = context.getDir("zcache", 0).getAbsolutePath();
                    _zcacheFolder = absolutePath;
                    if (!absolutePath.endsWith("/")) {
                        _zcacheFolder += "/";
                    }
                    _hasContext = true;
                    _lastError = new Error(9994, "ZCache is initializing");
                    core();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setEnv(@NonNull Environment environment) {
        if (loadSo()) {
            ZCacheCoreProxy.setEnvNative(environment.value);
        }
    }

    public static void setLocale(@Nullable String str) {
        if (loadSo()) {
            ZCacheCoreProxy.setLocaleNative(str);
        }
    }

    public static void unregisterUpdateListener(String str) {
        if (loadSo()) {
            ZCacheCoreProxy.unregisterUpdateListenerNative(str);
        }
    }
}
