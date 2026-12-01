package com.taobao.message.kit.network;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseLazySingleInstance;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ConnectionAdapterManager extends BaseLazySingleInstance<ConnectionAdapterManager> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<Integer, IBaseConnectionAdapter> mConnectionAdapterMap = new ConcurrentHashMap();

    public static class SingletonHolder {
        private static ConnectionAdapterManager instance = new ConnectionAdapterManager();

        private SingletonHolder() {
        }
    }

    public static ConnectionAdapterManager instance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "578923201") ? (ConnectionAdapterManager) iSurgeon.surgeon$dispatch("578923201", new Object[0]) : SingletonHolder.instance.getLazy();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.message.kit.core.BaseLazySingleInstance
    public ConnectionAdapterManager costlyIdempotentOperation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "264954336") ? (ConnectionAdapterManager) iSurgeon.surgeon$dispatch("264954336", new Object[]{this}) : this;
    }

    public IBaseConnectionAdapter getConnection(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1362905688") ? (IBaseConnectionAdapter) iSurgeon.surgeon$dispatch("-1362905688", new Object[]{this, Integer.valueOf(i12)}) : this.mConnectionAdapterMap.get(Integer.valueOf(i12));
    }

    public void registerConnection(int i12, IBaseConnectionAdapter iBaseConnectionAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568646471")) {
            iSurgeon.surgeon$dispatch("1568646471", new Object[]{this, Integer.valueOf(i12), iBaseConnectionAdapter});
        } else {
            this.mConnectionAdapterMap.put(Integer.valueOf(i12), iBaseConnectionAdapter);
        }
    }
}
