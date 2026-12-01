package com.taobao.message.kit.monitor;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.collection.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.cache.ForeverMemoryCache;
import com.taobao.message.kit.monitor.trace.interf.IMSpan;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IMMonitorCacheManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static volatile IMMonitorCacheManager sInstance;
    private final ForeverMemoryCache<String, IMMonitorInfo> mMemoryCache = new ForeverMemoryCache<>();
    private final f<String, IMSpan> mSpanLruCache = new f<>(8);

    private IMMonitorCacheManager() {
    }

    public static IMMonitorCacheManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000767913")) {
            return (IMMonitorCacheManager) iSurgeon.surgeon$dispatch("-1000767913", new Object[0]);
        }
        if (sInstance == null) {
            synchronized (IMMonitorCacheManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new IMMonitorCacheManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    public IMMonitorInfo getMonitor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309609339")) {
            return (IMMonitorInfo) iSurgeon.surgeon$dispatch("309609339", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.mMemoryCache.get(str);
    }

    @Nullable
    public IMSpan getSpan(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "992084826")) {
            return (IMSpan) iSurgeon.surgeon$dispatch("992084826", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.mSpanLruCache.get(str);
    }

    public void putMonitor(IMMonitorInfo iMMonitorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888218094")) {
            iSurgeon.surgeon$dispatch("-1888218094", new Object[]{this, iMMonitorInfo});
        } else {
            if (iMMonitorInfo == null) {
                return;
            }
            this.mMemoryCache.put(iMMonitorInfo.getChainId(), iMMonitorInfo);
        }
    }

    public boolean putSpan(@Nullable String str, @Nullable IMSpan iMSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780511013")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1780511013", new Object[]{this, str, iMSpan})).booleanValue();
        }
        if (TextUtils.isEmpty(str) || iMSpan == null) {
            return false;
        }
        this.mSpanLruCache.put(str, iMSpan);
        return true;
    }

    public boolean remoteSpan(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272718553")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-272718553", new Object[]{this, str})).booleanValue();
        }
        return (TextUtils.isEmpty(str) || this.mSpanLruCache.remove(str) == null) ? false : true;
    }

    public void remove(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-48401457")) {
            iSurgeon.surgeon$dispatch("-48401457", new Object[]{this, str});
        } else {
            this.mMemoryCache.remove(str);
        }
    }
}
