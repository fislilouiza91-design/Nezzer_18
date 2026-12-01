package com.taobao.message.msgboxtree.engine.operator;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SynchronizedHandler implements TaskHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final ReentrantLock mLock = new ReentrantLock();

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87145331")) {
            iSurgeon.surgeon$dispatch("-87145331", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        try {
            this.mLock.tryLock(3000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        executeContext.next(new SafeTaskObserver(taskObserver) { // from class: com.taobao.message.msgboxtree.engine.operator.SynchronizedHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
            public void onCompleted() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1512307667")) {
                    iSurgeon2.surgeon$dispatch("1512307667", new Object[]{this});
                    return;
                }
                try {
                    SynchronizedHandler.this.mLock.unlock();
                } catch (IllegalMonitorStateException e2) {
                    e2.printStackTrace();
                }
                super.onCompleted();
            }

            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
            public void onData(Object obj, DataInfo dataInfo) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-45457978")) {
                    iSurgeon2.surgeon$dispatch("-45457978", new Object[]{this, obj, dataInfo});
                } else {
                    super.onData(obj, dataInfo);
                }
            }

            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
            public void onError(String str, String str2, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1392405222")) {
                    iSurgeon2.surgeon$dispatch("1392405222", new Object[]{this, str, str2, obj});
                    return;
                }
                try {
                    SynchronizedHandler.this.mLock.unlock();
                } catch (IllegalMonitorStateException e2) {
                    e2.printStackTrace();
                }
                super.onError(str, str2, obj);
            }
        });
    }
}
