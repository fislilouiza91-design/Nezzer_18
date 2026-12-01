package com.alibaba.aliexpress.android.search.activate.net;

import android.support.v4.media.session.PlaybackStateCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f6813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public IAVFSCache f6814b;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745644858")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("745644858", new Object[]{this})).booleanValue();
        }
        if (this.f6814b == null) {
            AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule("aesearch_activate_data_cache", false);
            i.e(aVFSCacheCacheForModule, "getInstance()\n          …CACHE_MODULE_NAME, false)");
            AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
            aVFSCacheConfig.limitSize = Long.valueOf(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
            this.f6814b = aVFSCacheCacheForModule.getFileCache();
        }
        return this.f6814b != null;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1448886422")) {
            return (String) iSurgeon.surgeon$dispatch("-1448886422", new Object[]{this});
        }
        try {
            if (!a()) {
                return null;
            }
            IAVFSCache iAVFSCache = this.f6814b;
            i.c(iAVFSCache);
            Object objObjectForKey = iAVFSCache.objectForKey("aesearch_activate_data_cache_key" + this.f6813a);
            String str = objObjectForKey instanceof String ? (String) objObjectForKey : null;
            if (str == null) {
                return null;
            }
            return str;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485676602")) {
            iSurgeon.surgeon$dispatch("485676602", new Object[]{this, str});
        } else {
            this.f6813a = str;
        }
    }

    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374217030")) {
            iSurgeon.surgeon$dispatch("-374217030", new Object[]{this, str});
            return;
        }
        try {
            if (a()) {
                IAVFSCache iAVFSCache = this.f6814b;
                i.c(iAVFSCache);
                iAVFSCache.setObjectForKey("aesearch_activate_data_cache_key" + this.f6813a, str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
