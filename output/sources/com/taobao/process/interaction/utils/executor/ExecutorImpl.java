package com.taobao.process.interaction.utils.executor;

import android.os.Handler;
import android.os.Looper;
import androidx.core.app.a0;
import com.taobao.process.interaction.utils.log.PLogger;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExecutorImpl implements RVExecutorService {
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    private static final int KEEP_ALIVE_SECONDS = 30;
    private static final int MAXIMUM_POOL_SIZE;
    private static final String TAG = "ExecutorImpl";
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private Handler mWorkerHandler = null;
    private Executor mUiExecutor = new Executor() { // from class: com.taobao.process.interaction.utils.executor.ExecutorImpl.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ExecutorImpl.this.mHandler.post(runnable);
        }
    };
    private Executor mWorkerExecutor = new Executor() { // from class: com.taobao.process.interaction.utils.executor.ExecutorImpl.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                ExecutorImpl.this.mWorkerHandler.post(runnable);
            } catch (Exception e12) {
                PLogger.e(ExecutorImpl.TAG, "worker execute exception:", e12);
            }
        }
    };
    private Executor executor = new ThreadPoolExecutor(CORE_POOL_SIZE, MAXIMUM_POOL_SIZE, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactory() { // from class: com.taobao.process.interaction.utils.executor.ExecutorImpl.3
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "process-interaction-normal");
        }
    });

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        CORE_POOL_SIZE = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        MAXIMUM_POOL_SIZE = (iAvailableProcessors * 2) + 1;
    }

    @Override // com.taobao.process.interaction.utils.executor.RVExecutorService
    public Executor getExecutor(ExecutorType executorType) {
        if (executorType == ExecutorType.UI) {
            return this.mUiExecutor;
        }
        if (executorType != ExecutorType.WORKER) {
            return this.executor;
        }
        if (this.mWorkerHandler == null) {
            this.mWorkerHandler = new Handler(a0.b("process-interaction-worker").getLooper());
        }
        return this.mWorkerExecutor;
    }
}
