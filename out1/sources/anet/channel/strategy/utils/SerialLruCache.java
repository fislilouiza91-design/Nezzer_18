package anet.channel.strategy.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SerialLruCache<K, V> extends LinkedHashMap<K, V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int DEFAULT_CACHE_SIZE = 256;
    private static final long serialVersionUID = -4331642331292721006L;
    private int cacheSize;

    public SerialLruCache(LinkedHashMap<K, V> linkedHashMap, int i10) {
        super(linkedHashMap);
        this.cacheSize = i10;
    }

    public boolean entryRemoved(Map.Entry<K, V> entry) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588792185")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1588792185", new Object[]{this, entry})).booleanValue();
        }
        return true;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1640059128")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1640059128", new Object[]{this, entry})).booleanValue();
        }
        if (size() > this.cacheSize) {
            return entryRemoved(entry);
        }
        return false;
    }

    @Deprecated
    public SerialLruCache(LinkedHashMap<K, V> linkedHashMap) {
        this(linkedHashMap, 256);
    }

    public SerialLruCache(int i10) {
        super(i10 + 1, 1.0f, true);
        this.cacheSize = i10;
    }
}
