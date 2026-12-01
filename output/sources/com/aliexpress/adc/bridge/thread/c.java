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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AtomicLong f15413c = new AtomicLong(0);

    public c(int i12, @NotNull String str) {
        this.f15411a = i12;
        this.f15412b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NotNull
    public final Thread newThread(@NotNull Runnable r6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545663981")) {
            return (Thread) iSurgeon.surgeon$dispatch("545663981", new Object[]{this, r6});
        }
        i.f(r6, "r");
        Thread thread = new Thread(r6, this.f15412b + '-' + this.f15413c.incrementAndGet());
        thread.setPriority(this.f15411a);
        return thread;
    }
}
