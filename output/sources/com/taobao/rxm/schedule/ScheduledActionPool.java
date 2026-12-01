package com.taobao.rxm.schedule;

import com.taobao.rxm.common.RxModel4Phenix;
import com.taobao.tcommon.core.Pool;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ScheduledActionPool implements Pool<ScheduledAction> {
    private static final int DEFAULT_MAX_SIZE = 50;
    private final int mMaxSize;
    private final Queue<ScheduledAction> mRecycledQueue;

    public ScheduledActionPool() {
        this(50);
    }

    public ScheduledActionPool(int i12) {
        this.mMaxSize = i12;
        this.mRecycledQueue = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.tcommon.core.Pool
    public ScheduledAction offer() {
        if (RxModel4Phenix.isUseRecycle()) {
            return this.mRecycledQueue.poll();
        }
        return null;
    }

    @Override // com.taobao.tcommon.core.Pool
    public boolean recycle(ScheduledAction scheduledAction) {
        if (scheduledAction != null) {
            scheduledAction.reset();
        }
        return RxModel4Phenix.isUseRecycle() && this.mRecycledQueue.size() < this.mMaxSize && this.mRecycledQueue.offer(scheduledAction);
    }
}
