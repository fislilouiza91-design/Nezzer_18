package com.taobao.tao.log.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.virtual_thread.face.ThreadNameFactory;
import com.taobao.android.virtual_thread.face.VExecutors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TLogThreadPool {
    private static final String TAG = "TLog.TLogThreadPool";
    private final ScheduledThreadPoolExecutor innerExecutor;
    private final ThreadPoolExecutor logExecutor;
    private final ThreadPoolExecutor mainLogExecutor;

    public static class SingletonHolder {
        private static final TLogThreadPool INSTANCE = new TLogThreadPool();

        private SingletonHolder() {
        }
    }

    private ScheduledThreadPoolExecutor createSingleScheduledThreadPool(boolean z12, final String str) {
        return z12 ? (ScheduledThreadPoolExecutor) VExecutors.newScheduledThreadPool(1, new ThreadNameFactory() { // from class: com.taobao.tao.log.utils.TLogThreadPool.1
            @NonNull
            public String newThreadName() {
                return str;
            }
        }) : new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.taobao.tao.log.utils.TLogThreadPool.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, str);
            }
        });
    }

    private ThreadPoolExecutor createSingleThreadPool(boolean z12, long j12, final String str, ThreadPoolExecutor.AbortPolicy abortPolicy) {
        return z12 ? (ThreadPoolExecutor) VExecutors.getThreadPoolFactory().createExecutorService(1, 1, j12, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadNameFactory() { // from class: com.taobao.tao.log.utils.TLogThreadPool.3
            @NonNull
            public String newThreadName() {
                return str;
            }
        }, abortPolicy) : new ThreadPoolExecutor(1, 1, j12, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.taobao.tao.log.utils.TLogThreadPool.4
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "tlog-main-thread");
            }
        });
    }

    public static TLogThreadPool getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private boolean supportVThread() {
        try {
            Class.forName("com.taobao.android.virtual_thread.face.VExecutors");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void execute(Runnable runnable) {
        this.innerExecutor.execute(runnable);
    }

    public void logExecute(Runnable runnable) {
        this.logExecutor.execute(runnable);
    }

    public void mainLogExecute(@NonNull Runnable runnable) {
        this.mainLogExecutor.execute(runnable);
    }

    public void schedule(@Nullable Runnable runnable, long j12, TimeUnit timeUnit) {
        this.innerExecutor.schedule(runnable, j12, timeUnit);
    }

    private TLogThreadPool() {
        boolean zSupportVThread = supportVThread();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorCreateSingleScheduledThreadPool = createSingleScheduledThreadPool(zSupportVThread, "tlog-inner-thread");
        this.innerExecutor = scheduledThreadPoolExecutorCreateSingleScheduledThreadPool;
        ThreadPoolExecutor.AbortPolicy abortPolicy = new ThreadPoolExecutor.AbortPolicy();
        ThreadPoolExecutor threadPoolExecutorCreateSingleThreadPool = createSingleThreadPool(zSupportVThread, 3L, "tlog-write-thread", abortPolicy);
        this.logExecutor = threadPoolExecutorCreateSingleThreadPool;
        ThreadPoolExecutor threadPoolExecutorCreateSingleThreadPool2 = createSingleThreadPool(zSupportVThread, 5L, "tlog-main-thread", abortPolicy);
        this.mainLogExecutor = threadPoolExecutorCreateSingleThreadPool2;
        scheduledThreadPoolExecutorCreateSingleScheduledThreadPool.setKeepAliveTime(1L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutorCreateSingleScheduledThreadPool.allowCoreThreadTimeOut(true);
        threadPoolExecutorCreateSingleThreadPool.allowCoreThreadTimeOut(true);
        threadPoolExecutorCreateSingleThreadPool2.allowCoreThreadTimeOut(true);
    }
}
