package com.taobao.message.sync.sdk.worker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.sdk.worker.task.IMergeTask;
import com.taobao.message.sync.sdk.worker.task.IMergeTaskV2;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MergeTaskLinkedBlockingQueue<E extends IMergeTask> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MergeTaskLinkedBlockingQueue";
    LinkedBlockingQueue<E> mQueue = new LinkedBlockingQueue<>(1000);
    private volatile E waitTask;

    public void addTask(E e12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652653539")) {
            iSurgeon.surgeon$dispatch("-652653539", new Object[]{this, e12});
            return;
        }
        if (e12 == null) {
            return;
        }
        if (this.waitTask != null && (e12 instanceof IMergeTaskV2) && (this.waitTask instanceof IMergeTaskV2) && e12.getClass().equals(this.waitTask.getClass()) && ((IMergeTaskV2) e12).isTaskSupportMerge() && ((IMergeTaskV2) this.waitTask).isTaskSupportMerge()) {
            this.waitTask.mergeTask(e12);
            return;
        }
        this.waitTask = e12;
        try {
            this.mQueue.put(e12);
        } catch (InterruptedException e13) {
            MessageLog.e(TAG, e13, new Object[0]);
        }
    }

    public boolean offerUnmerged(E e12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789510010")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1789510010", new Object[]{this, e12})).booleanValue();
        }
        return e12 != null && this.mQueue.offer(e12);
    }

    public E popTask() {
        E eTake;
        InterruptedException e12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-925090703")) {
            return (E) iSurgeon.surgeon$dispatch("-925090703", new Object[]{this});
        }
        try {
            eTake = this.mQueue.take();
            try {
                this.waitTask = null;
                return eTake;
            } catch (InterruptedException e13) {
                e12 = e13;
                MessageLog.e(TAG, e12, new Object[0]);
                return eTake;
            }
        } catch (InterruptedException e14) {
            eTake = null;
            e12 = e14;
        }
    }
}
