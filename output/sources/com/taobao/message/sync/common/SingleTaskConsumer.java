package com.taobao.message.sync.common;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class SingleTaskConsumer<E> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int RETRY_TIME = 3;
    private FinishTaskCallback<E> finishTaskCallback;
    private TaskProvider<E> taskProvider;
    private boolean isShutDown = false;
    private List<TaskFilter<E>> taskFilters = new ArrayList();
    private ExecutorService singlePool = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());

    public SingleTaskConsumer(TaskProvider<E> taskProvider) {
        this.taskProvider = taskProvider;
    }

    private boolean filterData(E e12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228374123")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-228374123", new Object[]{this, e12})).booleanValue();
        }
        List<TaskFilter<E>> list = this.taskFilters;
        if (list != null && !list.isEmpty()) {
            Iterator<TaskFilter<E>> it = this.taskFilters.iterator();
            while (it.hasNext()) {
                if (it.next().filter(e12)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void innerConsume(E e12) {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1530534387")) {
            iSurgeon.surgeon$dispatch("-1530534387", new Object[]{this, e12});
            return;
        }
        if (filterData(e12)) {
            return;
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 >= 3) {
                break;
            }
            TaskContext taskContext = new TaskContext();
            consume(e12, taskContext);
            taskContext.onStart();
            if (taskContext.isComplete()) {
                z12 = true;
                break;
            } else if (!taskContext.isError() && !Env.isDebug()) {
                break;
            } else {
                i12 = i13;
            }
        }
        finishConsume(e12, z12);
    }

    public void addTaskFilter(TaskFilter<E> taskFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980728796")) {
            iSurgeon.surgeon$dispatch("-1980728796", new Object[]{this, taskFilter});
        } else if (taskFilter != null) {
            this.taskFilters.add(taskFilter);
        }
    }

    public abstract void consume(E e12, TaskContext taskContext);

    public void finishConsume(E e12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773189774")) {
            iSurgeon.surgeon$dispatch("1773189774", new Object[]{this, e12, Boolean.valueOf(z12)});
            return;
        }
        FinishTaskCallback<E> finishTaskCallback = this.finishTaskCallback;
        if (finishTaskCallback != null) {
            finishTaskCallback.finishTask(e12, z12);
        }
    }

    public void setFinishTaskCallback(FinishTaskCallback<E> finishTaskCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440196891")) {
            iSurgeon.surgeon$dispatch("-440196891", new Object[]{this, finishTaskCallback});
        } else {
            this.finishTaskCallback = finishTaskCallback;
        }
    }

    public void shutDown() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219796543")) {
            iSurgeon.surgeon$dispatch("-1219796543", new Object[]{this});
            return;
        }
        this.isShutDown = true;
        this.taskFilters.clear();
        this.singlePool.shutdown();
    }

    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543887215")) {
            iSurgeon.surgeon$dispatch("-1543887215", new Object[]{this});
        } else {
            this.singlePool.execute(new Runnable() { // from class: com.taobao.message.sync.common.SingleTaskConsumer.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // java.lang.Runnable
                public void run() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "317895573")) {
                        iSurgeon2.surgeon$dispatch("317895573", new Object[]{this});
                        return;
                    }
                    while (!SingleTaskConsumer.this.isShutDown) {
                        Object objProvide = SingleTaskConsumer.this.taskProvider.provide();
                        if (objProvide != null) {
                            SingleTaskConsumer.this.innerConsume(objProvide);
                        }
                    }
                }
            });
        }
    }
}
