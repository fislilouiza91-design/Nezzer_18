package com.taobao.message.platform.task.compute.remind.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.cache.MemoryCache;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DataCacheComputeHandler implements TaskHandler<Object, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final MemoryCache<Code, List<Object>> dataMemoryCache;

    public DataCacheComputeHandler(MemoryCache<Code, List<Object>> memoryCache) {
        this.dataMemoryCache = memoryCache;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(final Task<Object> task, TaskObserver<Object> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "564326518")) {
            iSurgeon.surgeon$dispatch("564326518", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        synchronized (this.dataMemoryCache) {
            list = (List) this.dataMemoryCache.get(task.getTarget());
        }
        if (list == null) {
            executeContext.next(new SafeTaskObserver<Object>(taskObserver) { // from class: com.taobao.message.platform.task.compute.remind.cache.DataCacheComputeHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                private List<Object> dataList = new ArrayList();

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-945358660")) {
                        iSurgeon2.surgeon$dispatch("-945358660", new Object[]{this});
                        return;
                    }
                    synchronized (DataCacheComputeHandler.this.dataMemoryCache) {
                        DataCacheComputeHandler.this.dataMemoryCache.put(task.getTarget(), this.dataList);
                    }
                    super.onCompleted();
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(Object obj, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1710843473")) {
                        iSurgeon2.surgeon$dispatch("-1710843473", new Object[]{this, obj, dataInfo});
                    } else {
                        this.dataList.add(obj);
                        super.onData(obj, dataInfo);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "115899279")) {
                        iSurgeon2.surgeon$dispatch("115899279", new Object[]{this, str, str2, obj});
                    } else {
                        super.onError(str, str2, obj);
                    }
                }
            });
        } else if (taskObserver != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                taskObserver.onData(it.next(), new DataInfo());
            }
            taskObserver.onCompleted();
        }
    }
}
