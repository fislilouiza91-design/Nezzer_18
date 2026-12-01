package com.taobao.message.platform.task.compute.remind.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.cache.MemoryCache;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.util.Pair;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CacheInvalidHandler extends ActionHandler<Object, Object, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MemoryCache<Code, List<Object>> dataMemoryCache;

    public CacheInvalidHandler(MemoryCache<Code, List<Object>> memoryCache) {
        this.dataMemoryCache = memoryCache;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<Object, DataInfo> action(Task<Object> task, ExecuteStore executeStore, Object obj, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "514211746")) {
            return (Pair) iSurgeon.surgeon$dispatch("514211746", new Object[]{this, task, executeStore, obj, dataInfo, callContext});
        }
        this.dataMemoryCache.invalid();
        return new Pair<>(obj, dataInfo);
    }
}
