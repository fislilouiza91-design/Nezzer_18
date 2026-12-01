package com.taobao.message.kit.core;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class BaseLazySingleInstance<V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    AtomicReference<V> fCachedValue = new AtomicReference<>();

    public abstract V costlyIdempotentOperation();

    public V getLazy() {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486514313")) {
            return (V) iSurgeon.surgeon$dispatch("-1486514313", new Object[]{this});
        }
        V v12 = this.fCachedValue.get();
        if (v12 != null) {
            return v12;
        }
        synchronized (BaseLazySingleInstance.class) {
            try {
                V vCostlyIdempotentOperation = this.fCachedValue.get();
                if (vCostlyIdempotentOperation == null) {
                    vCostlyIdempotentOperation = costlyIdempotentOperation();
                    AtomicReference<V> atomicReference = this.fCachedValue;
                    do {
                        if (atomicReference.compareAndSet(null, vCostlyIdempotentOperation)) {
                            z12 = true;
                            break;
                        }
                    } while (atomicReference.get() == null);
                    if (!z12) {
                        return this.fCachedValue.get();
                    }
                }
                return vCostlyIdempotentOperation;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
