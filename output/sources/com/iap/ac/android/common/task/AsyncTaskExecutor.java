package com.iap.ac.android.common.task;

import com.iap.ac.android.common.log.ACLog;
import com.iap.ac.android.common.task.pipeline.NamedRunnable;
import com.iap.ac.android.common.task.transaction.Transaction;
import com.iap.ac.android.common.task.transaction.TransactionExecutor;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AsyncTaskExecutor {
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    public static AsyncTaskExecutor INSTANCE = null;
    public static final String TAG = "AsyncTaskExecutor";
    private static final ThreadFactory THREADFACTORY;
    final ThreadPoolExecutor PARALLEL_EXECUTOR;
    final ScheduledThreadPoolExecutor SCHEDULED_EXECUTOR;
    final SerialExecutor SERIAL_EXECUTOR;
    final TransactionExecutor TRANSACTION_EXECUTOR;

    public static class Factory {
        public AsyncTaskExecutor createExecutorInstance() {
            return new AsyncTaskExecutor();
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        CORE_POOL_SIZE = iAvailableProcessors + 1;
        THREADFACTORY = new ThreadFactory() { // from class: com.iap.ac.android.common.task.AsyncTaskExecutor.1
            private final AtomicInteger mCount = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                String str = "AsyncTaskExecutor_thread_" + this.mCount.incrementAndGet();
                ACLog.w(AsyncTaskExecutor.TAG, "ThreadFactory.newThread(" + str + ")");
                Thread thread = new Thread(runnable, str);
                thread.setPriority(1);
                return thread;
            }
        };
        INSTANCE = new AsyncTaskExecutor();
    }

    public static AsyncTaskExecutor getInstance() {
        return INSTANCE;
    }

    public String addTransaction(Transaction transaction) {
        return this.TRANSACTION_EXECUTOR.addTransaction(transaction);
    }

    @Deprecated
    public void execute(Runnable runnable) {
        execute(runnable, "");
    }

    @Deprecated
    public void executeSerially(Runnable runnable) {
        executeSerially(runnable, "");
    }

    public final Executor getExecutor() {
        return this.PARALLEL_EXECUTOR;
    }

    public void removeTransaction(String str) {
        this.TRANSACTION_EXECUTOR.removeTransaction(str);
    }

    @Deprecated
    public ScheduledFuture<?> schedule(Runnable runnable, long j12, TimeUnit timeUnit) {
        return schedule(runnable, "", j12, timeUnit);
    }

    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j12, long j13, TimeUnit timeUnit) {
        ACLog.v(TAG, "AsyncTaskExecutor.scheduleAtFixedRate(Runnable)");
        return this.SCHEDULED_EXECUTOR.scheduleAtFixedRate(runnable, j12, j13, timeUnit);
    }

    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j12, long j13, TimeUnit timeUnit) {
        return this.SCHEDULED_EXECUTOR.scheduleWithFixedDelay(runnable, j12, j13, timeUnit);
    }

    public void shutdown() {
        this.TRANSACTION_EXECUTOR.shutdown();
        this.SERIAL_EXECUTOR.shutdown();
        this.PARALLEL_EXECUTOR.shutdown();
        this.SCHEDULED_EXECUTOR.shutdown();
    }

    private AsyncTaskExecutor() {
        this.TRANSACTION_EXECUTOR = new TransactionExecutor();
        ThreadFactory threadFactory = THREADFACTORY;
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) Executors.newCachedThreadPool(threadFactory);
        this.PARALLEL_EXECUTOR = threadPoolExecutor;
        this.SERIAL_EXECUTOR = new SerialExecutor(threadPoolExecutor);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) Executors.newScheduledThreadPool(CORE_POOL_SIZE, threadFactory);
        this.SCHEDULED_EXECUTOR = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        scheduledThreadPoolExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        threadPoolExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
    }

    public void execute(Runnable runnable, String str) {
        ACLog.v(TAG, "AsyncTaskExecutor.execute(Runnable, threadName=" + str + ")");
        this.PARALLEL_EXECUTOR.execute(NamedRunnable.TASK_POOL.obtain(runnable, str));
    }

    public void executeSerially(Runnable runnable, String str) {
        ACLog.v(TAG, "AsyncTaskExecutor.executeSerially(Runnable, threadName=" + str + ")");
        this.SERIAL_EXECUTOR.execute(NamedRunnable.TASK_POOL.obtain(runnable, str));
    }

    public ScheduledFuture<?> schedule(Runnable runnable, String str, long j12, TimeUnit timeUnit) {
        ACLog.v(TAG, "AsyncTaskExecutor.schedule(Runnable, threadName=" + str + ")");
        return this.SCHEDULED_EXECUTOR.schedule(NamedRunnable.TASK_POOL.obtain(runnable, str), j12, timeUnit);
    }
}
