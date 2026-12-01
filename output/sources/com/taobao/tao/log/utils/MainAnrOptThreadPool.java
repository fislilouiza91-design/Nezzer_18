package com.taobao.tao.log.utils;

import androidx.annotation.NonNull;
import com.taobao.android.virtual_thread.face.ThreadNameFactory;
import com.taobao.android.virtual_thread.face.VExecutors;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.log.statistics.TLogEventHelper;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum MainAnrOptThreadPool {
    INSTANCE;

    private static final int QUEUE_SIZE = 8192;
    private static final String TAG = "TLog.MainAnrOpt";
    private final ThreadPoolExecutor anrOptMainLogExecutor;

    public static class MainAnrOptHandler extends ThreadPoolExecutor.CallerRunsPolicy {
        private static final long MOD = 100;
        private long rejectedCount = 0;

        @Override // java.util.concurrent.ThreadPoolExecutor.CallerRunsPolicy, java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            super.rejectedExecution(runnable, threadPoolExecutor);
            if (this.rejectedCount >= Long.MAX_VALUE) {
                this.rejectedCount = 0L;
            }
            long j12 = this.rejectedCount;
            if (j12 % MOD == 1) {
                this.rejectedCount = j12 + 1;
                TLogEventHelper.errorEvent(TLogEventConst.DP2_TLOG_ERROR_EVENT, TLogEventConst.TLOG_ERROR_THREADPOOL_REJECTED, "totalTask=" + threadPoolExecutor.getTaskCount() + ", completedTask=" + threadPoolExecutor.getCompletedTaskCount() + ", queueSize=" + threadPoolExecutor.getQueue().size());
            }
        }
    }

    MainAnrOptThreadPool() {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) VExecutors.getThreadPoolFactory().createExecutorService(1, 1, 10L, TimeUnit.SECONDS, new ArrayBlockingQueue(8192), new ThreadNameFactory() { // from class: com.taobao.tao.log.utils.MainAnrOptThreadPool.1
            @NonNull
            public String newThreadName() {
                return "tlog-main-thread-anr-opt";
            }
        }, new MainAnrOptHandler());
        this.anrOptMainLogExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static void execute(@NonNull Runnable runnable) {
        INSTANCE.anrOptMainLogExecutor.execute(runnable);
    }
}
