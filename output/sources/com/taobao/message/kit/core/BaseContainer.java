package com.taobao.message.kit.core;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BaseContainer extends BaseLazySingleInstance<BaseContainer> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "BaseContainer";
    private byte[] lock = new byte[0];
    private Map<Class, Map<String, Object>> mMap;

    public <T> T get(Class<T> cls, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765885838")) {
            return (T) iSurgeon.surgeon$dispatch("1765885838", new Object[]{this, cls, str});
        }
        Map<String, Object> map = this.mMap.get(cls);
        if (map == null) {
            return null;
        }
        try {
            return (T) map.get(str);
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public Map<String, Object> getAll(Class<?> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1073316780") ? (Map) iSurgeon.surgeon$dispatch("1073316780", new Object[]{this, cls}) : this.mMap.get(cls);
    }

    public byte[] getLock() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-862565563") ? (byte[]) iSurgeon.surgeon$dispatch("-862565563", new Object[]{this}) : this.lock;
    }

    public <T> void register(Class<? super T> cls, String str, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1756341099")) {
            iSurgeon.surgeon$dispatch("-1756341099", new Object[]{this, cls, str, t7});
            return;
        }
        Map<String, Object> concurrentHashMap = this.mMap.get(cls);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>(2);
            this.mMap.put(cls, concurrentHashMap);
        }
        concurrentHashMap.put(str, t7);
    }

    public void unregister(Class cls, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675726638")) {
            iSurgeon.surgeon$dispatch("-675726638", new Object[]{this, cls, str});
            return;
        }
        Map<String, Object> map = this.mMap.get(cls);
        if (map != null) {
            map.remove(str);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.message.kit.core.BaseLazySingleInstance
    public BaseContainer costlyIdempotentOperation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806843810")) {
            return (BaseContainer) iSurgeon.surgeon$dispatch("1806843810", new Object[]{this});
        }
        this.mMap = new ConcurrentHashMap(8);
        return this;
    }
}
