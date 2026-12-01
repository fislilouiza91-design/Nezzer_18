package com.taobao.message.msgboxtree.engine.helper;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CountDownProcessObserver<T> extends ProcessObserver<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private volatile int count;
    private String errCode;
    private String errMsg;
    private Object errObj;
    private boolean hasError;

    public CountDownProcessObserver(Task task, TaskObserver taskObserver, ExecuteContext executeContext, CallContext callContext) {
        super(task, taskObserver, executeContext, callContext);
        this.count = 0;
        this.hasError = false;
    }

    private synchronized void decrement() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2048162055")) {
            iSurgeon.surgeon$dispatch("2048162055", new Object[]{this});
            return;
        }
        this.count--;
        if (this.count < 0 && getObserver() != null) {
            if (this.hasError) {
                super.onError(this.errCode, this.errMsg, this.errObj);
            } else {
                super.onCompleted();
            }
        }
    }

    public synchronized void increment() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594084693")) {
            iSurgeon.surgeon$dispatch("-594084693", new Object[]{this});
        } else {
            this.count++;
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
    public synchronized void onCompleted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112800398")) {
            iSurgeon.surgeon$dispatch("112800398", new Object[]{this});
        } else {
            decrement();
        }
    }

    @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
    public synchronized void onError(String str, String str2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13050655")) {
            iSurgeon.surgeon$dispatch("-13050655", new Object[]{this, str, str2, obj});
            return;
        }
        this.hasError = true;
        this.errCode = str;
        this.errMsg = str2;
        this.errObj = obj;
        decrement();
    }
}
