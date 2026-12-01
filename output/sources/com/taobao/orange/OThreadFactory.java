package com.taobao.orange;

import androidx.appcompat.view.menu.c;
import com.taobao.message.msgboxtree.engine.FullExecuteInfo;
import com.taobao.orange.util.OLog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OThreadFactory {
    private static final int POOL_WAIT_TIMES = 60;
    public static final int PRIORITY = 2;
    private static final String TAG = "OThreadPool";
    private static AtomicInteger threadAtomic = new AtomicInteger();
    private static ScheduledThreadPoolExecutor corePoolExecutor = new TBThreadPoolExecutor(2, new InnerThreadFactory());
    private static ScheduledThreadPoolExecutor diskPoolExecutor = new TBThreadPoolExecutor(1, new DiskThreadFactory());

    public static class DiskThreadFactory extends InnerThreadFactory {
        @Override // com.taobao.orange.OThreadFactory.InnerThreadFactory, java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "Orange_Disk");
            thread.setPriority(5);
            return thread;
        }
    }

    public static class InnerThreadFactory implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, c.a(OThreadFactory.threadAtomic.getAndIncrement(), "Orange:"));
            thread.setPriority(5);
            return thread;
        }
    }

    public static class TBThreadPoolExecutor extends ScheduledThreadPoolExecutor {
        public TBThreadPoolExecutor(int i12, ThreadFactory threadFactory) {
            super(i12, threadFactory);
            setKeepAliveTime(60L, TimeUnit.SECONDS);
            allowCoreThreadTimeOut(true);
        }
    }

    public static void execute(Runnable runnable) {
        execute(runnable, 0L);
    }

    public static void executeDisk(Runnable runnable) {
        executeDisk(runnable, 0L);
    }

    private static ScheduledThreadPoolExecutor getCoreExecutor() {
        return corePoolExecutor;
    }

    private static ScheduledThreadPoolExecutor getDiskPoolExecutor() {
        return diskPoolExecutor;
    }

    public static void execute(Runnable runnable, long j12) {
        try {
            getCoreExecutor().schedule(runnable, j12, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            OLog.e(TAG, FullExecuteInfo.OperationRecorder.OP_EXECUTE, th2, new Object[0]);
        }
    }

    public static void executeDisk(Runnable runnable, long j12) {
        try {
            getDiskPoolExecutor().schedule(runnable, j12, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            OLog.e(TAG, "execute_config_disk", th2, new Object[0]);
        }
    }
}
