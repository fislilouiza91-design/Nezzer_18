package com.aliexpress.adc.bridge.thread;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a1 a;

    @NotNull
    public final AtomicLong b = new AtomicLong(0);

    public b() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4, new ThreadFactory() { // from class: com.aliexpress.adc.bridge.thread.a
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return b.a(this.a, runnable);
            }
        });
        i.e(executorServiceNewFixedThreadPool, "executor");
        this.a = new a1(executorServiceNewFixedThreadPool);
    }

    public static Thread a(b bVar, Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295177318")) {
            return (Thread) iSurgeon.surgeon$dispatch("-295177318", new Object[]{bVar, runnable});
        }
        i.f(bVar, "this$0");
        return new Thread(runnable, "adc-io-thread-" + bVar.b.incrementAndGet());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    @Nullable
    public final Object b(@NotNull Runnable runnable, @NotNull ContinuationImpl continuationImpl) {
        CoroutineTaskExecutor$executeTask$1 coroutineTaskExecutor$executeTask$1;
        long j;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1321347522")) {
            return iSurgeon.surgeon$dispatch("1321347522", new Object[]{this, runnable, continuationImpl});
        }
        if (continuationImpl instanceof CoroutineTaskExecutor$executeTask$1) {
            coroutineTaskExecutor$executeTask$1 = (CoroutineTaskExecutor$executeTask$1) continuationImpl;
            int i = coroutineTaskExecutor$executeTask$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                coroutineTaskExecutor$executeTask$1.label = i - Integer.MIN_VALUE;
            } else {
                coroutineTaskExecutor$executeTask$1 = new CoroutineTaskExecutor$executeTask$1(this, continuationImpl);
            }
        } else {
            coroutineTaskExecutor$executeTask$1 = new CoroutineTaskExecutor$executeTask$1(this, continuationImpl);
        }
        Object obj = coroutineTaskExecutor$executeTask$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = coroutineTaskExecutor$executeTask$1.label;
        if (i2 == 0) {
            g.b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            CoroutineTaskExecutor$executeTask$2 coroutineTaskExecutor$executeTask$2 = new CoroutineTaskExecutor$executeTask$2(runnable, null);
            coroutineTaskExecutor$executeTask$1.J$0 = jCurrentTimeMillis;
            coroutineTaskExecutor$executeTask$1.label = 1;
            if (f.c(this.a, coroutineTaskExecutor$executeTask$2, coroutineTaskExecutor$executeTask$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = coroutineTaskExecutor$executeTask$1.J$0;
            g.b(obj);
        }
        return new Long(System.currentTimeMillis() - j);
    }
}
