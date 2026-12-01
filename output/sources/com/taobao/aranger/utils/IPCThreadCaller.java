package com.taobao.aranger.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IPCThreadCaller {
    private static final int CORE_POOL_SIZE = 3;
    private static volatile IPCThreadCaller sInstance;
    private final ThreadPoolExecutor mThreadPoolExecutor;
    private final Handler mUiHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService mSingleExecutorService = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());

    public static class IPCThreadFactory implements ThreadFactory {
        private final AtomicInteger mCount;

        private IPCThreadFactory() {
            this.mCount = new AtomicInteger();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(runnable, a8.a.c(this.mCount, new StringBuilder("ARanger  Thread:")));
        }
    }

    private IPCThreadCaller() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 4, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new IPCThreadFactory());
        this.mThreadPoolExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    private static IPCThreadCaller getImpl() {
        if (sInstance == null) {
            synchronized (IPCThreadCaller.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new IPCThreadCaller();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    public static void post(boolean z12, boolean z13, Runnable runnable) {
        if (z12) {
            getImpl().mUiHandler.post(runnable);
        } else if (z13) {
            getImpl().mSingleExecutorService.execute(runnable);
        } else {
            getImpl().mThreadPoolExecutor.execute(runnable);
        }
    }
}
