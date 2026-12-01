package com.taobao.android.launcher;

import a8.a;
import androidx.annotation.NonNull;
import aq0.a0;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DAGExecutors {
    private DAGExecutors() {
    }

    public static DAGExecutor create(final String str, int i12, int i13, final int i14) {
        return new DAGExecutor(i12, i13, null, new ThreadFactory() { // from class: com.taobao.android.launcher.DAGExecutors.1
            private AtomicInteger count = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("-");
                Thread thread = new Thread(runnable, a.c(this.count, sb2));
                thread.setPriority(i14);
                return thread;
            }
        });
    }

    public static ScheduledExecutorService createSingleScheduled(final String str) {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.taobao.android.launcher.DAGExecutors.3
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@NonNull Runnable runnable) {
                return new Thread(runnable, a0.b(new StringBuilder(), str, "-scheduled-launcher"));
            }
        });
    }

    public static DAGExecutor create(final String str, int i12, int i13, final int i14, DAGExecutor.Interceptor interceptor) {
        return new DAGExecutor(i12, i13, interceptor, new ThreadFactory() { // from class: com.taobao.android.launcher.DAGExecutors.2
            private AtomicInteger count = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("-");
                Thread thread = new Thread(runnable, a.c(this.count, sb2));
                thread.setPriority(i14);
                return thread;
            }
        });
    }
}
