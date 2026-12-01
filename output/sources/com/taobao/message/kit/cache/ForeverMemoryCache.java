package com.taobao.message.kit.cache;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ForeverMemoryCache<KEY, VALUE> implements MemoryCache<KEY, VALUE> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<KEY, VALUE> cacheMap = new ConcurrentHashMap();

    @Override // com.taobao.message.kit.cache.MemoryCache
    public VALUE get(KEY key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673357038")) {
            return (VALUE) iSurgeon.surgeon$dispatch("1673357038", new Object[]{this, key});
        }
        if (key == null) {
            return null;
        }
        return this.cacheMap.get(key);
    }

    @Override // com.taobao.message.kit.cache.MemoryCache
    public void invalid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "825617447")) {
            iSurgeon.surgeon$dispatch("825617447", new Object[]{this});
        } else {
            this.cacheMap.clear();
        }
    }

    @Override // com.taobao.message.kit.cache.MemoryCache
    public void put(KEY key, VALUE value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-581360185")) {
            iSurgeon.surgeon$dispatch("-581360185", new Object[]{this, key, value});
        } else {
            if (key == null || value == null) {
                return;
            }
            this.cacheMap.put(key, value);
        }
    }

    public void remove(String str) {
        Map<KEY, VALUE> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542877934")) {
            iSurgeon.surgeon$dispatch("-1542877934", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str) || (map = this.cacheMap) == null) {
                return;
            }
            map.remove(str);
        }
    }

    @Override // com.taobao.message.kit.cache.MemoryCache
    public int size() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-175048098") ? ((Integer) iSurgeon.surgeon$dispatch("-175048098", new Object[]{this})).intValue() : this.cacheMap.size();
    }

    @Override // com.taobao.message.kit.cache.MemoryCache
    public Collection<VALUE> valueSet() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1198159852") ? (Collection) iSurgeon.surgeon$dispatch("1198159852", new Object[]{this}) : this.cacheMap.values();
    }
}
