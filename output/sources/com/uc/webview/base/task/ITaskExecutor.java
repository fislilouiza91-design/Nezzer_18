package com.uc.webview.base.task;

import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class ITaskExecutor {

    @Api
    public static final class Instance {
        private static volatile ITaskExecutor sInstance;

        public static ITaskExecutor get() {
            return sInstance;
        }

        public static void set(ITaskExecutor iTaskExecutor) {
            sInstance = iTaskExecutor;
        }
    }

    public abstract void execute(Runnable runnable);

    public abstract void schedule(Runnable runnable, long j12);
}
