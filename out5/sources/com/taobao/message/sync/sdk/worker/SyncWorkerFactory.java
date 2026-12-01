package com.taobao.message.sync.sdk.worker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.util.KeyGenerator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncWorkerFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static Map<String, SyncWorker> syncWorkerMap = new HashMap();

    public static SyncWorker getSyncWorker(int i, int i2, String str) {
        SyncWorker syncWorker;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2040758532")) {
            return (SyncWorker) iSurgeon.surgeon$dispatch("2040758532", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str});
        }
        String strGenerate = KeyGenerator.generate(Integer.valueOf(i), Integer.valueOf(i2), str);
        SyncWorker syncWorker2 = syncWorkerMap.get(strGenerate);
        if (syncWorker2 != null) {
            return syncWorker2;
        }
        synchronized (SyncWorkerFactory.class) {
            try {
                syncWorker = syncWorkerMap.get(strGenerate);
                if (syncWorker == null) {
                    syncWorker = new SyncWorker(i, i2, str);
                    syncWorkerMap.put(strGenerate, syncWorker);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return syncWorker;
    }
}
