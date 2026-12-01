package com.aliexpress.adc.bridge.thread;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements ThreadFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final String b;

    @NotNull
    public final AtomicLong c = new AtomicLong(0);

    public c(int i, @NotNull String str) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NotNull
    public final Thread newThread(@NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545663981")) {
            return (Thread) iSurgeon.surgeon$dispatch("545663981", new Object[]{this, runnable});
        }
        i.f(runnable, "r");
        Thread thread = new Thread(runnable, this.b + '-' + this.c.incrementAndGet());
        thread.setPriority(this.a);
        return thread;
    }
}
