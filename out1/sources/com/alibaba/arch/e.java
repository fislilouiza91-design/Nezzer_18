package com.alibaba.arch;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Executor f9321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Executor f9322b;

    public static final class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f9323a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(@NotNull Runnable runnable) {
            kotlin.jvm.internal.i.g(runnable, "command");
            this.f9323a.post(runnable);
        }
    }

    public e(@NotNull Executor executor, @NotNull Executor executor2, @NotNull a aVar) {
        this.f9321a = executor;
        this.f9322b = executor2;
    }
}
