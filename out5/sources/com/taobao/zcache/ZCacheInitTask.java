package com.taobao.zcache;

import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import c1.n;
import com.taobao.tao.Globals;
import com.taobao.zcache.global.ZCacheGlobal;
import java.util.concurrent.atomic.AtomicBoolean;
import r0.f;
import y.a;
import y.p;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ZCacheInitTask {
    private static ZCacheInitTask Instance;
    private AtomicBoolean inited = new AtomicBoolean(false);

    public static ZCacheInitTask getInstance() {
        if (Instance == null) {
            synchronized (ZCacheInitTask.class) {
                try {
                    if (Instance == null) {
                        Instance = new ZCacheInitTask();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Instance;
    }

    public void init() {
        if (this.inited.get() || TextUtils.isEmpty(a.a().b) || !this.inited.compareAndSet(false, true)) {
            return;
        }
        n.f();
        try {
            if (a.n == null) {
                a.n = Globals.getApplication();
            }
            ZCacheGlobal.instance().setContext(a.n);
            if (!c1.a.b(a.n)) {
                ZCacheSDK.initSub();
                return;
            }
            ZCacheParams zCacheParams = new ZCacheParams();
            if (TextUtils.isEmpty(a.a().b)) {
                throw new AndroidRuntimeException("appKey cannot empty");
            }
            zCacheParams.appKey = a.a().b;
            if (TextUtils.isEmpty(a.a().d)) {
                throw new AndroidRuntimeException("appVersion cannot empty");
            }
            zCacheParams.appVersion = a.a().d;
            zCacheParams.context = a.n;
            int key = a.l.getKey();
            zCacheParams.env = key;
            ZCache.setEnv(ZCacheParams.getEnvironment(key));
            if (!TextUtils.isEmpty(p.a().a)) {
                ZCache.setLocale(p.a().a);
            }
            ZCache.setup(zCacheParams.context, zCacheParams.appKey, zCacheParams.appVersion);
            d.c().b(f.getInstance(), 1);
        } catch (Throwable th) {
            this.inited.set(false);
            th.printStackTrace();
        }
    }
}
