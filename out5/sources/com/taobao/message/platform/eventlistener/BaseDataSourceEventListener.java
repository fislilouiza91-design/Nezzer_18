package com.taobao.message.platform.eventlistener;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.platform.eventlistener.BaseSyncHandlerTask;
import com.taobao.message.sync.common.SingleTaskConsumer;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.common.TaskProvider;
import com.taobao.message.sync.sdk.worker.MergeTaskLinkedBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseDataSourceEventListener<T extends BaseSyncHandlerTask> implements EventListener, TaskProvider<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private MergeTaskLinkedBlockingQueue<T> queue = new MergeTaskLinkedBlockingQueue<>();
    private SingleTaskConsumer<T> taskConsumer;

    public class DataSourceTaskConsume extends SingleTaskConsumer<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public DataSourceTaskConsume(TaskProvider<T> taskProvider) {
            super(taskProvider);
        }

        @Override // com.taobao.message.sync.common.SingleTaskConsumer
        public void consume(T t, TaskContext taskContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-559208383")) {
                iSurgeon.surgeon$dispatch("-559208383", new Object[]{this, t, taskContext});
                return;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            t.execute(taskContext);
        }
    }

    public BaseDataSourceEventListener() {
        DataSourceTaskConsume dataSourceTaskConsume = new DataSourceTaskConsume(this);
        this.taskConsumer = dataSourceTaskConsume;
        dataSourceTaskConsume.start();
    }

    public abstract T createTask(Event<?> event);

    public abstract boolean filterEvent(Event<?> event);

    public void onEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835244688")) {
            iSurgeon.surgeon$dispatch("-1835244688", new Object[]{this, event});
        } else if (filterEvent(event)) {
            this.queue.addTask(createTask(event));
        }
    }

    @Override // com.taobao.message.sync.common.TaskProvider
    public T provide() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1730799244") ? (T) iSurgeon.surgeon$dispatch("1730799244", new Object[]{this}) : (T) this.queue.popTask();
    }
}
