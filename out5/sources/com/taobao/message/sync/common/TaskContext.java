package com.taobao.message.sync.common;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.lock.AsyncToSyncLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TaskContext {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int TASK_INVALID = -1;
    public static final int TASK_STATUS_COMPLETE = 1;
    public static final int TASK_STATUS_ERROR = 2;
    private volatile int taskStatus = -1;
    private AsyncToSyncLock asyncToSyncLock = new AsyncToSyncLock();

    public boolean isComplete() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475888037")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1475888037", new Object[]{this})).booleanValue();
        }
        return this.taskStatus == 1;
    }

    public boolean isError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069931892")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1069931892", new Object[]{this})).booleanValue();
        }
        return this.taskStatus == 2;
    }

    public void onComplete() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929943604")) {
            iSurgeon.surgeon$dispatch("-929943604", new Object[]{this});
        } else {
            this.taskStatus = 1;
            this.asyncToSyncLock.tryNotify();
        }
    }

    public void onError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801675203")) {
            iSurgeon.surgeon$dispatch("-1801675203", new Object[]{this});
        } else {
            this.taskStatus = 2;
            this.asyncToSyncLock.tryNotify();
        }
    }

    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1880992349")) {
            iSurgeon.surgeon$dispatch("-1880992349", new Object[]{this});
        } else {
            this.asyncToSyncLock.tryWait();
        }
    }
}
